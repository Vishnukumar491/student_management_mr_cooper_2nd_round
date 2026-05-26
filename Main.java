package student_management;
import java.util.*;
public class Main {
	public static List<student>student_list=new ArrayList<>();
	public static List<club>club_list=new ArrayList<>();
	public static void main(String[] args)
	{
		club_list.add(new club(1,"sports",1,0,2));
		club_list.add(new club(2,"food",1,0,1));
		club_list.add(new club(3,"tamil",1,0,1));
		Scanner sc=new Scanner(System.in);
	
		System.out.println("Welcome to Student mangement system");
		while(true)
		{
			System.out.println("1.login\n2.exit");
			int ch=sc.nextInt();
			if(ch==1)
			{
				
				System.out.println("Enter you name");
				String name=sc.next();
				System.out.println("Enter your CGPA:");
				int cgpa=sc.nextInt();
				student s=new student(name,cgpa);
				student_list.add(s);
				s.show_menu(student_list,club_list,sc);
			}
			else if(ch==2)
			{
				break;
			}
		}
		
		
	}
}
