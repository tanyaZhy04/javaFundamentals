package module7.task1;

public class ContractEmployee extends Employee implements Payment{

    private String federalTaxIdNumber;
    private double hourRate;
    private int workedHours;

    public ContractEmployee(String employeeId, String federalTaxIdNumber, double hourRate, int workedHours) {
        super(employeeId);
        this.federalTaxIdNumber = federalTaxIdNumber;
        this.hourRate = hourRate;
        this.workedHours = workedHours;
    }

    @Override
    public void calculatePay() {
        setPayment(hourRate * workedHours);
    }

    public void setHourRate(double hourRate) {
        this.hourRate = hourRate;
        calculatePay();
    }

    public void setWorkedHours(int workedHours) {
        this.workedHours = workedHours;
        calculatePay();
    }

    public String getFederalTaxIdNumber() {
        return federalTaxIdNumber;
    }
}
