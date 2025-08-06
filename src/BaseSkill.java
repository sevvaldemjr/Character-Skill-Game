public abstract class BaseSkill implements Skill {
    String name;
    public BaseSkill(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract String getType();
}
