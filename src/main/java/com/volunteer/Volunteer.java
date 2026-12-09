package com.volunteer;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Волонтер. Рік приєднання - властивість волонтера. Таблиця: volunteers.
 */
@Entity
@Table(name = "volunteers")
public class Volunteer {
    @Id
    @Column(name = "volunteer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int volunteerId;

    @Column(name = "full_name", nullable = false, unique = true)
    private String fullName;

    @Column(name = "join_year", nullable = false)
    private int joinYear;

    @OneToMany(mappedBy = "volunteer")
    private List<VolunteerSkill> volunteerSkills = new ArrayList<>();

    @OneToMany(mappedBy = "volunteer")
    private List<ShiftParticipation> participations = new ArrayList<>();

    // Getters and Setters
    public int getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(int volunteerId) {
        this.volunteerId = volunteerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getJoinYear() {
        return joinYear;
    }

    public void setJoinYear(int joinYear) {
        this.joinYear = joinYear;
    }

    public List<VolunteerSkill> getVolunteerSkills() {
        return volunteerSkills;
    }

    public void setVolunteerSkills(List<VolunteerSkill> volunteerSkills) {
        this.volunteerSkills = volunteerSkills;
    }

    public List<ShiftParticipation> getParticipations() {
        return participations;
    }

    public void setParticipations(List<ShiftParticipation> participations) {
        this.participations = participations;
    }
}
