package com.mindplace.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "palace_id", nullable = false)
    private Palace palace;

    @Column(nullable = false)
    private String name;

    @Column(name = "anchor_type")
    private String anchorType; // e.g. "books", "people", "tree", etc.

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Concept> concepts = new ArrayList<>();

    public Room() {
    }

    public Room(Palace palace, String name, String anchorType) {
        this.palace = palace;
        this.name = name;
        this.anchorType = anchorType;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Palace getPalace() {
        return palace;
    }

    public void setPalace(Palace palace) {
        this.palace = palace;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAnchorType() {
        return anchorType;
    }

    public void setAnchorType(String anchorType) {
        this.anchorType = anchorType;
    }

    public List<Concept> getConcepts() {
        return concepts;
    }

    public void setConcepts(List<Concept> concepts) {
        this.concepts = concepts;
    }
}
