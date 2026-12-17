package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
	Map<Character, Map<String, Integer>> counts = new HashMap<>();
	for (Map<Character, Set<String>> map : mapsList) {
		for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
			char key = entry.getKey();
			if (!counts.containsKey(key)) {
				counts.put(key, new HashMap<>());
			}
			Map<String, Integer> inner = counts.get(key);
			for (String value : entry.getValue()) {
				inner.put(value, inner.getOrDefault(value, 0) + 1);
			}
		}
	}

	Map<Character, Integer> result = new HashMap<>();
	for (char key : counts.keySet()) {
		int max = 0;
		for (int count : counts.get(key).values()) {
			if (count > max) {
				max = count;
			}
		}
		result.put(key, max);
	}
	return result;
}
	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> newList = new ArrayList<>(lst);
    	Collections.sort(newList, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));
    	return newList;
	}

	
}
