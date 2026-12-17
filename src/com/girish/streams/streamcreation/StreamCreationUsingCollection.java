package com.girish.streams.streamcreation;

import java.util.List;

public class StreamCreationUsingCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 List<Integer> listOfInts = List.of(1,2,3,4,5,6);
	     listOfInts.stream().forEach(System.out::println);

	}

}
