package smsprj.sms;
import java.util.*;
public class Studentregistration 
{
	static HashMap<Integer,Student> sms=new HashMap<Integer,Student>();

	void addStudent() 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Details");
		System.out.println("Enter student id");
		int id=sc.nextInt();
		System.out.println("Enter student Name");
		String name=sc.next();
		System.out.println("Enter student usn");
		String usn=sc.next();
		System.out.println("Enter student sem");
		String sem=sc.next();
		System.out.println("Enter student email");
		String email=sc.next();
		System.out.println("Enter student contact");
		long contact=sc.nextLong();
		System.out.println("Enter department details");
       	int deId=sc.nextInt();
       	System.out.println("Enter department name");
       	String deptName=sc.next();
       	Dept dpt=new Dept(id,deptName);
       	Student std=new Student(id, name, usn, deId, email, contact, dpt);
       	if(!sms.containsKey(id))
       		sms.put(id, std);
       	else
       		System.out.println("Student Alraedy Registered");

	   }
	    void removestudent(int stdId)
	    {
	    	
	    	if(sms.containsKey(stdId))
	    	{
	    		sms.remove(stdId);
	    	}
	    	else
	    		System.out.println("student doesnt exist");
	    }
	    Student searchStd(int stdId)
	    {
	    	return sms.get(stdId);
	    }
	    void printStd()
	    {
	    System.out.println(sms);	
	  }
	    List<Student> searchBydept(String deptName)
	    {
	    	List<Student> ls=new ArrayList<Student>();
	    	for(Student std:sms.values())
	    	{
	    		
	    		if(std.getStdDept().getDeptName().equalsIgnoreCase(deptName))
                ls.add(std);
	    	}
	    	
	    	return ls;
	    }
	    
	    
        public static void main (String[] args) {
        	Studentregistration s=new Studentregistration();
        	Scanner in=new Scanner(System.in);
        	while(true)
        	{
        		System.out.println("\n1 Add Student");
        		System.out.println("2 Remove Student by id");
        		System.out.println("3 Search Student by id");
        		System.out.println("4 Print Statement");
        		System.out.println("5 Search by dept Id ");
        		System.out.println("6 Exit");
        		
        		System.out.println("Enter your choice");
        		int ch=in.nextInt();
        		in.nextLine();
        		switch(ch)
        		{
        		case 1:
        		{
        			s.addStudent();
        			break;
        		}
        		case 2:
        		{
        			System.out.println("Enter the student id");
        			int id=in.nextInt();
        			s.removestudent(id);
        			break;
        		}
        		case 3:
        		{
        			System.out.println("Enter student id");
        			int id=in.nextInt();
        			Student std=s.searchStd(id);
        			if (std!=null)
        			{
        				System.out.println(std);
        			}
        			else
        				System.out.println("No student found");
        			break;
        		}
        		case 4:
        		{
        			s.printStd();
        			break;
        		}
        		case 6:
        		{
        			System.out.println("you Exited");
        			System.exit(0);
        		}
        		case 5:
        		{
        			System.out.println("Enter Dept id");
        			String deptId=in.nextLine();
        			List<Student> std=s.searchBydept(deptId);
        			if (std!=null)
        			{
        				for(Student s1:std)
        				{
        					System.out.println(s1);
        				}
        				
        			}
        			else
        				System.out.println("No student found");
        			break;
        		}
        		
        		
        			
        			}
        		}
        		
        		}
        	
        }



