package bai2;

public class Shield extends SkillBase {
    private int def = 10;

    public Shield() {
        this.setNameSkill("Shield Skill");
        this.setManaCost(20);
        this.setCoolDown(5);
    }
    @Override
    public void useSkill(Player caster) {
        caster.setDef(def);
    }
}
