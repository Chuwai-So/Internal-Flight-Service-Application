package businesslogic;

import datarecords.Employee;
import datarecords.EmployeeRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import persistence.EmployeeService;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;


public class EmployeeManagerTest {
    private EmployeeManager manager;

    List<EmployeeRole> rolesAgentManager = Arrays.asList(EmployeeRole.AGENT, EmployeeRole.MANAGER);

    List<EmployeeRole> rolesAdminSales = Arrays.asList(EmployeeRole.ADMIN, EmployeeRole.SALES);

    Employee employee1 = new Employee(324, "Hans", "Peters", rolesAdminSales);
    Employee employee2 = new Employee(234, "Petra", "Hummel", rolesAgentManager);
    Employee employee3 = new Employee(456, "Susanne", "Peters", rolesAdminSales);
    Employee employee4 = new Employee(177, "Hdolf", "Atler", rolesAdminSales);
    List<Employee> employees = Arrays.asList(employee1, employee2, employee3);

    @Captor
    ArgumentCaptor<Integer> idCaptor;
    @Captor
    ArgumentCaptor<Employee> employeeCaptor;

    @Mock
    EmployeeService employeeService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        when(employeeService.getAll()).thenReturn(employees);
        manager = new EmployeeManager(employeeService);


    }

    @Test
    public void testFindAll() {
        assertThat(manager.getAll()).isEqualTo(employees);
    }


    //doesnt work yet we should mock
    @Test
    public void testFindSpecificByID() {

        //ACT
        try {

            Employee employee = manager.getSpecific(324);

            assertThat(employee).usingRecursiveComparison().isEqualTo(employee1);

        } catch (Exception e) {

            System.out.println(e);

        }


    }

    @Test
    public void testFindSpecifcByName() {
        try {
            List<Employee> result = manager.getSpecific("Hans", "Peters");
            assertThat(result.size()).isEqualTo(1);
            assertThat(result).containsExactly(employee1);
        } catch (Exception e) {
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
    public void testDeleteEmployee() {

        //ACT
        doNothing().when(employeeService).deleteById(idCaptor.capture());
        manager.delete(234);

        //ASSERT

        assertThat(idCaptor.getValue()).isEqualTo(234);

    }

    @Test
    public void testUpdateEmployee() {

        //ACT
        doNothing().when(employeeService).updateById(employeeCaptor.capture());

        manager.insert(employee1);
        manager.update(new Employee(324, "HArtmut", "Bismarck", rolesAgentManager));
        manager.insert(employee4);
        manager.insert(employee2);
        manager.insert(employee3);

        for (Employee employee : manager.getCurrentList()) {

            System.out.println(employee.getId());

        }

        //ASSERT

        assertThat(employeeCaptor.getValue().id).isEqualTo(324);

    }

    @Test
    public void testFilterByName() {
        when(employeeService.getAll()).thenReturn(employees);
        manager.getAll();
        manager.filterByName();
        System.out.println(manager.getCurrentList());
        assertThat(manager.getCurrentList()).containsExactly(employee2, employee1, employee3);
    }

    @Test
    public void testFilterById() {
        when(employeeService.getAll()).thenReturn(employees);
        manager.getAll();
        manager.filterById();
        System.out.println(manager.getCurrentList());
        assertThat(manager.getCurrentList()).containsExactly(employee2, employee1, employee3);
    }




}
