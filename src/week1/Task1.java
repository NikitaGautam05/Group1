package week1;
import java.util.Scanner;
public class Task1 {
	public static void main (String []args) {
		Name n= new Name("nikita","Gautam");
		XXXCompetitor C= new XXXCompetitor(5,n,"beginner");
		System.out.println("name"+n.getFName());
		System.out.println("id"+C.getCompetitionId());
		System.out.println("id"+C.getCompetitionId());
	}}
class Name{
	private final String fName;
	private final String lName;
	Name(String fName,String lName){
		this .fName =fName;
		this.lName=lName;
	}
	public String getFName() {
		return fName;
		
	}
	public String getLName() {
		return lName;
		
	}
}

class XXXCompetitor {
	private int competitionId;
	private Name name;
	private String level;
	private String country;
	XXXCompetitor(int competitionId,Name name,String level){
		setCompetitionId(competitionId);
		this.name=name;
		setLevel(level);
		
	}
	
	public int getCompetitionId() {
		return competitionId;
	}
	public void setCompetitionId(int competitionId) {
		if(competitionId>0)
		this.competitionId =competitionId;
		else {
			System.out.println("enter positive num");
		}
	}
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		if(level.equals ("beginner")|| level.equals("intermediate")||level.equals("Advance"))
		this.level =level;
		else {
			System.out.println("enter propoerly");
		}
	}	}
     