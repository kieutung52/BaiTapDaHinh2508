package bai2;

public class Player {
    private int hp;
    private int mana;
    private int def;
    private SkillBase skill;

    public Player() {
        this.hp = 600;
        this.mana = 100;
        this.def = 0;
        this.skill = null;
    }

    public Player(int hp) {
        this.hp = hp;
        this.mana = 100;
        this.def = 0;
        this.skill = null;
    }

    public Player(int hp, int mana) {
        this.hp = hp;
        this.mana = mana;
        this.def = 0;
        this.skill = null;
    }

    // Neu indexSkill = 1 -> ShieldSkill
    //     indexSkill = 2 -> HealSkill
    //     indexSkill = phimkhac -> null
    public void ChangeSkill(int indexSkill) {
        if(indexSkill == 1) {
            this.skill = new Shield();
            System.out.println("Chuan bi Shield skill thanh cong");
        } else if (indexSkill == 2) {
            this.skill = new HealSkill();
            System.out.println("Chuan bi Heal skill thanh cong");
            
        } else {
            this.skill = null;
            System.out.println("Loi.");
            return;
        }
        this.skill.Info();
    }

    public void Attack() {
        // SkillBase skill = new HealSkill();
        if (skill instanceof Shield) {
            this.def += this.skill.useSkill(); 
        } else if (skill instanceof HealSkill) {
            this.hp += this.skill.useSkill();
        }
        this.mana -= this.skill.getManaCost();
    }

    public void InfoPlayer() { 
        System.out.println("Thong tin player");
        System.out.println("HP: " + this.hp);
        System.out.println("Mana: " + this.mana);
        System.out.println("DEF: " + this.def);

    }


    public int getDef() {
        return def;
    }
    public int getHp() {
        return hp;
    }
    public int getMana() {
        return mana;
    }
    public SkillBase getSkill() {
        return skill;
    }
    public void setDef(int def) {
        this.def = def;
    }
    public void setHp(int hp) {
        this.hp = hp;
    }
    public void setMana(int mana) {
        this.mana = mana;
    }
    public void setSkill(SkillBase skill) {
        this.skill = skill;
    }
}
