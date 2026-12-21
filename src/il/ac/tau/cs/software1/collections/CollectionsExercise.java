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
		Map<Character, Integer> result = new HashMap<>();

		for (int i = 0; i < mapsList.size(); i++){
			Map<Character, Set<String>> dict = mapsList.get(i);
			for (Character c: dict.keySet()){
				Set<String> words = dict.get(c);
				if (!result.containsKey(c)){
					result.put(c, 0);
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> countIn = counts.get(c);
				for (String s: words){
					int newCount = countIn.getOrDefault(s, 0) + 1;
					countIn.put(s, newCount);
					if (newCount > result.get(c)){
						result.put(c, newCount);
					}
				}
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a,b) -> Double.compare(Math.cos(a%p), Math.cos(b%p)));
		return result;
	}
}
