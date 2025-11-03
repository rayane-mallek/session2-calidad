import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class EmployeeTest {

    private Employee employee;

    @Before
    public void setUp() {
        employee = new Employee();
    }

    @Test
    public void testGrossPayroll_Salesperson_NoBonus() {
        float result = employee.calculateGrossPayroll(Employee.EmployeeType.SALESPERSON, 999, 0);
        assertEquals(2000f, result, 0.01);
    }

    @Test
    public void testGrossPayroll_Salesperson_FirstBonus() {
        float result = employee.calculateGrossPayroll(Employee.EmployeeType.SALESPERSON, 1000, 0);
        assertEquals(2100f, result, 0.01);
    }

    @Test
    public void testGrossPayroll_Salesperson_SecondBonus() {
        float result = employee.calculateGrossPayroll(Employee.EmployeeType.SALESPERSON, 1500, 0);
        assertEquals(2200f, result, 0.01);
    }

    @Test
    public void testGrossPayroll_Manager_SecondBonus_WithOvertime() {
        float result = employee.calculateGrossPayroll(Employee.EmployeeType.MANAGER, 1500, 2);
        assertEquals(2500 + 200 + (2 * 30), result, 0.01);
    }

    @Test
    public void testNetPayroll_NoWithholding() {
        float result = employee.calculateNetPayroll(2099);
        assertEquals(2099, result, 0.01);
    }

    @Test
    public void testNetPayroll_FirstThreshold() {
        float result = employee.calculateNetPayroll(2100);
        assertEquals(2100 * 0.85f, result, 0.01);
    }

    @Test
    public void testNetPayroll_SecondThreshold() {
        float result = employee.calculateNetPayroll(2500);
        assertEquals(2500 * 0.82f, result, 0.01);
    }

    @Test
    public void testNetPayroll_MiddleValue() {
        float result = employee.calculateNetPayroll(2300);
        assertEquals(2300 * 0.85f, result, 0.01);
    }
}
