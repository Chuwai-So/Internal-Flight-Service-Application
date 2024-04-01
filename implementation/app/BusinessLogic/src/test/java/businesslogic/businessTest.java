package businesslogic;

import datarecords.Employee;
import datarecords.EmployeeRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import org.mockito.MockitoAnnotations;
import persistence.EmployeeService;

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
    List<Employee> employees = Arrays.asList(employee1, employee2, employee3);

    @Mock
    EmployeeService employeeService;

    @BeforeEach
     void setup() {
        MockitoAnnotations.openMocks(this);
        manager = new EmployeeManager(employeeService);
        when(employeeService.getAll()).thenReturn(employees);


    }

   @Test
    public void testFindAll() {
       assertThat(manager.findAll()).isEqualTo(employees);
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
