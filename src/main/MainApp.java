package main;
import models.Skill;
import models.User;
import java.util.*;

public class MainApp {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		User user=new User("Nishigandha");
		
		while(true) {
			System.out.println("\n CareerSkill Tracker Menu");
			System.out.println("1.Add new skill");
			System.out.println("2.Update skill progress");
			System.out.println("3.View all skills");
			System.out.println("4.Exit");
			
			System.out.println("Choose option: ");
			int choice=sc.nextInt();
			
			
			switch(choice) {
			case 1:
				sc.nextLine();
				System.out.print("Enter skill name: ");	
				String name=sc.nextLine();
				System.out.print("Enter total chapters: ");
				int total=sc.nextInt();
				user.addSkill(new Skill(name, total,0));
				System.out.println("Skill added");
				break;
				
			case 2:
				sc.nextLine();
				System.out.print("Enter skill name to update: ");
				String skillName=sc.nextLine();
				System.out.print("Enter chapters completed today: ");
				int completed=sc.nextInt();
				boolean found =false;
				for(Skill s: user.getSkills()) {
					if(s.getName().equalsIgnoreCase(skillName)) {
						s.updatedProgress(completed);
						System.out.println("Progress updated");
						found=true;
						break;
						
					}
				}
				if(!found) 	System.out.print("Skill not found");
				break;
				
			case 3:
				user.showAllSkills();
				break;
				
			case 4:
				System.out.print("Existing All the best Nishigandha");
				System.exit(0);	
				
			}
			
		}
	}

}