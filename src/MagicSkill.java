public class MagicSkill extends BaseSkill{
    double manaCost;
    String element;
    public MagicSkill(String name,String element,double manaCost){
        super(name);
        this.manaCost=manaCost;
        this.element=element;
    }

    @Override
    public double getPowerLevel() {
        return manaCost*2.5;
    }

    @Override
    public void useSkill() {
        System.out.println("Casting Fireball with 50 mana!"+name.toLowerCase()+" using "+ manaCost +" Mana! [Element: "+element+"]");
    }

    @Override
    public String getType() {
        return "Magic";
    }

}
