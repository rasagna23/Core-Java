package Oops;
import java.util.Scanner;

public class UserInterface2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Endowment Id");
		String Id = sc.nextLine();
        
        System.out.println("Enter Holder Name");
		String Name = sc.nextLine();
		
		System.out.println("Enter Endowment Type");
		String Type = sc.nextLine();
		
		System.out.println("Enter Registration Date");
		String Date = sc.nextLine();
		
		
		if(Type.equals("education")) {	
		System.out.println("Enter Educational Institution");
		String Institution = sc.nextLine();
		
		System.out.println("Enter Educational Division");
		String Division = sc.nextLine();
		
		Endowment ed = new EducationalEndowment(Id,Name,Type,Date,Institution,Division);
		System.out.println("Endowment Amount" + ed.calculateEndowment());
		}
		
		if(Type.equals("health")) {
			System.out.println("Enter Health Care Center");
			String center=sc.nextLine();
			
			System.out.println("Enter Holder Age");
			int age=sc.nextInt();
			
			Endowment h1=new HealthEndowment(Id,Name,Type,Date,center,age);
			System.out.println("EndowmentAmount"+h1.calculateEndowment());
		}
		sc.close();
	}
}
		
