package com.projeto.TaskManagerRefactored.taskmanager.entity;

public enum TaskStatus {
    PAUSED("Pausado"),
    IN_PROGRESS("Em andamento"),
    FINISHED("Concluída");

    private final String label;

    TaskStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}