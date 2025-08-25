package bai1;
public abstract class SkillBase {
    // Thuoc tinh
    private String nameSkill;
    private int manaCost;

    // Constructer
    public SkillBase() {}
    public SkillBase(String nameSkill, int manaCost) {
        this.manaCost = manaCost;
        this.nameSkill = nameSkill;
    }


    // abstract method
    public abstract void useSkill();

    // Getter & Setter
    public void setManaCost(int manaCost) {
        this.manaCost = manaCost;
    }
    public void setNameSkill(String nameSkill) {
        this.nameSkill = nameSkill;
    }

    public int getManaCost() {
        return manaCost;
    }
    public String getNameSkill() {
        return nameSkill;
    }
}
