package com.nacs.datatypes.typecasting;

public class DemoPro {

	public static void main(String[] args) {
		/*byte byteVariable=10;
		long longVariable=20;
		byteVariable=(byte)(byteVariable+longVariable);
		byteVariable + longVariable;*/
		
		int no1=10;
		int no2=20;
		if(no1>no2)
			System.out.println("no1 is greater than no2");
		else
			System.out.println("no2 is greater than no1");
		String result=no1>no2?"no1 is greater than no2":"no2 is greater than no1";

	}

}
