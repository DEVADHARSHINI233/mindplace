package com.mindplace.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "concepts")
public class Concept {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String definition;

    @Column(name = "memory_anchor")
    private String memoryAnchor;

    @Column(name = "memory_anchor_type")
    private String memoryAnchorType; // e.g. "BOOKS", "PEOPLE", "TREE", etc.

    @Column(name = "memory_trick", columnDefinition = "TEXT")
    private String memoryTrick;

    @Column(name = "real_world_example", columnDefinition = "TEXT")
    private String realWorldExample;

    @Column(columnDefinition = "TEXT")
    private String operations;

    private String difficulty; // e.g. "Easy", "Medium", "Hard"

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_learned")
    private boolean isLearned = false;

    @OneToMany(mappedBy = "concept", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> questions = new ArrayList<>();

    public Concept() {
    }

    public Concept(Room room, String name, String definition, String memoryAnchor, String memoryAnchorType, String memoryTrick, String realWorldExample, String operations, String difficulty) {
        this.room = room;
        this.name = name;
        this.definition = definition;
        this.memoryAnchor = memoryAnchor;
        this.memoryAnchorType = memoryAnchorType;
        this.memoryTrick = memoryTrick;
        this.realWorldExample = realWorldExample;
        this.operations = operations;
        this.difficulty = difficulty;
        this.isLearned = false;
        // Generate a dynamic fallback image query
        try {
            String query = (room.getPlace().getTopicName() + " " + name).toLowerCase().replaceAll("[^a-zA-Z0-9]", "-");
            this.imageUrl = "/api/concept/image?query=" + java.net.URLEncoder.encode(query, "UTF-8");
        } catch (Exception e) {
            this.imageUrl = "/api/concept/image?query=" + name.toLowerCase();
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getMemoryAnchor() {
        return memoryAnchor;
    }

    public void setMemoryAnchor(String memoryAnchor) {
        this.memoryAnchor = memoryAnchor;
    }

    public String getMemoryAnchorType() {
        return memoryAnchorType;
    }

    public void setMemoryAnchorType(String memoryAnchorType) {
        this.memoryAnchorType = memoryAnchorType;
    }

    public String getMemoryTrick() {
        return memoryTrick;
    }

    public void setMemoryTrick(String memoryTrick) {
        this.memoryTrick = memoryTrick;
    }

    public String getRealWorldExample() {
        return realWorldExample;
    }

    public void setRealWorldExample(String realWorldExample) {
        this.realWorldExample = realWorldExample;
    }

    public String getOperations() {
        return operations;
    }

    public void setOperations(String operations) {
        this.operations = operations;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public boolean isLearned() {
        return isLearned;
    }

    public void setLearned(boolean learned) {
        isLearned = learned;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }
}
