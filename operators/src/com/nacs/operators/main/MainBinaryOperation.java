package com.nacs.operators.main;
//ctrl+shift+O import short
import com.nacs.operators.UnaryOperation;
import com.nacs.operators.BinaryOperation;
import com.nacs.operators.BitwiseShiftOperation;


public class MainBinaryOperation {
	public static void main(String[] args) {
//		BinaryOperation addition = new BinaryOperation();
//		addition.setOperand1(10);
//		addition.setOperand2(20);
//		int additionResult = addition.addTwoNumbers();
//		System.out.println("Addition result for " + addition.getOperand1() + "and" + addition.getOperand2() + "="
//				+ additionResult);
//
//		BinaryOperation substraction = new BinaryOperation();
//		substraction.setOperand1(10);
//		substraction.setOperand2(additionResult);
//
//		int substractionResult = substraction.substractOperand1FromOperand2();
//		System.out.println("Substraction result for" + substraction.getOperand2() + "=" + substractionResult);
//		
//		UnaryOperation unaryOperation=new UnaryOperation();
//		unaryOperation.postIncrementByOne();
//		int temp=unaryOperation.getOperand1();
//		System.out.println(temp);
//	}
//	
//}
// ctrl+shift+f=format
		
		BitwiseShiftOperation shiftOperation = new BitwiseShiftOperation(-100);
		System.out.println(shiftOperation.leftShiftWithPosition(2));
		System.out.println(shiftOperation.RightShiftWithPosition(2));
	}}


