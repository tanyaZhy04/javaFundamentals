package module7.task1;

public class SalariedEmployee extends Employee implements Payment{

    private String socialSecurityNumber;
    private double monthlySalary;

    public SalariedEmployee(String employeeId, String socialSecurityNumber, double monthlySalary) {
        super(employeeId);
        this.socialSecurityNumber = socialSecurityNumber;
        this.monthlySalary = monthlySalary;
    }

    @Override
    public void calculatePay() {
        setPayment(monthlySalary);
    }

    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
}
