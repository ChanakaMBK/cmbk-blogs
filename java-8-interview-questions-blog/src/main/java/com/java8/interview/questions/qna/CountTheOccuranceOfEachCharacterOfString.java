package com.java8.interview.questions.qna;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author ChanakaKarunarathna
 */

public class CountTheOccuranceOfEachCharacterOfString {

	public static void main(String args[]) {

		String input = "ilovechanakatechs";

		String[] split = input.split("");
		System.out.println("Characters > " + Arrays.toString(split));
		
		Map<String, Long> map = Arrays
				.stream(input.split(""))
		        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println(map);

	}

}
