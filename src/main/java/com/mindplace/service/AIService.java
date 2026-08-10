package com.mindplace.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mindplace.model.*;
import com.mindplace.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class AIService {

    @Value("${gemini.api.key:}")
    private String geminiApiKey;

    @Value("${openai.api.key:}")
    private String openaiApiKey;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ConceptRepository conceptRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private PalaceRepository palaceRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public boolean isAIConfigured() {
        return (geminiApiKey != null && !geminiApiKey.trim().isEmpty()) ||
               (openaiApiKey != null && !openaiApiKey.trim().isEmpty());
    }

    public Palace generatePalaceFromAI(String topic, String textContent, User user) throws Exception {
        if (!isAIConfigured()) {
            return null;
        }

        String prompt = "You are an educational AI assistant that specializes in the 'Memory Palace' technique (Method of Loci). " +
                "Generate an interactive study path for the topic: '" + topic + "'. " +
                (textContent != null && !textContent.trim().isEmpty() ? "Use this extra reference study material: " + textContent + ". " : "") +
                "Return a JSON object following EXACTLY this schema:\n" +
                "{\n" +
                "  \"topicName\": \"string (name of the topic)\",\n" +
                "  \"description\": \"string (overview of the topic)\",\n" +
                "  \"rooms\": [\n" +
                "    {\n" +
                "      \"name\": \"string (e.g., 'Stack Room', 'Cache Room')\",\n" +
                "      \"anchorType\": \"string (lowercase keyword: 'books', 'people', 'tree', 'chain', 'boxes', 'network', 'clock', 'yarn', 'lock', 'conductor', 'cabinet', 'traffic')\",\n" +
                "      \"concepts\": [\n" +
                "        {\n" +
                "          \"name\": \"string (e.g., 'Stack')\",\n" +
                "          \"definition\": \"string (academic definition)\",\n" +
                "          \"memoryAnchor\": \"string (e.g., 'A tall stack of books on a desk')\",\n" +
                "          \"memoryAnchorType\": \"string (uppercase matching anchorType: 'BOOKS', 'PEOPLE', 'TREE', 'CHAIN', 'BOXES', 'NETWORK', 'CLOCK', 'YARN', 'LOCK', 'CONDUCTOR', 'CABINET', 'TRAFFIC')\",\n" +
                "          \"memoryTrick\": \"string (explain spatial association with the anchor)\",\n" +
                "          \"realWorldExample\": \"string (real world concrete example)\",\n" +
                "          \"operations\": \"string (comma-separated core actions, e.g. 'Push, Pop')\",\n" +
                "          \"difficulty\": \"string ('Easy', 'Medium', or 'Hard')\",\n" +
                "          \"questions\": [\n" +
                "            {\n" +
                "              \"questionText\": \"string (Multiple choice question about this concept)\",\n" +
                "              \"optionA\": \"string\",\n" +
                "              \"optionB\": \"string\",\n" +
                "              \"optionC\": \"string\",\n" +
                "              \"optionD\": \"string\",\n" +
                "              \"correctAnswer\": \"string (must be 'A', 'B', 'C', or 'D')\",\n" +
                "              \"explanation\": \"string (explanation of why the answer is correct)\"\n" +
                "            }\n" +
                "          ]\n" +
                "        }\n" +
                "      ]\n" +
                "    }\n" +
                "  ]\n" +
                "}\n" +
                "Create exactly 3 rooms, with 1 key concept per room. Each concept must have exactly 3 multiple choice questions. Keep definition, memoryTrick, and realWorldExample concise, educational, and direct. Do not include markdown code block formatting (like ```json) in the response text, return raw json string directly.";

        String responseBody = "";

        if (geminiApiKey != null && !geminiApiKey.trim().isEmpty()) {
            responseBody = callGeminiAPI(prompt);
        } else if (openaiApiKey != null && !openaiApiKey.trim().isEmpty()) {
            responseBody = callOpenAIAPI(prompt);
        }

        return parseAndSavePalace(responseBody, user);
    }

    private String callGeminiAPI(String prompt) throws Exception {
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + geminiApiKey.trim();
        String escapedPrompt = escapeJsonString(prompt);
        String jsonBody = "{\"contents\":[{\"parts\":[{\"text\":\"" + escapedPrompt + "\"}]}],\"generationConfig\":{\"responseMimeType\":\"application/json\"}}";

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("Gemini API error. Status: " + response.statusCode() + ", Body: " + response.body());
        }

        JsonNode rootNode = objectMapper.readTree(response.body());
        return rootNode.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText();
    }

    private String callOpenAIAPI(String prompt) throws Exception {
        String url = "https://api.openai.com/v1/chat/completions";
        String escapedPrompt = escapeJsonString(prompt);
        String jsonBody = "{\n" +
                "  \"model\": \"gpt-4o-mini\",\n" +
                "  \"messages\": [\n" +
                "    {\"role\": \"user\", \"content\": \"" + escapedPrompt + "\"}\n" +
                "  ],\n" +
                "  \"response_format\": {\"type\": \"json_object\"}\n" +
                "}";

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + openaiApiKey.trim())
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("OpenAI API error. Status: " + response.statusCode() + ", Body: " + response.body());
        }

        JsonNode rootNode = objectMapper.readTree(response.body());
        return rootNode.path("choices").get(0).path("message").path("content").asText();
    }

    private Palace parseAndSavePalace(String json, User user) throws Exception {
        String cleanJson = json.trim();
        if (cleanJson.startsWith("```json")) {
            cleanJson = cleanJson.substring(7);
        }
        if (cleanJson.startsWith("```")) {
            cleanJson = cleanJson.substring(3);
        }
        if (cleanJson.endsWith("```")) {
            cleanJson = cleanJson.substring(0, cleanJson.length() - 3);
        }
        cleanJson = cleanJson.trim();

        JsonNode root = objectMapper.readTree(cleanJson);

        String topicName = root.path("topicName").asText("AI Memory Palace");
        String description = root.path("description").asText("AI-generated interactive learning structure.");

        Palace palace = new Palace(user, topicName, description);
        palace = palaceRepository.save(palace);

        JsonNode roomsNode = root.path("rooms");
        if (roomsNode.isArray()) {
            for (JsonNode roomNode : roomsNode) {
                String roomName = roomNode.path("name").asText("Concept Zone");
                String anchorType = roomNode.path("anchorType").asText("boxes");

                Room room = new Room(palace, roomName, anchorType);
                room = roomRepository.save(room);

                JsonNode conceptsNode = roomNode.path("concepts");
                if (conceptsNode.isArray()) {
                    for (JsonNode conceptNode : conceptsNode) {
                        String name = conceptNode.path("name").asText("Unnamed Concept");
                        String definition = conceptNode.path("definition").asText("");
                        String memoryAnchor = conceptNode.path("memoryAnchor").asText("Visual object");
                        String memoryAnchorType = conceptNode.path("memoryAnchorType").asText("BOXES");
                        String memoryTrick = conceptNode.path("memoryTrick").asText("");
                        String realWorldExample = conceptNode.path("realWorldExample").asText("");
                        String operations = conceptNode.path("operations").asText("");
                        String difficulty = conceptNode.path("difficulty").asText("Easy");

                        Concept concept = new Concept(room, name, definition, memoryAnchor, memoryAnchorType, memoryTrick, realWorldExample, operations, difficulty);
                        concept = conceptRepository.save(concept);
                        room.getConcepts().add(concept);

                        JsonNode questionsNode = conceptNode.path("questions");
                        if (questionsNode.isArray()) {
                            for (JsonNode qNode : questionsNode) {
                                String qText = qNode.path("questionText").asText("");
                                String oA = qNode.path("optionA").asText("A");
                                String oB = qNode.path("optionB").asText("B");
                                String oC = qNode.path("optionC").asText("C");
                                String oD = qNode.path("optionD").asText("D");
                                String correct = qNode.path("correctAnswer").asText("A");
                                String explanation = qNode.path("explanation").asText("");

                                Question q = new Question(concept, qText, oA, oB, oC, oD, correct, explanation);
                                questionRepository.save(q);
                                concept.getQuestions().add(q);
                            }
                        }
                    }
                }
                palace.getRooms().add(room);
            }
        }

        return palaceRepository.save(palace);
    }

    private String escapeJsonString(String input) {
        if (input == null) return "";
        return input.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\b", "\\b")
                    .replace("\f", "\\f")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }
}
