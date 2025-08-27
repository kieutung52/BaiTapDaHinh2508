package bai2;

public abstract class SkillBase {
    private String nameSkill;
    private int manaCost;
    private int coolDown;

    public SkillBase() {}
    public SkillBase(String nameSkill, int manaCost, int coolDown) {
        this.coolDown = coolDown;
        this.manaCost = manaCost;
        this.nameSkill = nameSkill;
    }

    public abstract void useSkill(Player caster);

    public void Info() {
        System.out.println("Thong tin skill " + this.nameSkill);
        System.out.println("Mana cost: " + this.manaCost);
        System.out.println("Cool Down time: " + this.coolDown);
    }


    // Getter & Setter
    public int getCoolDown() {
        return coolDown;
    }
    public int getManaCost() {
        return manaCost;
    }
    public String getNameSkill() {
        return nameSkill;
    }

    public void setCoolDown(int coolDown) {
        this.coolDown = coolDown;
    }
    public void setManaCost(int manaCost) {
        this.manaCost = manaCost;
    }
    public void setNameSkill(String nameSkill) {
        this.nameSkill = nameSkill;
    }
}
