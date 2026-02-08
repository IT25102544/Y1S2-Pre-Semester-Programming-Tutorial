public class S2TuteQ5{
	public static void main(String [] args){
	
		Calculator calc=new Calculator();
		
		System.out.println("Expression 1: (3 * 4 + 5 * 7)*(3 * 4 + 5 * 7)");
		int step1=calc.multiply(3,4);
		int step2=calc.multiply(5,7);
		int sum=calc.add(step1,step2);
		int final1=calc.square(sum);
		System.out.println("Result ="+final1);
		
		System.out.println("Expression 2:(4 +7)2 +(8+3)*(4 +7)2 +(8+3)");
		int step3=calc.add(4,7);
		int step4=calc.square(step3);
		int step5=calc.add(8,3);
		int step6=calc.square(step5);
		int final2=calc.add(step4,step6);
		System.out.println("Result ="+final2);
	}
}

class Calculator{
	public int add(int a,int b){
		int result1=a+b;
		return result1;
	}
	public int multiply(int a, int b){
		int result2=a*b;
		return result2;
	}
	public int square(int num){
		int result3=num*num;
		return result3;
	}
}
