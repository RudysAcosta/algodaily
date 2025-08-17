package dev.ncrousset.model;


import java.time.LocalDateTime;

public class Algorithm {
    private int id;
    private String title;
    private String description;
    private boolean known;
    private LocalDateTime lastPractice;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isKnown() { return known; }
    public void setKnown(boolean known) { this.known = known; }

    public LocalDateTime getLastPractice() { return lastPractice; }
    public void setLastPractice(LocalDateTime lastPractice) { this.lastPractice = lastPractice; }

    @Override
    public String toString() {
        return "Algorithm{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", known=" + known +
                ", lastPractice=" + lastPractice +
                '}';
    }
}