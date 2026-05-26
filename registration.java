package student_management;

public class registration {
	student s;
	int club_id;
	public registration(student s,int club_id)
	{
		this.s=s;
		this.club_id=club_id;
	}
	public void reduce_count(club c)
	{
		c.members+=1;
		c.free_slot-=1;
	}
}
