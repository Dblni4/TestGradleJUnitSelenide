package junit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class JUnitTest {

    @BeforeEach
    public void beforeEach() {
        System.out.println(" Это beforeEach");
    }

    @AfterEach
    public void afterEach() {
        System.out.println(" Это afterEach");
    }

    @Test
    public void firstTest() {
        System.out.println("     Это firstTest");
        assertTrue(3 > 2);
    }


    @Test
    public void secondTest() {
        System.out.println("     Это secondTest");
        assertTrue(3 > 2);
    }
}
