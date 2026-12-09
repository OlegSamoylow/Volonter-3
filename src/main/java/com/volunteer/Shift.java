package com.volunteer;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Зміна громадського проєкту. Таблиця: shifts.
 * Первинний ключ - природний номер зміни (задається вручну).
 */
@Entity
@Table(name = "shifts")
public class Shift {
    @Id
    @Column(name = "shift_number")
    private int shiftNumber;

    @Column(name = "shift_date", nullable = false)
    private LocalDate shiftDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @OneToMany(mappedBy = "shift")
    private List<ShiftParticipation> participations = new ArrayList<>();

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

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public List<ShiftParticipation> getParticipations() {
        return participations;
    }

    public void setParticipations(List<ShiftParticipation> participations) {
        this.participations = participations;
    }
}
