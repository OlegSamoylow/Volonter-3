package com.volunteer;

import javax.persistence.*;

/**
 * Довідник навичок волонтерів. Таблиця: skills.
 */
@Entity
@Table(name = "skills")
public class Skill {
    @Id
    @Column(name = "skill_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int skillId;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    // Getters and Setters
    public int getSkillId() {
        return skillId;
    }

    public void setSkillId(int skillId) {
        this.skillId = skillId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
