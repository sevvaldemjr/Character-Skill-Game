import java.util.ArrayList;

public class CharacterSkills {
    ArrayList<Skill> skills;

    public  CharacterSkills(){
        skills=new ArrayList<>();
    }
    public void addSkill(Skill skill){
        skills.add(skill);
    }
    public void showAllSkills(){
        System.out.println("------ALL CHARACTER SKİLLS-----");
     for (Skill skill:skills){
         System.out.println("Name: "+skill.getName());
         System.out.println("Type: "+skill.getType());
         System.out.println("Power: "+skill.getPowerLevel());
         System.out.println("\n");
     }

    }
    public double calculateTotalPower(){
       double total=0;
        for (int i = 0; i < skills.size(); i++) {
            total+=skills.get(i).getPowerLevel();
        }
        return total;
    }
    public ArrayList<Skill> findSkillsByType(String type){
        ArrayList<Skill> found=new ArrayList<>();
        for (Skill skill:skills)
            if (skill.getType().equalsIgnoreCase(type)){
                found.add(skill);
            }
        return found;
    }
    public void removeSkillsByType(String type){
        ArrayList<Skill> temp=new ArrayList<>();
        for (Skill skill:skills){
            if (!skill.getType().equalsIgnoreCase(type)){
                temp.add(skill);
            }
        }
        skills=temp;
        }
    }
