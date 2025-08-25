package bai2;

public class HealSkill extends SkillBase implements IHealable {

    public HealSkill() {
        this.setNameSkill("Heal Skill");
        this.setManaCost(50);
        this.setCoolDown(30);
    }
    @Override
    public int Heal(int amountHeal) {
        return amountHeal;
    }

    @Override
    public int useSkill() {
        return this.Heal(100);
    }
    
}
