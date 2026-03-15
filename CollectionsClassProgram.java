package StringPrograms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsClassProgram {

	public static void main(String[] args) 
	{
		  // Creating a List
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C");
        list.add("Java");   // duplicate for frequency()

        System.out.println("Original List: " + list);

        // ------------------ sort() ------------------
        Collections.sort(list);
        System.out.println("\nAfter sort(): " + list);

        // ------------------ reverse() ------------------
        Collections.reverse(list);
        System.out.println("After reverse(): " + list);

        // ------------------ shuffle() ------------------
        Collections.shuffle(list);
        System.out.println("After shuffle(): " + list);

        // ------------------ max() & min() ------------------
        System.out.println("\nMax element: " + Collections.max(list));
        System.out.println("Min element: " + Collections.min(list));

        // ------------------ frequency() ------------------
        System.out.println("\nFrequency of 'Java': " + Collections.frequency(list, "Java"));

        // ------------------ swap() ------------------
        Collections.swap(list, 0, 1);
        System.out.println("\nAfter swap(0,1): " + list);

        // ------------------ fill() ------------------
        List<String> fillList = new ArrayList<>(Collections.nCopies(5, "X"));
        System.out.println("\nList created using nCopies(): " + fillList);
        Collections.fill(fillList, "Filled");
        System.out.println("After fill(): " + fillList);

        // ------------------ copy() ------------------
        List<String> copySource = new ArrayList<>();
        copySource.add("A");
        copySource.add("B");
        copySource.add("C");

        List<String> copyDest = new ArrayList<>();
        copyDest.add("1");
        copyDest.add("2");
        copyDest.add("3");

        System.out.println("\nBefore copy(): ");
        System.out.println("Source: " + copySource);
        System.out.println("Destination: " + copyDest);

        Collections.copy(copyDest, copySource);  // dest ← source
        System.out.println("After copy(): " + copyDest);

        // ------------------ replaceAll() ------------------
        Collections.replaceAll(copyDest, "B", "Beta");
        System.out.println("\nAfter replaceAll(): " + copyDest);

        // ------------------ binarySearch() ------------------
        List<Integer> numbers = new ArrayList<>();
        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        Collections.sort(numbers);  // must sort first!
        System.out.println("\nSorted Numbers: " + numbers);

        int index = Collections.binarySearch(numbers, 40);
        System.out.println("Index of 40 using binarySearch(): " + index);
	}

}
