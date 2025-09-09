package models;
import java.util.ArrayList;

public class User {
private String name;
private ArrayList<Skill>skills=new ArrayList<>();

public User(String name) {
	this.name=name;
}
public void addSkill(Skill skill) {
	skills.add(skill);
}
public ArrayList<Skill> getSkills(){
	return skills;
}
public void showAllSkills() {
	for(Skill s: skills) {
		System.out.println(s);
	}
}
}

