package com.klb;

public class SkipNumber {
public static void main(String[] args) {
	for(int i = 1; i <= 100; i++) {
	    if(i % 10 == 5) {
	        continue;
	    }
	    System.out.print(i + " ");
	}
}
}
