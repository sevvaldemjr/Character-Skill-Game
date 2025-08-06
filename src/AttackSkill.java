public class AttackSkill extends BaseSkill {
    double damage;
    String weaponType;

    public AttackSkill(String name,double damage,String weaponType){
        super(name);
        this.damage=damage;
        this.weaponType=weaponType;
    }

    @Override
    public double getPowerLevel() {
        return damage*1.2;
    }

    @Override
    public void useSkill() {
        System.out.println("Swinging sword for 120 damage!"+weaponType+"("+weaponType+") for "+damage+"damage!");
    }

    @Override
    public String getType() {
        return "Attack";
    }

}
