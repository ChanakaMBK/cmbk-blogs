package com.java8.interview.questions.qna;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author ChanakaKarunarathna
 */

public class FindDuplicateElementoFString {

	public static void main(String args[]) {
		
		String input = "iliketoreadchanakablogs";
		
		List<String> duplicatValues = Arrays.stream(input.split(""))
		      .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		      .entrySet()
		      .stream()
		      .filter(x -> x.getValue() > 1)
		      .map(Map.Entry::getKey)
		      .collect(Collectors.toList());
		
		System.out.println(duplicatValues);

	}

}
