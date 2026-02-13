import com.service.EmployeePayrollService;

public class EmployeePayRollMain {
    public static void main(String[] args) {
        EmployeePayrollService service=new EmployeePayrollService();
        service.readEmployeeData();
        service.writeEmployeeData();
    }
}
