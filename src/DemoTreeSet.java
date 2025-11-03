import com.sun.source.tree.Tree;

import java.util.*;

public class DemoTreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> treeSet = new TreeSet<>();
        System.out.println("treeSet = " + treeSet);
        System.out.println("treeSet.isEmpty() = " + treeSet.isEmpty());
        treeSet.add(45);
        boolean result = treeSet.add(45);
        System.out.println("result = " + result);
        System.out.println("treeSet = " + treeSet);
        System.out.println("treeSet.size() = " + treeSet.size());
        //add 5 more elements 25, 14, 87, 33, 24
        treeSet.add(25);
        System.out.println("treeSet = " + treeSet);
        treeSet.add(14);
        treeSet.add(87);
        System.out.println("treeSet = " + treeSet);
        treeSet.add(33);
        treeSet.add(24);
        System.out.println("treeSet = " + treeSet);

        List<Integer> integers = Arrays.asList(112,478,487, 77, 87, 5,5);

        System.out.println("treeSet.addAll(integers) = " + treeSet.addAll(integers));
        System.out.println("treeSet = " + treeSet);
        System.out.println("treeSet.remove(45) = " + treeSet.remove(45));
        System.out.println("treeSet.remove(1) = " + treeSet.remove(1));
        System.out.println("treeSet = " + treeSet);
        System.out.println("treeSet.contains(33) = " + treeSet.contains(33));

        Integer first = treeSet.first();
        Integer last = treeSet.last();
        System.out.println("first = " + first);
        System.out.println("last = " + last);
        SortedSet<Integer> integers1 = treeSet.headSet(77);
        System.out.println("integers1 = " + integers1);
        SortedSet<Integer> integers2 = treeSet.tailSet(73);
        System.out.println("integers2 = " + integers2);
        NavigableSet<Integer> integers3 = treeSet.tailSet(73, true);
        System.out.println("integers3 = " + integers3);
        System.out.println("treeSet.subSet(24, 478) = " + treeSet.subSet(24, 478));

        System.out.println("treeSet = " + treeSet);
        Integer lower = treeSet.lower(30);
        System.out.println("lower = " + lower);
        System.out.println("treeSet.higher(33) = " + treeSet.higher(33));

        System.out.println("treeSet.floor(32) = " + treeSet.floor(32));
        System.out.println("treeSet.ceiling(56) = " + treeSet.ceiling(56));
        System.out.println("treeSet = " + treeSet);
        Integer pollFirst = treeSet.pollFirst();
        Integer pollLast = treeSet.pollLast();
        System.out.println("pollFirst = " + pollFirst);
        System.out.println("pollLast = " + pollLast);
        System.out.println("treeSet = " + treeSet);

        NavigableSet<Integer> descendingSet = treeSet.descendingSet();

        System.out.println("descendingSet = " + descendingSet);

        descendingSet.add(51);
        System.out.println("descendingSet = " + descendingSet);
        System.out.println("treeSet = " + treeSet);
        treeSet.add(86);

        System.out.println("descendingSet = " + descendingSet);
        System.out.println("treeSet = " + treeSet);


        }
}
