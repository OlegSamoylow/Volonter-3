package com.volunteer;

import java.time.LocalDate;

/**
 * Data Transfer Object для рядка початкової таблиці "Волонтерський центр" у першій нормальній формі.
 * Складене поле "Навички волонтера" розділено: один рядок = одна навичка волонтера
 * в межах участі волонтера у зміні. Ключ рядка: (shiftNumber, volunteer, skill).
 */
public class ShiftInfoDTO {
    private int shiftNumber;
    private LocalDate shiftDate;
    private String project;
    private String coordinator;
    private String projectEmail;
    private String volunteer;
    private int joinYear;
    private int hoursWorked;
    private String skill;

    // Constructor
    public ShiftInfoDTO(int shiftNumber, LocalDate shiftDate, String project, String coordinator,
                        String projectEmail, String volunteer, int joinYear, int hoursWorked, String skill) {
        this.shiftNumber = shiftNumber;
        this.shiftDate = shiftDate;
        this.project = project;
        this.coordinator = coordinator;
        this.projectEmail = projectEmail;
        this.volunteer = volunteer;
        this.joinYear = joinYear;
        this.hoursWorked = hoursWorked;
        this.skill = skill;
    }

    // Getters and Setters
    public int getShiftNumber() {
        return shiftNumber;
    }

    public void setShiftNumber(int shiftNumber) {
        this.shiftNumber = shiftNumber;
    }

    public LocalDate getShiftDate() {
        return shiftDate;
    }

    public void setShiftDate(LocalDate shiftDate) {
        this.shiftDate = shiftDate;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(String coordinator) {
        this.coordinator = coordinator;
    }

    public String getProjectEmail() {
        return projectEmail;
    }

    public void setProjectEmail(String projectEmail) {
        this.projectEmail = projectEmail;
    }

    public String getVolunteer() {
        return volunteer;
    }

    public void setVolunteer(String volunteer) {
        this.volunteer = volunteer;
    }

    public int getJoinYear() {
        return joinYear;
    }

    public void setJoinYear(int joinYear) {
        this.joinYear = joinYear;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }
}
