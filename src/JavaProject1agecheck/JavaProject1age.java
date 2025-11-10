package JavaProject1agecheck;

public class JavaProject1age {
	public void verifyminor() {
		int age = 100;
		
		if (age <1 && age>=5) {
			System.out.println("child");
		}
		else if (age>=6 && age <=17) {
			System.out.println("minor");
		}
		else if (age>=18 && age <=59) {
			System.out.println("major");{
			
			}
			
	}
		
}
 public static void main (String[] args) {
	JavaProject1age javaProject1age =new JavaProject1age();
	javaProject1age.verifyminor();
	
	
}
	
}