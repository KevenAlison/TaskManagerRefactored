package com.projeto.TaskManagerRefactored.taskmanager.entity;
import lombok.*;
import jakarta.persistence.*;

public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private Role role;
}
