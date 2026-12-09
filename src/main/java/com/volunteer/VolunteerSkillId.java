package com.volunteer;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 * Складений первинний ключ таблиці volunteer_skills (volunteer_id, skill_id).
 */
@Embeddable
public class VolunteerSkillId implements Serializable {
    @Column(name = "volunteer_id")
    private Integer volunteerId;

    @Column(name = "skill_id")
    private Integer skillId;

    public VolunteerSkillId() {
    }

    public VolunteerSkillId(Integer volunteerId, Integer skillId) {
        this.volunteerId = volunteerId;
        this.skillId = skillId;
    }

    public Integer getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(Integer volunteerId) {
        this.volunteerId = volunteerId;
    }

    public Integer getSkillId() {
        return skillId;
    }

    public void setSkillId(Integer skillId) {
        this.skillId = skillId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VolunteerSkillId)) return false;
        VolunteerSkillId that = (VolunteerSkillId) o;
        return Objects.equals(volunteerId, that.volunteerId) && Objects.equals(skillId, that.skillId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volunteerId, skillId);
    }
}
