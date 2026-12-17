package com.girish.streams.streamcreation;

import java.util.Random;
import java.util.stream.Stream;

public class InfiniteStreamCreationUsingGenerate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random random = new Random();
		Stream<Integer> intStream = Stream.generate(()-> random.nextInt(50)).limit(5);
		intStream.forEach(System.out::println);
		

	}

}
