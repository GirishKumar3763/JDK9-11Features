package com.girish.streams.streamcreation;

import java.util.stream.Stream;

public class StreamCreationUsingEmptyStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream<String> emptyStream = Stream.empty();
		emptyStream.forEach(System.out::println);

	}

}
