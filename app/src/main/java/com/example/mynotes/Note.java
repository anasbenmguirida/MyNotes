package com.example.mynotes;


public class Note {
    private String name;
    private String description;
    private String date;
    private String priority; // "Basse", "Moyenne", "Haute"

    public Note(String name, String description, String date, String priority) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public String getPriority() {
        return priority;
    }

    public int getPriorityColor() {
        switch (priority) {
            case "Haute": return 0xFFFF4444; // Rouge
            case "Moyenne": return 0xFFFFC107; // Orange
            case "Basse": return 0xFF4CAF50; // Vert
            default: return 0xFFCCCCCC; // Gris par défaut
        }
    }
}