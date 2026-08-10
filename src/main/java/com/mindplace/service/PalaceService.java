package com.mindplace.service;

import com.mindplace.model.*;
import com.mindplace.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PalaceService {

    @Autowired
    private PalaceRepository palaceRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ConceptRepository conceptRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AIService aiService;

    @Autowired
    private UserRepository userRepository;

    public List<Palace> getPalacesByUserId(Long userId) {
        return palaceRepository.findByUserId(userId);
    }

    public Optional<Palace> getPalaceById(Long id) {
        return palaceRepository.findById(id);
    }

    @Transactional
    public Palace createDemoPalaceForUser(User user) {
        return generatePalaceOffline("Data Structures", user);
    }

    @Transactional
    public Palace generatePalace(String topic, String textContent, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // If AI integration is enabled, attempt to generate using AI
        if (aiService.isAIConfigured()) {
            try {
                Palace palace = aiService.generatePalaceFromAI(topic, textContent, user);
                if (palace != null) {
                    return palace;
                }
            } catch (Exception e) {
                System.err.println("AI generation failed, falling back to offline demo: " + e.getMessage());
            }
        }

        // Fallback to offline mode
        return generatePalaceOffline(topic, user);
    }

    private Palace generatePalaceOffline(String topic, User user) {
        String cleanTopic = topic.trim().toLowerCase();
        Palace palace;

        if (cleanTopic.contains("data structure") || cleanTopic.contains("structures") || cleanTopic.contains("dsa")) {
            palace = createDataStructuresTemplate(user);
        } else if (cleanTopic.contains("operating system") || cleanTopic.contains("os") || cleanTopic.contains("kernel")) {
            palace = createOperatingSystemsTemplate(user);
        } else if (cleanTopic.contains("dbms") || cleanTopic.contains("database") || cleanTopic.contains("sql") || cleanTopic.contains("rdbms")) {
            palace = createDBMSTemplate(user);
        } else if (cleanTopic.contains("network") || cleanTopic.contains("networks") || cleanTopic.contains("computer network")) {
            palace = createComputerNetworksTemplate(user);
        } else if (cleanTopic.contains("java") || cleanTopic.contains("programming") || cleanTopic.contains("oop")) {
            palace = createJavaProgrammingTemplate(user);
        } else {
            // Default Fallback is Data Structures with a custom name
            palace = createDataStructuresTemplate(user);
            palace.setTopicName(topic + " (Demo Mode Fallback)");
            palace.setDescription("AI service unavailable or not configured. Generated a Data Structures Memory Palace for your learning path.");
        }

        return palaceRepository.save(palace);
    }

    private Palace createDataStructuresTemplate(User user) {
        Palace palace = new Palace(user, "Data Structures", "Learn core data structures like Arrays, Stacks, Queues, Linked Lists, Trees, and Graphs through memory anchors.");
        palace = palaceRepository.save(palace);

        // Room 1: Array Room
        Room arrayRoom = createRoom(palace, "Array Room", "boxes");
        Concept arrayConcept = createConcept(arrayRoom, "Array",
                "An array is a linear data structure that stores elements of the same data type in contiguous memory locations.",
                "Numbered Boxes", "BOXES",
                "Imagine a row of numbered lockers in a school hallway, each housing a specific item. To get any item, you just need its locker index (0 to N-1).",
                "An egg tray with 12 slots, each holding an egg at indices 0 through 11.",
                "Indexing (Access O(1)), Insertion/Deletion (O(N))", "Easy");
        createQuestion(arrayConcept, "What is the time complexity to access an element in an Array if the index is known?",
                "O(1)", "O(log N)", "O(N)", "O(N log N)", "A",
                "Accessing an element in an array is direct using its index, which requires constant time O(1).");
        createQuestion(arrayConcept, "How are array elements stored in computer memory?",
                "In random dispersed blocks", "In contiguous (sequential) memory locations", "In a hierarchical tree structure", "Through dynamic node pointers", "B",
                "Array elements are stored side-by-side in contiguous memory locations, which enables index-based O(1) access.");
        createQuestion(arrayConcept, "What is a major limitation of standard arrays?",
                "They cannot store integers", "Their size is fixed after creation", "They do not support duplicate elements", "Access time is always linear O(N)", "B",
                "Standard arrays have a static size, meaning their size cannot be changed once initialized.");

        // Room 2: Stack Room
        Room stackRoom = createRoom(palace, "Stack Room", "books");
        Concept stackConcept = createConcept(stackRoom, "Stack",
                "A stack is a linear data structure that follows the Last-In-First-Out (LIFO) principle, where insertion and deletion occur at the same end.",
                "Stack of Books", "BOOKS",
                "Picture a heavy stack of textbooks on a desk. The last book you place on top of the pile is the absolute first one you must remove to avoid toppling the stack.",
                "A stack of dinner plates in a buffet line where plates are added and removed from the top.",
                "Push (Insert), Pop (Remove), Peek (View top element)", "Easy");
        createQuestion(stackConcept, "Which principle does a Stack data structure follow?",
                "First-In-First-Out (FIFO)", "Last-In-First-Out (LIFO)", "Random Access", "Priority-Based Order", "B",
                "Stacks follow the LIFO principle: the last element added is the first one to be removed.");
        createQuestion(stackConcept, "What operation is used to add an element to a Stack?",
                "Pop", "Peek", "Push", "Enqueue", "C",
                "The 'Push' operation adds an element onto the top of the stack.");
        createQuestion(stackConcept, "When a stack is full and a push is attempted, what is it called?",
                "Underflow", "Overflow", "Garbage Collection", "Segmentation fault", "B",
                "Attempting to push an item onto a full stack results in a stack overflow.");

        // Room 3: Queue Room
        Room queueRoom = createRoom(palace, "Queue Room", "people");
        Concept queueConcept = createConcept(queueRoom, "Queue",
                "A queue is a linear data structure that follows the First-In-First-Out (FIFO) principle, where insertion occurs at the rear and deletion at the front.",
                "Line of People", "PEOPLE",
                "Imagine waiting in a line at a movie ticket counter. The person who stood in line first gets served first, and new people join only at the back.",
                "A line of cars at a toll booth crossing.",
                "Enqueue (Insert rear), Dequeue (Remove front), Peek (View front)", "Easy");
        createQuestion(queueConcept, "Which principle does a Queue data structure follow?",
                "LIFO", "FIFO", "LILO", "FILO", "B",
                "Queues operate on the First-In-First-Out (FIFO) principle.");
        createQuestion(queueConcept, "From which end are elements removed in a standard queue?",
                "Rear", "Middle", "Front", "Both ends", "C",
                "In a queue, elements are removed (dequeued) from the 'Front' end, whereas insertions occur at the 'Rear'.");
        createQuestion(queueConcept, "What is a circular queue used for?",
                "Infinite data storage", "Efficient memory utilization by reusing emptied spaces", "Reversing a string of characters", "Sorting elements in ascending order", "B",
                "A circular queue connects the end back to the front to prevent wasting memory blocks emptied by dequeue operations.");

        // Room 4: Linked List Room
        Room listRoom = createRoom(palace, "Linked List Room", "chain");
        Concept listConcept = createConcept(listRoom, "Linked List",
                "A linked list is a linear data structure where elements (nodes) are not stored in contiguous locations, but are linked together using pointers.",
                "Connected Chain Nodes", "CHAIN",
                "Imagine a kids' treasure hunt game. Each location has a note with a message AND a clue pointing directly to where the next location is.",
                "A train where coaches are connected sequentially; you can insert a coach in the middle by swapping couplers.",
                "Insert node, Delete node, Traverse nodes", "Medium");
        createQuestion(listConcept, "What is a node in a Linked List comprised of?",
                "Index and Array pointer", "Key and Hash value", "Data and Next pointer reference", "Row and Column cells", "C",
                "A node consists of the payload data and a reference pointer pointing to the next node in the sequence.");
        createQuestion(listConcept, "What is the time complexity to search for an element in a Singly Linked List of size N?",
                "O(1)", "O(log N)", "O(N)", "O(N^2)", "C",
                "To search for an element, you must traverse node-by-node starting from the head, which takes linear time O(N).");
        createQuestion(listConcept, "What does the 'next' pointer of the last node in a Singly Linked List point to?",
                "The head node", "itself", "Null", "A dummy node", "C",
                "The next pointer of the final node is set to null, indicating the end of the list.");

        // Room 5: Tree Room
        Room treeRoom = createRoom(palace, "Tree Room", "tree");
        Concept treeConcept = createConcept(treeRoom, "Tree",
                "A tree is a non-linear, hierarchical data structure consisting of nodes connected by edges, with a single node designated as the root.",
                "Spreading Oak Tree", "TREE",
                "Think of a family tree branching out. The main ancestor is the root, parents are parent nodes, and children are leaf nodes at the bottom.",
                "The folder and directory system on your computer OS.",
                "Inorder, Preorder, and Postorder traversals, Node Insertion", "Medium");
        createQuestion(treeConcept, "What is the top-most node of a Tree called?",
                "Leaf node", "Branch node", "Root node", "Parent node", "C",
                "The top node from which all other branches originate is called the Root node.");
        createQuestion(treeConcept, "How many children can a node in a Binary Tree have?",
                "At most 1", "At most 2", "Exactly 2", "Unlimited number", "B",
                "A binary tree node can have a maximum of 2 child nodes (left and right).");
        createQuestion(treeConcept, "Which traversal visits nodes in the order: Left, Root, Right?",
                "Preorder", "Postorder", "Inorder", "Level-order", "C",
                "Inorder traversal visits the left subtree, then the root node, and finally the right subtree.");

        // Room 6: Graph Room
        Room graphRoom = createRoom(palace, "Graph Room", "network");
        Concept graphConcept = createConcept(graphRoom, "Graph",
                "A graph is a non-linear data structure consisting of a finite set of vertices (nodes) and a set of edges connecting them.",
                "Connected Network Map", "NETWORK",
                "Think of a social network like Facebook. People are vertices, and friendships are the lines (edges) connecting them together.",
                "A flight map where cities are vertices and flight routes are edges.",
                "Breadth First Search (BFS), Depth First Search (DFS)", "Hard");
        createQuestion(graphConcept, "What are the two core elements that define a Graph?",
                "Keys and Values", "Rows and Columns", "Vertices (Nodes) and Edges (Links)", "Stacks and Queues", "C",
                "A graph is mathematically represented as G = (V, E), where V is the set of Vertices and E is the set of Edges.");
        createQuestion(graphConcept, "Which traversal technique uses a Queue data structure to explore nodes level-by-level?",
                "Depth First Search (DFS)", "Breadth First Search (BFS)", "Binary Search", "Dijkstra's Algorithm", "B",
                "BFS explores all neighbor nodes at the current depth before moving to next levels, utilizing a Queue.");
        createQuestion(graphConcept, "What is a graph called where edges have direction arrows?",
                "Undirected Graph", "Directed Graph", "Acyclic Graph", "Weighted Graph", "B",
                "A graph with directional relationships (one-way arrows) is called a Directed Graph (or Digraph).");

        return palace;
    }

    private Palace createOperatingSystemsTemplate(User user) {
        Palace palace = new Palace(user, "Operating Systems", "Understand scheduling, concurrency, deadlocks, and memory management in modern Operating Systems.");
        palace = palaceRepository.save(palace);

        // Room 1: Process
        Room processRoom = createRoom(palace, "Process Room", "clock");
        Concept processConcept = createConcept(processRoom, "Process",
                "A process is a program in execution, representing the active state of software code loaded into RAM with allocated resources.",
                "Active Clock", "CLOCK",
                "Think of a process as a recipe currently being baked in the kitchen. The program is the written cookbook page; the process is the actual mixing and baking.",
                "Your web browser running active tabs in your desktop task manager.",
                "Fork (creation), Execute, Wait, Exit", "Easy");
        createQuestion(processConcept, "What is a process in an operating system?",
                "A passive text file on disk", "A program in active execution", "A hardware processor socket", "A database table query", "B",
                "A process is defined as an active program in execution, consuming CPU cycles and memory.");

        // Room 2: Thread
        Room threadRoom = createRoom(palace, "Thread Room", "yarn");
        Concept threadConcept = createConcept(threadRoom, "Thread",
                "A thread is a basic unit of CPU utilization, often called a lightweight process, that shares memory space with its parent process.",
                "Yarn Spool", "YARN",
                "Imagine multiple cooks (threads) in a single kitchen preparing different parts of the same recipe simultaneously, sharing the same food ingredients.",
                "A word processor playing background auto-saves while you type text.",
                "Thread.start(), Thread.join(), Thread.sleep()", "Easy");
        createQuestion(threadConcept, "What resources do threads of the same process share?",
                "Register sets", "Stack memory", "Code segment and Address space", "Program counter", "C",
                "Threads belonging to the same process share the process's code, data, and system resources (like files), but have independent stacks and registers.");

        // Room 3: Deadlock
        Room deadlockRoom = createRoom(palace, "Deadlock Room", "lock");
        Concept deadlockConcept = createConcept(deadlockRoom, "Deadlock",
                "A deadlock is a situation where a set of processes are blocked because each process is holding a resource and waiting for another resource held by another process.",
                "Interlocking Locks", "LOCK",
                "Four cars coming to a single-lane intersection crossroads from four directions. None can move forward without the other backing up first.",
                "Two files locking each other out during parallel database write operations.",
                "Detection, Prevention, Avoidance (Banker's Algorithm)", "Medium");
        createQuestion(deadlockConcept, "Which of the following is NOT one of the Coffman conditions for a Deadlock?",
                "Mutual Exclusion", "No Preemption", "Circular Wait", "Preemptive Scheduling", "D",
                "The four Coffman conditions are Mutual Exclusion, Hold and Wait, No Preemption, and Circular Wait.");

        // Room 4: CPU Scheduling
        Room schedRoom = createRoom(palace, "Scheduling Room", "conductor");
        Concept schedConcept = createConcept(schedRoom, "CPU Scheduling",
                "CPU scheduling is the process of deciding which process in the ready queue is allocated CPU execution time next.",
                "Traffic Conductor", "CONDUCTOR",
                "A traffic cop at a crowded junction deciding which group of cars is allowed to drive across the bridge first.",
                "Round Robin allocating 2-millisecond intervals to each process in turn.",
                "First-Come-First-Serve (FCFS), Shortest Job First (SJF), Round Robin (RR)", "Medium");
        createQuestion(schedConcept, "Which CPU scheduling algorithm gives equal processing time slots to all tasks in a cyclic queue?",
                "Shortest Job First", "Priority Scheduling", "Round Robin", "First-Come-First-Serve", "C",
                "Round Robin scheduling uses small time slices (quanta) to run each process in a cyclic queue.");

        // Room 5: Virtual Memory
        Room vmRoom = createRoom(palace, "Virtual Memory Room", "cabinet");
        Concept vmConcept = createConcept(vmRoom, "Virtual Memory",
                "Virtual memory is a memory management technique that allows execution of processes that are not completely in physical memory.",
                "Filing Cabinet", "CABINET",
                "A small work desk with a tray. You keep only the pages you are reading on the desk, storing the rest of the book in a large shelf cabinet.",
                "Paging swapping unused memory segments to the hard drive storage.",
                "Page Replacement, Page Fault Handling", "Hard");
        createQuestion(vmConcept, "What is a 'Page Fault'?",
                "A bug in the processor hardware", "An event when a requested page is not in physical RAM", "A sector crash on the hard drive", "An illegal memory write permission exception", "B",
                "A page fault occurs when a program tries to access data mapped in virtual address space, but that page is not currently loaded in physical RAM.");

        // Room 6: Semaphore
        Room semaRoom = createRoom(palace, "Semaphore Room", "traffic");
        Concept semaConcept = createConcept(semaRoom, "Semaphore",
                "A semaphore is an integer variable used for signaling and controlling access to shared resources in concurrent systems.",
                "Traffic Light", "TRAFFIC",
                "A parking lot gate screen showing how many spaces are open. The gate lets cars in only if spaces count is greater than zero.",
                "Controlling access of three printers among ten network computers.",
                "wait() / P() (decrement), signal() / V() (increment)", "Hard");
        createQuestion(semaConcept, "What are the two atomic operations performed on a semaphore?",
                "Push and Pop", "Enqueue and Dequeue", "Wait and Signal", "Lock and Unlock", "C",
                "Semaphores are controlled via two atomic operations, historically called P and V, or Wait and Signal.");

        return palace;
    }

    private Palace createDBMSTemplate(User user) {
        Palace palace = new Palace(user, "DBMS", "Learn databases, tables, SQL queries, normalization, primary keys, and transaction ACID properties.");
        palace = palaceRepository.save(palace);

        Room mainRoom = createRoom(palace, "Schema Room", "cabinet");
        Concept db = createConcept(mainRoom, "Database", "An organized collection of structured data, typically stored and accessed electronically.", "Warehouse Structure", "CABINET", "Imagine a massive supply warehouse containing filing cabinets sorted with product orders.", "MySQL schemas on a server.", "Create, Read, Update, Delete", "Easy");
        createQuestion(db, "What is a Database?", "A program to edit documents", "A structured collection of stored data", "A hardware hard drive", "An internet network cable", "B", "A database is an organized, electronic collection of structured data.");

        Concept table = createConcept(mainRoom, "Table", "A collection of related data entries consisting of columns and rows.", "Grid File", "BOXES", "A large spreadsheet matrix with columns for features and rows for entries.", "Students records table.", "Alter table, Select", "Easy");
        createQuestion(table, "What represents columns in a database table?", "Tuples", "Attributes (Fields)", "Records", "Indexes", "B", "Columns in a database table represent attributes or fields of the entity.");

        Concept sql = createConcept(mainRoom, "SQL", "Structured Query Language used to manage and manipulate relational databases.", "Searchlight lens", "NETWORK", "A searchlight scanning a dark library to locate book titles matching a specific publisher.", "SELECT * FROM users;", "Query executions", "Easy");
        createQuestion(sql, "Which SQL command is used to retrieve data from a table?", "INSERT", "UPDATE", "SELECT", "DELETE", "C", "The SELECT command is used to query and fetch records from a database.");

        Concept pk = createConcept(mainRoom, "Primary Key", "A unique identifier for each record in a database table.", "Golden Key", "CHAIN", "A unique fingerprint or passport number that identifies one distinct individual.", "User ID integer.", "Constraints verification", "Easy");
        createQuestion(pk, "Can a table have multiple primary keys?", "Yes, up to 10", "No, only one primary key per table", "Yes, one for each column", "Only if it has no foreign keys", "B", "A table can only have one primary key constraint, though it can consist of multiple columns (composite key).");

        Concept norm = createConcept(mainRoom, "Normalization", "The process of organizing data in a database to reduce redundancy and dependency.", "Drawer Organizer", "TREE", "Dividing one large disorganized drawer into smaller boxes labeled by category.", "1NF, 2NF, 3NF structures.", "Relations decomposition", "Medium");
        createQuestion(norm, "What is the primary objective of Database Normalization?", "To increase retrieval speeds", "To minimize data redundancy (duplicates)", "To encrypt database columns", "To merge multiple databases", "B", "Normalization organizes data to reduce redundancies and eliminate anomalies.");

        Concept tx = createConcept(mainRoom, "Transaction", "A logical unit of database processing that must succeed completely or fail completely.", "Bank Vault Safe", "TRAFFIC", "A bank transfer taking money from Person A and sending it to Person B: both steps must succeed, or it must be aborted.", "ACID transactions.", "Commit, Rollback", "Hard");
        createQuestion(tx, "What does the 'A' in ACID transactions stand for?", "Access", "Atomicity", "Algorithm", "Authentication", "B", "ACID stands for Atomicity, Consistency, Isolation, and Durability. Atomicity ensures all operations succeed or all fail.");

        return palace;
    }

    private Palace createComputerNetworksTemplate(User user) {
        Palace palace = new Palace(user, "Computer Networks", "Explore network addresses, routing packets, TCP handshakes, DNS translations, and firewall rules.");
        palace = palaceRepository.save(palace);

        Room mainRoom = createRoom(palace, "Routing Room", "network");
        Concept ip = createConcept(mainRoom, "IP Address", "A unique address that identifies a device on the internet or a local network.", "Envelopes Address", "BOXES", "A numerical mailing address stamped on an envelope telling postal workers exactly where to deliver it.", "IPv4 192.168.1.1", "Addressing, Subnetting", "Easy");
        createQuestion(ip, "What is the size of an IPv4 address?", "16 bits", "32 bits", "64 bits", "128 bits", "B", "IPv4 addresses are 32-bit numbers, usually written in dotted-decimal format.");

        Concept router = createConcept(mainRoom, "Router", "A device that forwards data packets between computer networks.", "Traffic Dispatcher", "PEOPLE", "A regional mail hub dispatcher directing packages to trucks heading in different directions.", "Home Wi-Fi Router", "Packet Routing, Filtering", "Medium");
        createQuestion(router, "At which layer of the OSI model does a router operate?", "Physical Layer", "Data Link Layer", "Network Layer", "Transport Layer", "C", "Routers forward packets between networks and operate at the OSI Network Layer (Layer 3).");

        Concept tcp = createConcept(mainRoom, "TCP", "Transmission Control Protocol, a connection-oriented protocol that guarantees reliable delivery.", "Telephone Handshake", "CHAIN", "A telephone conversation where both callers introduce themselves first (handshake) and confirm they hear each other.", "File Downloads", "3-way Handshake, Sliding Window", "Medium");
        createQuestion(tcp, "Which of these is a key characteristic of UDP compared to TCP?", "Reliable delivery", "Connection-oriented", "Connectionless and faster", "Flow control", "C", "UDP (User Datagram Protocol) is a lightweight, connectionless, and faster protocol that doesn't guarantee delivery.");

        Concept dns = createConcept(mainRoom, "DNS", "Domain Name System, which translates human-readable domain names into IP addresses.", "Online Phonebook", "TREE", "An online phonebook where you type in a friend's name and it gives you their phone number to dial.", "Domain resolving", "Lookup querying", "Easy");
        createQuestion(dns, "What is the primary function of DNS?", "To secure wireless networks", "To encrypt web browser traffic", "To translate domain names to IP addresses", "To assign dynamic IP addresses to devices", "C", "DNS maps human-friendly names (e.g. google.com) to machine IP addresses.");

        Concept http = createConcept(mainRoom, "HTTP", "Hypertext Transfer Protocol, the foundation of data communication for the World Wide Web.", "Restaurant Waiter", "BOOKS", "A waiter taking your food request to the kitchen, and bringing back the hot plate of pasta.", "HTTP GET requests", "Request/Response cycles", "Easy");
        createQuestion(http, "Which HTTP method is typically used to submit a form containing database updates?", "GET", "POST", "HEAD", "OPTIONS", "B", "The POST method is used to send data to the server to create or update resources.");

        Concept fw = createConcept(mainRoom, "Firewall", "A network security system that monitors and controls incoming and outgoing network traffic.", "Castle Drawbridge Gate", "LOCK", "A gatekeeper guard inspecting driver IDs and denying entry to uninvited visitors.", "Port blocking", "Traffic filtering", "Medium");
        createQuestion(fw, "What is the main role of a Firewall in a network?", "To increase internet speed", "To translate IP addresses", "To block unauthorized access while allowing outward traffic", "To store webpage caches", "C", "Firewalls monitor and filter network traffic based on pre-defined security rules.");

        return palace;
    }

    private Palace createJavaProgrammingTemplate(User user) {
        Palace palace = new Palace(user, "Java Programming", "Master object-oriented concepts in Java, including classes, inheritance, interfaces, and exception handling.");
        palace = palaceRepository.save(palace);

        Room mainRoom = createRoom(palace, "OOP Room", "books");
        Concept cls = createConcept(mainRoom, "Class", "A user-defined template or blueprint from which objects are created.", "Architectural Blueprint", "BOXES", "An architect's paper sketch blueprint showing room locations and size constraints of a house.", "class Car definition.", "Fields and methods definition", "Easy");
        createQuestion(cls, "What is a Class in Java?", "A primitive variable type", "A runtime memory instance", "A template or blueprint for objects", "A database record schema", "C", "A class is a blueprint or prototype that defines variables and methods common to all objects of that type.");

        Concept obj = createConcept(mainRoom, "Object", "An instance of a class that has states and behaviors.", "Physical Car", "BOOKS", "The physical brick-and-mortar house constructed from the paper blueprint design.", "Car myTesla = new Car();", "Instantiation, execution", "Easy");
        createQuestion(obj, "Which keyword is used to instantiate an Object in Java?", "class", "this", "new", "super", "C", "The 'new' keyword allocates memory at runtime for a new object instance.");

        Concept inh = createConcept(mainRoom, "Inheritance", "A mechanism in which one object acquires all the properties and behaviors of a parent object.", "Family Heredity", "TREE", "A daughter inheriting her parents' facial structures and cooking recipes, but adding her own style.", "class ElectricCar extends Car;", "Inheriting variables, overriding methods", "Easy");
        createQuestion(inh, "Which keyword is used by a Java class to inherit from a parent class?", "implements", "extends", "inherits", "super", "B", "A class inherits properties and methods from a superclass using the 'extends' keyword.");

        Concept poly = createConcept(mainRoom, "Polymorphism", "The ability of an object to take on many forms, allowing a parent class reference to refer to a child object.", "Shape Shifter Mask", "PEOPLE", "A universal remote control where pressing 'ON' turns on a TV, a speaker, or a console depending on the wire setup.", "Method Overriding/Overloading", "Runtime bindings", "Medium");
        createQuestion(poly, "Which type of polymorphism is achieved through Method Overloading in Java?", "Runtime Polymorphism", "Compile-time Polymorphism", "Dynamic Polymorphism", "Inherited Polymorphism", "B", "Method overloading is resolved by the compiler, representing compile-time (or static) polymorphism.");

        Concept inter = createConcept(mainRoom, "Interface", "A reference type in Java, similar to a class, that is a collection of abstract methods.", "Wall Socket Outlet", "CHAIN", "A standard double-slot electrical wall outlet. Any appliance plug works as long as it has matching prongs.", "interface Drivable", "Defining contract behavior", "Medium");
        createQuestion(inter, "Can a Java class implement multiple interfaces?", "No, Java only allows implementing 1 interface", "Yes, a class can implement multiple interfaces", "Only if it doesn't extend a class", "Only interfaces in the same package", "B", "Java does not support multiple class inheritance, but a class can implement multiple interfaces.");

        Concept ex = createConcept(mainRoom, "Exception", "An event that occurs during the execution of a program that disrupts the normal flow of instructions.", "Emergency Smoke Alarm", "LOCK", "A kitchen fire alarm. Instead of letting the house burn, it rings to wake up family members to handle the smoke.", "try-catch blocks", "Throwing and catching errors", "Medium");
        createQuestion(ex, "Which block is executed after try-catch, regardless of whether an exception was thrown or caught?", "catch", "throw", "finally", "finalize", "C", "The 'finally' block always executes when the try-catch block exits, ensuring cleanup runs.");

        return palace;
    }

    private Room createRoom(Palace palace, String name, String anchorType) {
        Room room = new Room(palace, name, anchorType);
        return roomRepository.save(room);
    }

    private Concept createConcept(Room room, String name, String definition, String anchor, String anchorType, String trick, String example, String ops, String difficulty) {
        Concept concept = new Concept(room, name, definition, anchor, anchorType, trick, example, ops, difficulty);
        concept = conceptRepository.save(concept);
        room.getConcepts().add(concept);
        return concept;
    }

    private void createQuestion(Concept concept, String text, String oA, String oB, String oC, String oD, String correct, String explanation) {
        Question q = new Question(concept, text, oA, oB, oC, oD, correct, explanation);
        questionRepository.save(q);
        concept.getQuestions().add(q);
    }
}
