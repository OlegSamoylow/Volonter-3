package com.volunteer;

import javax.persistence.*;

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
