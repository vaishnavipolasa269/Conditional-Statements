package conditionastastements;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=25;
		int c=18;
		if(a>b&&a>c) {
			if(b>c) {
				System.out.println(b);
			}
			else {
				System.out.println(c);
			}
		}
		else if(b>a&&b>c) {
			if(a>c) {
				System.out.println(a);
				
			}
			else {
				System.out.println(c);
			}
		}
		else {
			if(a>b) {
				System.out.println(a);
				
			}
			else {
				System.out.println(b);
			}
		}
		

	}

}
