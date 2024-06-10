package persistence;

import datarecords.Employee;
import datarecords.EmployeeRole;
import datarecords.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class EmployeeServiceImplTest {
    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    void getAll() {
        persistence.getEmployeeService().getAll().forEach(employee -> {
            assertThat(employee.id).isNotNull();
            assertThat(employee.firstname).isNotNull();
            assertThat(employee.lastname).isNotNull();
            assertThat(employee.roles).isNotNull();
        });
    }

    @Test
    void e2e() {
        persistence.getDatabaseProvider().establishConnectionAuthenticated(new User(4, "emp4")); // Test Credentials

        Employee johnLocal = new Employee("John", "Doe", List.of(EmployeeRole.ADMIN));
        Employee johnRemote = persistence.getEmployeeService().insert(johnLocal, "password");

        Employee janeLocal = new Employee("Jane", "Doe", List.of(EmployeeRole.MANAGER, EmployeeRole.ADMIN));
        Employee janeRemote = persistence.getEmployeeService().insert(janeLocal, "password");

        assertThat(persistence.getEmployeeService().getById(johnRemote.id).firstname).isEqualTo(johnLocal.firstname);
        assertThat(persistence.getEmployeeService().getById(johnRemote.id).lastname).isEqualTo(johnLocal.lastname);
        assertThat(persistence.getEmployeeService().getById(janeRemote.id).roles).containsExactlyInAnyOrderElementsOf(janeLocal.roles);

        assertThat(persistence.getEmployeeService().getById(janeRemote.id).firstname).isEqualTo(janeLocal.firstname);
        assertThat(persistence.getEmployeeService().getById(janeRemote.id).lastname).isEqualTo(janeLocal.lastname);
        assertThat(persistence.getEmployeeService().getById(janeRemote.id).roles).containsExactlyInAnyOrderElementsOf(janeLocal.roles);

        Employee johnUpdated = new Employee(johnRemote.id, "Jonathan", "Smith", List.of(EmployeeRole.SALES));
        Employee janeUpdated = new Employee(janeRemote.id, "Janet", "Smith", List.of(EmployeeRole.MANAGER, EmployeeRole.AGENT));

        persistence.getEmployeeService().updateById(johnUpdated, "password");
        persistence.getEmployeeService().updateById(janeUpdated, "password");

        assertThat(persistence.getEmployeeService().getById(johnRemote.id).firstname).isEqualTo(johnUpdated.firstname);
        assertThat(persistence.getEmployeeService().getById(johnRemote.id).lastname).isEqualTo(johnUpdated.lastname);
        assertThat(persistence.getEmployeeService().getById(johnRemote.id).roles).containsExactlyInAnyOrderElementsOf(johnUpdated.roles);

        assertThat(persistence.getEmployeeService().getById(janeRemote.id).firstname).isEqualTo(janeUpdated.firstname);
        assertThat(persistence.getEmployeeService().getById(janeRemote.id).lastname).isEqualTo(janeUpdated.lastname);
        assertThat(persistence.getEmployeeService().getById(janeRemote.id).roles).containsExactlyInAnyOrderElementsOf(janeUpdated.roles);

        persistence.getEmployeeService().deleteById(johnRemote.id);
        persistence.getEmployeeService().deleteById(janeRemote.id);

        assertThat(persistence.getEmployeeService().getById(johnRemote.id)).isNull();
        assertThat(persistence.getEmployeeService().getById(janeRemote.id)).isNull();
    }
}
