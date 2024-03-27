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

    Employee employee1 = new Employee(324, "Hans", "Peters", rolesAdminSales);
    Employee employee2 = new Employee(234, "Petra", "Hummel", rolesAgentManager);
    Employee employee3 = new Employee(456, "Susanne", "Peters", rolesAdminSales);


    @BeforeEach
     void setup() {
        manager = new EmployeeManager();

        manager.employeeList.add(employee1);
        manager.employeeList.add(employee2);
        manager.employeeList.add(employee3);

    }

   @Test
    public void findAllNull() {

       assertThat(manager.findAll()).isNull();

   }


   //doesnt work yet we should mock
   @Test
    public void testFindSpecificByID(){

       //ACT
       try{

           Employee employee = manager.findSpecific(324);

           assertThat(employee).usingRecursiveComparison().isEqualTo(employee1);

       }catch (Exception e){

           System.out.println(e);

       }



   }

}
