package model;

public class Skill {

    private int skillId;
    private String skillName;
    private String skillEffect;

    public Skill(
            int skillId,
            String skillName,
            String skillEffect) {

        this.skillId = skillId;
        this.skillName = skillName;
        this.skillEffect = skillEffect;
    }

    public int getSkillId() {
        return skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public String getSkillEffect() {
        return skillEffect;
    }
}