package com.volunteer;

import javax.persistence.*;

/**
 * Зв'язок "волонтер - навичка" (M:N). Таблиця: volunteer_skills.
 * PK (volunteer_id, skill_id); обидві колонки також є зовнішніми ключами.
 */
@Entity
@Table(name = "volunteer_skills")
public class VolunteerSkill {
    @EmbeddedId
    private VolunteerSkillId id = new VolunteerSkillId();

    @ManyToOne(optional = false)
    @MapsId("volunteerId")
    @JoinColumn(name = "volunteer_id")
    private Volunteer volunteer;

    @ManyToOne(optional = false)
    @MapsId("skillId")
    @JoinColumn(name = "skill_id")
    private Skill skill;

    // Getters and Setters
    public VolunteerSkillId getId() {
        return id;
    }

    public void setId(VolunteerSkillId id) {
        this.id = id;
    }

    public Volunteer getVolunteer() {
        return volunteer;
    }

    public void setVolunteer(Volunteer volunteer) {
        this.volunteer = volunteer;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }
}
