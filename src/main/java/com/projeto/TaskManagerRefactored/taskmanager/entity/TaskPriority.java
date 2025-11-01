package com.projeto.TaskManagerRefactored.taskmanager.entity;

public enum TaskPriority {
    URGENT("Urgente"),
    HIGH("Alta"),
    MEDIUM("Media"),
    LOW("Baixa");

    public final String label;

    TaskPriority(String label){
        this.label = label;
    }

}

