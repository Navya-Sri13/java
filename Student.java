package day2;
public class Student {
    //Declaration of States
	String StdName;
	int RegNum;
	String Branch;
	double Percentage;
	public static void main(String[] args) {
     Student S1=new Student();
     S1.StdName="Scott";
     S1.RegNum=1001;
     S1.Branch="CSE";
     S1.Percentage=89.9;
     System.out.println("Student Name :"+S1.StdName);
     System.out.println("Register Number :"+S1.RegNum);
     System.out.println("Branch :"+S1.Branch);
     System.out.println("Percentage :"+S1.Percentage);
     Student S2=new Student();
     S2.StdName="Smith";
     S2.RegNum=1002;
     S2.Branch="ECE";
     S2.Percentage=99.9;
     System.out.println("Student Name :"+S2.StdName);
     System.out.println("Register Number :"+S2.RegNum);
     System.out.println("Branch :"+S2.Branch);
     System.out.println("Percentage :"+S2.Percentage);
     //create 3 more objects
	}

}
