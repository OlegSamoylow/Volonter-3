package com.volunteer;

import javax.persistence.*;

/**
 * Участь волонтера у зміні з підсумковим записом часу. Таблиця: shift_participations.
 * PK (shift_number, volunteer_id): волонтер має один підсумковий запис часу за зміну.
 */
@Entity
@Table(name = "shift_participations")
public class ShiftParticipation {
    @EmbeddedId
    private ShiftParticipationId id = new ShiftParticipationId();

    @ManyToOne(optional = false)
    @MapsId("shiftNumber")
    @JoinColumn(name = "shift_number")
    private Shift shift;

    @ManyToOne(optional = false)
    @MapsId("volunteerId")
    @JoinColumn(name = "volunteer_id")
    private Volunteer volunteer;

    @Column(name = "hours_worked", nullable = false)
    private int hoursWorked;

    // Getters and Setters
    public ShiftParticipationId getId() {
        return id;
    }

    public void setId(ShiftParticipationId id) {
        this.id = id;
    }

    public Shift getShift() {
        return shift;
    }

    public void setShift(Shift shift) {
        this.shift = shift;
    }

    public Volunteer getVolunteer() {
        return volunteer;
    }

    public void setVolunteer(Volunteer volunteer) {
        this.volunteer = volunteer;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
}
