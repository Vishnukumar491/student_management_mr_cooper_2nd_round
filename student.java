package student_management;
import java.util.*;
public class student {
		String name;
		int cgpa;
		public student(String name,int cgpa)
		{
			this.name=name;
			this.cgpa=cgpa;
		}
		public void show_menu(List<student>stud_list,List<club>club_list,Scanner sc)
		{
			while(true)
			{
				System.out.println("1.Register club\n2.delete\n3.exit\n4.view club\n5.registered club");
				System.out.println("Enter the choice to choose the Service:");
				int ch=sc.nextInt();
				if(ch==1)
				{
					System.out.println("Enter the club id to be registered:");
					int id=sc.nextInt();
					club c1=null;
					for(club c:club_list)
					{
						if(c.id==id)
						{
							registration r=new registration(this,id);
							c.add_registration(r);
						}
					}
				}
				else if(ch==2)
				{
					System.out.println("Enter the club id:");
					int id=sc.nextInt();
					System.out.println("Enter the name to be deleted:");
					String delename=sc.next();
					int c2=0;
					while(c2==0)
					{
						
						club c1=null;
						for(club c:club_list)
						{
							if(c.id==id)
							{
								c2++;
								c.delete(delename);
								c.add_queue();
							}
						}
						if(c2==0)
						{
							System.out.println("Enter valid club id");
						}
					}
					
				}
				else if(ch==3)
				{
					break;
				}
				else if(ch==4)
				{
					System.out.println("club_id    clubname    club_capacity");
					for(club c:club_list)
					{
						System.out.println(c.id+"    "+c.name+"    "+c.free_slot);
					}
				}
				else if(ch==5)
				{
					for(club c:club_list)
					{
						for(registration r:c.registered)
						{
							if(r.s.name.equalsIgnoreCase(name))
							{
								System.out.println(c.name+"  "+r.s.name);
							}
						}
					}
				}
				
			}
		}
}
