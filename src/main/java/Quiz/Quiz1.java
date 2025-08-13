package Quiz;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Quiz1 {

	public static void main(String[] args) {
		List<Integer> nums = Arrays.asList(5, 1, 9, 3);
			int max = nums.stream().max((a,b)-> a-b).get();
			System.out.println(max);
		
		
		List<String> items = Arrays.asList("apple", "banana", "orange", "apple");
				long count = items.stream()
						.filter(item -> item.equals("apple"))
						.count();
				System.out.println(count);
				
				List<String> list = Arrays.asList("김","박","정","최");
				for (String str : list) {
					System.out.println(str);
				}
				list.stream().forEach((s)->System.out.println(s)); 
				System.out.println("\n");
					
				int sum = IntStream.rangeClosed(1, 10).sum();
				System.out.println(sum);

	}

}
