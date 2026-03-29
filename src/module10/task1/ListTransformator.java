package module10.task1;

import inputCheckException.InputChecker;

import java.util.ArrayList;
import java.util.List;

public class ListTransformator {

    public static void inputFiveNumbersToTheList(List<Integer> myCollection){
        for(int i = 0; i < 5; i++){
            try {
                myCollection.add(InputChecker.inputInteger("Input integer number from the gap [-100, 100]:"));
                if(myCollection.get(i) < -100 || myCollection.get(i) > 100) throw new IllegalArgumentException("Wrong number!");

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static int inputK(int size){
        int k;
        while (true) {
            try {
                k =  InputChecker.inputInteger("\nInput integer number from the gap [0, " + size + "]:");
                if(size < k || k < 0) throw new IllegalArgumentException("Wrong number!");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return k;
    }

    public static boolean removeLastEven(List<Integer> list) {
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) % 2 == 0) {
                list.remove(i);
                return true;
            }
        }
        return false;
    }

    public static void removeAfterMin(List<Integer> list) {
        int iMin = findMinMax(list)[0][0];
        if(iMin < list.size() - 1) list.remove(iMin + 1);
    }

    private static int[][] findMinMax(List<Integer> coll){
        int iMax = 0, max = coll.get(iMax);
        int iMin = 0, min = coll.get(iMin);
        for (int i = 0, el; i < coll.size(); i++) {
            el = coll.get(i);
            if(el > max){
                iMax = i;
                max = el;
            }
            if(el < min){
                iMin = i;
                min = el;
            }
        }
        return new int[][]{{iMin, min},{iMax, max}};
    }

    /**
     * @param list collection from which elements are copied
     * @param start index, from which elements of the list starts to be copied
     * @param end index, of the end of copying
     * @param reverseOrder boolean parameter, which determines in which order the element will be after copying
     * @return list of copied n = end - start elements in given order
     */
    public static List<Integer> partialCopyOf(List<Integer> list, int start, int end, boolean reverseOrder) {
        List<Integer> res = new ArrayList<>();
        for (int i = start; i < end; i++) {
            res.add(list.get(i));
        }
        if (reverseOrder) {
            res = res.reversed();
        }
        return res;
    }

    public static void swapMaxMin(List<Integer> coll){
        int[][] minMax = findMinMax(coll);
        coll.set(minMax[1][0], minMax[0][1]);
        coll.set(minMax[0][0], minMax[1][1]);
    }

    public static void insertBeforeFirstNegative(List<Integer> coll){
        for(int i = 0; i < coll.size(); i++){
            if(coll.get(i) < 0) {
                coll.add(i, (int) (Math.random() * 1000));
                break;
            }
        }
    }

    public static void insertZeros(List<Integer> coll){
        for (int i = 0; i < coll.size() - 1; i++) {
            if(doInsertZero(coll.get(i), coll.get(i + 1))) {
                coll.add(++i, 0);
            }
        }
    }

    private static boolean doInsertZero(int a, int b) {
        return (a < 0 && b > 0) || (a > 0 && b < 0);
    }
}
