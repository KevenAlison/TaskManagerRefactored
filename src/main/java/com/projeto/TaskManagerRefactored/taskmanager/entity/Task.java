package com.projeto.TaskManagerRefactored.taskmanager.entity;

import java.util.Date;

public class Task {
    private Long id;
    private Date deadline;
    private Date creationDate;
    private Date conclusionDate;
    private TaskPriority taskPriority;
    private TaskStatus taskStatus;
    private User user;

}
