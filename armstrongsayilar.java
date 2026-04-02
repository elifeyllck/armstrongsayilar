package TemelKavramlaVeDegiskenler;

public class armstrongsayilar {

	public static void main(String[] args) {
		int a,b,c;
	for(int i=100 ; 999>=i ;i++ ) {
		 
			a=i/100;
			b=(i-(100*a))/10;
			c=(i-(100*a)-(10*b));
			if(i == (a*a*a)+(b*b*b)+(c*c*c)) {
			System.out.println(i + "  sayısı armstrong bir sayıdır");
			}
			
		
	}

	}

}
