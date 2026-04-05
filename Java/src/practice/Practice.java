package practice;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.Vector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Practice {

	static class Test {
		static int age;

		Test test() {

			return null;
		}
	}

	Test test = new Test().test();

	public static void main(String[] args) {
		Practice p1 = new Practice();
//      p1.solve();
//		p1.streamPractice();
//		p1.findDuplicateElemetsUsingStream();
//		p1.enumerations();
//		p1.iterators();
//		p1.listIterators();
		p1.hashSet();

	}

	private void hashSet() {
		HashSet h = new HashSet();
		h.add("B");
		h.add("C");
		h.add("D");
		h.add("Z");
		h.add(null);
		h.add(10);
		System.out.println(h);
		
	}

	private void listIterators() {
		LinkedList l = new LinkedList();
		l.add("balakrishna");
		l.add("venki");
		l.add("chiru");
		l.add("nag");
		System.out.println(l);
		ListIterator itr = l.listIterator();
		while (itr.hasNext()) {
			String s = (String) itr.next();
			if (s.equals("venki")) {
				itr.remove();
			} else if (s.equals("nag")) {
				itr.add("chaitu");
			} else if (s.equals("chiru")) {
				itr.set("charan");
			}
		}
		System.out.println(l);

	}

	private void iterators() {
		ArrayList l = new ArrayList();
		for (int i = 0; i <= 10; i++) {
			l.add(i);
		}
		Iterator itr = l.iterator();
		while (itr.hasNext()) {
			Integer i = (Integer) itr.next();
			if (i % 2 == 0) {
				System.out.println(i);
			} else {
				itr.remove();
			}
		}
		System.out.println(l);
	}

	private void enumerations() {
		Vector v = new Vector();
		for (int i = 0; i <= 10; i++) {
			v.addElement(i);
		}
		Enumeration e = v.elements();
		while (e.hasMoreElements()) {
			Integer I = (Integer) e.nextElement();
			if (I % 2 == 0) {
				System.out.println(I);
			}
		}
		System.out.println(v);

	}

	private void findDuplicateElemetsUsingStream() {
		List<Integer> list = Arrays.asList(1, 2, 2, 5, 3, 6, 3);
		list.stream().filter(e -> Collections.frequency(list, e) > 1).collect(Collectors.toSet())
				.forEach(System.out::println);
		String a = null;
		a.equals("asd");
	}

	private void streamPractice() {
		// ways to create a stream object

		// 1 - blank
		Stream<Object> emptyStream = Stream.empty();

		// 2 - array
		String names[] = { "Durgesh", "Uttam", "Ankit", "Divya" };

		Stream<String> stream1 = Stream.of(names);
		stream1.forEach(e -> {
			System.out.println(e);
		});

		// 3 - builder
		Stream<Object> streamBilder = Stream.builder().build();

		// 4 - intstream
		IntStream stream = Arrays.stream(new int[] { 2, 4, 65, 3, 564 });
		stream.forEach(e -> {
			System.out.println(e);
		});

		// 5 - Collections - List, Set
		List<Integer> list2 = new ArrayList<>();
		list2.add(12);
		list2.add(34);
		list2.add(23);
		list2.add(78);

		Stream<Integer> stream2 = list2.stream();
		stream2.forEach(e -> {
			System.out.println(e);
		});

		// filter(Predicate)
		// Predicate - boolean valued function
		// e -> e > 10zzz
		List<String> names1 = List.of("Aman", "Ankit", "Abhinav", "Durgesh");
		names1.stream().forEach(e -> {
			System.out.println(e);
		});
		List<String> newNames1 = names1.stream().filter(e -> e.startsWith("A")).collect(Collectors.toList());
		System.out.println("newNames = " + newNames1);
		// shortcut
		newNames1.stream().forEach(System.out::println);

		// map
		List<Integer> numbers = List.of(23, 4, 2, 5, 7, 4);
		List<Integer> newNumbers = numbers.stream().map(e -> e * e).collect(Collectors.toList());
		System.out.println("newNumbers = " + newNumbers);

		// sorted
		numbers.stream().sorted().forEach(System.out::println);

		// min and max
		Integer min = numbers.stream().min((x, y) -> x.compareTo(y)).get();
		System.out.println("Min = " + min);

		Integer max = numbers.stream().max((x, y) -> x.compareTo(y)).get();
		System.out.println("Max = " + max);

	}

	private void solve() {
		Scanner sc = new Scanner(System.in);
		long no2 = sc.nextLong();
		double no1 = sc.nextDouble();

		System.out.println(no1);

		System.out.println(Math.abs(-14.5));

		int[] array = new int[10];
		int array2[] = new int[10];
		int a = 1;
		String name = "Ayush"; // more optimised
		String name2 = new String("Ayush");
		String name3 = new String("Ayush");

		name = "Aa";
		System.out.println(name);

		if (name2 == name3)
			System.out.println("Y");
		else
			System.out.println("N");

		if (name2.equals(name3))
			System.out.println("Y");
		else
			System.out.println("N");
	}
}
