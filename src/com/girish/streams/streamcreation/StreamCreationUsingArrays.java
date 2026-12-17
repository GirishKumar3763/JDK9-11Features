package com.girish.streams.streamcreation;

import java.util.Arrays;
import java.util.stream.Stream;

public class StreamCreationUsingArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] array = new String[] {"giri","thanu","hari","parthu"};
		Stream<String> streamOfStrings = Arrays.stream(array);
		streamOfStrings.forEach(System.out::println);

	}

}
