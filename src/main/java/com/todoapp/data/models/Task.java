package com.todoapp.data.models;

import java.time.LocalDateTime;

@lombok
public class Tasks {
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;
    private LocalDateTime dateDue;
}
