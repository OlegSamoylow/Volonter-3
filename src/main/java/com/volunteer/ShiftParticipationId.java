package com.volunteer;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 * Складений первинний ключ таблиці shift_participations (shift_number, volunteer_id).
 */
@Embeddable
public class ShiftParticipationId implements Serializable {
    @Column(name = "shift_number")
    private Integer shiftNumber;

    @Column(name = "volunteer_id")
    private Integer volunteerId;

    public ShiftParticipationId() {
    }

    public ShiftParticipationId(Integer shiftNumber, Integer volunteerId) {
        this.shiftNumber = shiftNumber;
        this.volunteerId = volunteerId;
    }

    public Integer getShiftNumber() {
        return shiftNumber;
    }

    public void setShiftNumber(Integer shiftNumber) {
        this.shiftNumber = shiftNumber;
    }

    public Integer getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(Integer volunteerId) {
        this.volunteerId = volunteerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShiftParticipationId)) return false;
        ShiftParticipationId that = (ShiftParticipationId) o;
        return Objects.equals(shiftNumber, that.shiftNumber) && Objects.equals(volunteerId, that.volunteerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(shiftNumber, volunteerId);
    }
}
