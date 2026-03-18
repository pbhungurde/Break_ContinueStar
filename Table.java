package com.klb;

public class Table {
public static void main(String[] args) {
	for(int i = 1; i <= 10; i++) {
	    int result = 9 * i;
	    
	    if(result > 50) {
	        break;
	    }
	    
	    System.out.println("9 * " + i + " = " + result);
	}
}
}
