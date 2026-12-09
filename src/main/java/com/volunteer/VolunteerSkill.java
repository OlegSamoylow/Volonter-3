package com.volunteer;

import javax.persistence.*;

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
