package student_management;
import java.util.*;
public class club {
	int id;
	String name;
	int total_capacity;
	int members;
	int free_slot;
	List<registration>registered;
	List<registration>waiting;
	public club(int id,String name,int total_capacity,int members,int free_slot)
	{
		this.id=id;
		this.name=name;
		this.total_capacity=total_capacity;
		this.members=members;
		this.free_slot=free_slot;
		registered=new ArrayList<>();
		waiting=new ArrayList<>();
		
	}
	public void add_registration(registration r)
	{
		if(registered.size()>free_slot)
		{
			System.out.println("Registration are full and you are added to the queue");
			waiting.add(r);
			
		}
		else
		{
			int c=0;
			for(registration r1:registered)
			{
				if(r1.s.name.equalsIgnoreCase(r.s.name))
				{
					System.out.println("You are already in the registered list");
					c++;
				}
			}
			if(c==0)
			{
				System.out.println("you are registered successfully");
				members+=1;
				free_slot-=1;
				registered.add(r);
				
			}
		}
	}
	public void delete(String name)
	{
		if(registered.size()==0)
		{
			System.out.println("There is no users in registered list");
		}
		else
		{
			
			int c=0;
			int i=0;
			for(registration r:registered)
			{
				if(r.s.name.equalsIgnoreCase(name))
				{
					c=i;
				}
				i++;
			}
			registered.remove(c);
			System.out.println("Student removed successfully");
			
		}
	}
	public void add_queue()
	{
		int c=0;
		int i=0;
		int max=0;
		if(waiting.size()==0)
		{
			System.out.println("There is no users in the queue");
			free_slot+=1;
		}
		else
		{
			
			for(registration r:waiting)
			{
				if(r.s.cgpa>max)
				{
					max=r.s.cgpa;
					c=i;
				}
				i++;
			}
			registered.add(waiting.get(c));
			waiting.remove(i);
			System.out.println("User added in the queue successfully");
		}
		
	}
	
	
}
