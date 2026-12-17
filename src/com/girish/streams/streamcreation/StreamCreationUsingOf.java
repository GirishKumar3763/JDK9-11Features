/**
 * 
 */
package com.girish.streams.streamcreation;

import java.util.stream.Stream;

/**
 * 
 */
public class StreamCreationUsingOf {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stream<Integer> streamOfInts = Stream.of(1,2,3,4,5);
		streamOfInts.forEach(System.out::println);

	}

}
