package com.girish.streams.streamcreation;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamCeationUsingPrimitiveStreams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> intList = IntStream.of(1,2,3,4,5).boxed().collect(Collectors.toList());
		intList.forEach(System.out::println);
		
		IntStream.rangeClosed(6, 10)
        .forEach(System.out::println);
		
	}

}
