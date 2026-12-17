package com.girish.streams.streamcreation;

import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

public class StreamCreationUsingStreamBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Builder<String> builder = Stream.<String> builder();
		builder.add("giri")
		       .add("thanju").add("Parthu");
		Stream<String> stringStreams = builder.build();
		stringStreams.forEach(System.out::println);

	}

}
