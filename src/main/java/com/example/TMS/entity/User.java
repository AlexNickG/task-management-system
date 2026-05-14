package com.example.TMS.entity;

import java.util.List;

public class User {

    private Long id;
    private String username;
    private String email;
    private String password;
    private List<Task> tasksToAssignees;
    private List<Task> tasksToMe;
}
