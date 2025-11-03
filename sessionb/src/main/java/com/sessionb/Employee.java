public class Employee {

    public enum EmployeeType {
        SALESPERSON,
        MANAGER
    }

    public float calculateGrossPayroll(EmployeeType type, float monthSales, float overtimeHours) {
        float baseSalary;

        if (type == EmployeeType.SALESPERSON) {
            baseSalary = 2000f;
        } else if (type == EmployeeType.MANAGER) {
            baseSalary = 2500f;
        }

        if (monthSales >= 1500) {
            baseSalary += 200f;
        } else if (monthSales >= 1000) {
            baseSalary += 100f;
        }

        float overtimePay = overtimeHours * 30f;

        return baseSalary + overtimePay;
    }

    public float calculateNetPayroll(float grossPayroll) {
        float netPayroll;
        float withholding = 0f;

        if (grossPayroll < 2100f) {
            withholding = 0f;
        } else if (grossPayroll < 2500f) {
            withholding = 0.15f;
        } else {
            withholding = 0.18f;
        }

        netPayroll = grossPayroll * (1 - withholding);
        return netPayroll;
    }
}
