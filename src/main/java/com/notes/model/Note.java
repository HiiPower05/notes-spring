package com.notes.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
public class Note {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String noteTitle;
    private String noteDescription;
    @Column(updatable = false)
    private LocalDateTime dateCreatedAt;
    @UpdateTimestamp // Auto sets the field to the current timestamp whenever Entity is updated.
    private LocalDateTime dateLastUpdated;

    protected Note() {}

    public Note(String noteTitle, String noteDescription, LocalDateTime dateLastUpdated, LocalDateTime dateCreatedAt) {
        this.noteTitle=noteTitle;
        this.noteDescription=noteDescription;
        this.dateLastUpdated=dateLastUpdated;
        this.dateCreatedAt=dateCreatedAt;
    }

    @Override
    public String toString() {
        return String.format(
                "Note[id=%d, noteTitle='%s', noteDescription='%s, dateLastUpdated='%s']",
                id, noteTitle, noteDescription, dateLastUpdated
        );
    }
    public Long getId() {
        return id;
    }

    public String getNoteTitle() {
        return noteTitle;
    }
    public void setNoteTitle(String noteTitle) {
        this.noteTitle = noteTitle;
    }

    public String getNoteDescription() {
        return noteDescription;
    }

    public void setNoteDescription(String noteDescription) {
        this.noteDescription = noteDescription;
    }

    public LocalDateTime getDateLastUpdated() {
        return dateLastUpdated;
    }

    public LocalDateTime getDateCreatedAt() {
        return dateCreatedAt;
    }
}

