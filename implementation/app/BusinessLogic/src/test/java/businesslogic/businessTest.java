package businesslogic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;



public class businessTest {
    private EmployeeManager manager;
    @BeforeEach
     void setup() {
         manager = new EmployeeManager();
    }
   @Test
    public void findAllNull() {

       assertThat(manager.findAll()).isNull();

   }
}
