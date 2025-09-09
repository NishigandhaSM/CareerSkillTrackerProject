package models;

public class Skill {
   private String name;
   private int totalChapters;
   private int completedChapters;
   
   public Skill(String name,int totalChapters,int completedChapters) {

	   this.name=name;
	   this.totalChapters=totalChapters;
	   this.completedChapters= completedChapters;
   }
   public void updatedProgress(int completed) {
	   this.completedChapters+=completed;
   }
   public double getCompletionPercentage() {
	   return((double)completedChapters/totalChapters)*100;
   }
   public String getName() {
	   return name;
   }
   public String toString() {
	   return "Skill:"+ name +"|Progress:"+ completedChapters +"/"+totalChapters + 
			   "("+String.format("%2f",getCompletionPercentage())+"%)";
   }
}
