package businesslogic;

import datarecords.Employee;
import datarecords.EmployeeRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;



public class businessTest {
    private EmployeeManager manager;

    List<EmployeeRole> rolesAgentManager = Arrays.asList(EmployeeRole.AGENT,EmployeeRole.MANAGER);

    List<EmployeeRole> rolesAdminSales = Arrays.asList(EmployeeRole.ADMIN,EmployeeRole.SALES);



    @BeforeEach
     void setup() {
        manager = new EmployeeManager();

        manager.employeeList.add(new Employee(324, "Hans", "Peters", rolesAdminSales));
        manager.employeeList.add(new Employee(234, "Petra", "Hummel", rolesAgentManager));
        manager.employeeList.add(new Employee(456, "Susanne", "Peters", rolesAdminSales));

    }

   @Test
    public void findAllNull() {

       assertThat(manager.findAll()).isNull();

   }

   @Test
    public void testFindSpecificByID(){

       //ACT

       //ASSERT


   }

}
