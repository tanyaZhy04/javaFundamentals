package module7.task1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Employee[] emps = new Employee[]{
                new SalariedEmployee("01", "001", 12_500.50),
                new SalariedEmployee("02", "002", 15_123.15),
                new ContractEmployee("03", "003", 750.45, 20),
                new ContractEmployee("04", "004", 625.35, 15),
        };
        for (Employee e: emps) {
            if(e instanceof SalariedEmployee se){
                se.calculatePay();
            }
            if(e instanceof ContractEmployee ce){
                ce.calculatePay();
            }
        }
        System.out.println("Original list:");
        for (Employee e: emps) {
            System.out.println(e);
        }
        Arrays.sort(emps);
        System.out.println("\nSorted by payment:");
        for (Employee e: emps) {
            System.out.println(e);
        }
    }
}
