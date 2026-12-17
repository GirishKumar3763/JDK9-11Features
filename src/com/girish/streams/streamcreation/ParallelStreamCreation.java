package com.girish.streams.streamcreation;

import java.util.List;

public class ParallelStreamCreation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
      List<Integer> listOfInts = List.of(1,2,3,4,5,6);
      listOfInts.parallelStream().forEach(System.out::println);
      System.out.println("--for each order--");
      listOfInts.parallelStream().forEachOrdered(System.out::println);

	}

}
