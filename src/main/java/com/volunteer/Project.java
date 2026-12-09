package com.volunteer;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Проєкт волонтерського центру. Координатор і пошта закріплені за проєктом.
 * Таблиця: projects.
 */
@Entity
@Table(name = "projects")
public class Project {
    @Id
    @Column(name = "project_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int projectId;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "coordinator", nullable = false)
    private String coordinator;

    @Column(name = "email", nullable = false)
    private String email;

    @OneToMany(mappedBy = "project")
    private List<Shift> shifts = new ArrayList<>();

    // Getters and Setters
    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(String coordinator) {
        this.coordinator = coordinator;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Shift> getShifts() {
        return shifts;
    }

    public void setShifts(List<Shift> shifts) {
        this.shifts = shifts;
    }
}
