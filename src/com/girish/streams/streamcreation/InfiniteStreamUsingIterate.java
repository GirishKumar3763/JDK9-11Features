package com.girish.streams.streamcreation;

import java.util.stream.Stream;

public class InfiniteStreamUsingIterate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream<Integer> intStream = Stream.iterate(0, n->n+2).limit(10);
		intStream.forEach(System.out::println);
	}

}
