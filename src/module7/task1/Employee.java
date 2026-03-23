package module7.task1;

public abstract class Employee implements Comparable{
    private String employeeId;
    private double payment;

    public Employee(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getPayment() {
        return payment;
    }

    public void setPayment(double payment) {
        this.payment = payment;
    }

    @Override
    public int compareTo(Object o) {
        if(o instanceof Employee e){
            return Double.compare(e.payment, this.payment);
        }
        throw new IllegalArgumentException("Object should instance of Employee");
    }

    @Override
    public String toString() {
        return String.format("Employee id: %s, payment: %.2f", employeeId, payment);
    }
}

