package module10.task1;

import java.util.LinkedList;
import java.util.List;

import static module10.task1.ListTransformator.*;

public class Main {
    public static void main(String[] args) {
        int k;
        List<Integer> myCollection = new LinkedList<>();
        for(int i = 0; i < 10; i++){
            myCollection.add((int) (Math.random() * 200) - 100);
        }

        //inputFiveNumbersToTheList(myCollection);

        System.out.println("Initial collection:\n" + myCollection);

        swapMaxMin(myCollection);
        System.out.println("\nCollection after swapping min and max elements:\n" + myCollection);

        insertBeforeFirstNegative(myCollection);
        System.out.println("\nInserting random three-digit element before first negative:\n" + myCollection);

        insertZeros(myCollection);
        System.out.println("\nInserting zeros between pairs of negative and positive elements:\n" + myCollection);

        k =  (int) (Math.random() * myCollection.size());  //inputK(myCollection.size());
        List<Integer> list1 = partialCopyOf(myCollection,0,  k, false);
        List<Integer> list2 = partialCopyOf(myCollection, k,  myCollection.size(), true);
        System.out.println("\nList-copy of the first "+ k + " elements:\n" + list1);
        System.out.println("Reversed list-copy of the rest elements:\n" + list2);

        if(removeLastEven(myCollection)) System.out.println("\nList after removing last even:");
        else System.out.println("\nThere is no even numbers in the list");
        System.out.println(myCollection);

        removeAfterMin(myCollection);
        System.out.println("\nList after removing element after min:\n" + myCollection);
    }
}
