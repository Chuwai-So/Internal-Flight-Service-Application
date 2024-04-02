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
    Employee employee4 = new Employee(177, "Hdolf","Atler", rolesAdminSales);
    List<Employee> employees = Arrays.asList(employee1, employee2, employee3);

    @Mock
    EmployeeService employeeService;

    @BeforeEach
     void setup() {
        MockitoAnnotations.openMocks(this);
        manager = new EmployeeManager(employeeService);


    }

   @Test
    public void testFindAll() {
        when(employeeService.getAll()).thenReturn(employees);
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
   @Test
    public void testFindSpecifcByName() {
        try {
           List<Employee> result = manager.findSpecific("Hans", "Peters");
           assertThat(result.size()).isEqualTo(1);
           assertThat(result).containsExactly(employee1);
        }catch (Exception e) {
            System.out.println(e);
        }
   }

   @Test
    public void testInsertEmployee() {
        //For the moment, this tests that when the insert() from manager is called,
       // the insert() from the employeeService is also called successfully
        manager.insert(employee4);
        verify(employeeService).insert(employee4);
   }

    @Test
    public void testInsertEmployeeWithNonNullId() {
        Employee employeeWithId = new Employee(324, "Hans", "Peters", rolesAdminSales);
        when(employeeService.insert(any(Employee.class))).thenThrow(IllegalArgumentException.class);
        assertThatThrownBy(() -> manager.insert(employeeWithId)).isInstanceOf(IllegalArgumentException.class);
    }


}
