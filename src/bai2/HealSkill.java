package bai2;

public class HealSkill extends SkillBase {

    public HealSkill() {
        this.setNameSkill("Heal Skill");
        this.setManaCost(50);
        this.setCoolDown(30);
    }

    @Override
    public void useSkill(Player caster) {
        caster.Heal(100);
    }
    
}
