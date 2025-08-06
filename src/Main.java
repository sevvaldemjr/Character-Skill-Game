import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AttackSkill slash = new AttackSkill("Sword Slash", 100.0, "Sword");
        AttackSkill shot = new AttackSkill("Arrow Shot", 70.0, "Bow");
        MagicSkill fireball = new MagicSkill("Fireball", "Fire", 50.0);
        MagicSkill iceSpike = new MagicSkill("Ice Spike", "Ice", 36.0);

        // Character skill manager
        CharacterSkills skillSet = new CharacterSkills();

        // Add all skills
        skillSet.addSkill(slash);
        skillSet.addSkill(shot);
        skillSet.addSkill(fireball);
        skillSet.addSkill(iceSpike);

        // Display all skills
        skillSet.showAllSkills();

        // Remove all attack skills
        skillSet.removeSkillsByType("Attack");

        // Find and display magic skills
        List<Skill> magicSkills = skillSet.findSkillsByType("Magic");
        System.out.println("--- REMAINING MAGIC SKILLS ---");
        for (Skill skill : magicSkills) {
            System.out.println("Name: " + skill.getName());
            System.out.println("Type: " + skill.getType());
            System.out.println("Power: " + skill.getPowerLevel());
            skill.useSkill();
            System.out.println();
        }

        // Calculate total power
        System.out.println("--- TOTAL POWER OF REMAINING SKILLS ---");
        System.out.println("Total Power Level: " + skillSet.calculateTotalPower());
    }
}

