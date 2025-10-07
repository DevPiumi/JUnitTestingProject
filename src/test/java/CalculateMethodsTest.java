import com.example.CalculateMethods;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

//This defines a test class that contains test methods for verifying how the CalculateMethods class behaves.
//If the class you’re testing is CalculateMethods, the test file is CalculateMethodsTest.
public class CalculateMethodsTest {

    //The test object declaration and This declares a variable (field) to hold an instance of the class you’re testing.
    private CalculateMethods calculateMethods;

    //@BeforeEach tells JUnit to run this method before every test method.
    //It ensures each test starts with a fresh new instance of CalculateMethods.
    @BeforeEach
    public void init() {
        calculateMethods = new CalculateMethods();
    }

    //The first test: the “happy path”
    @Test
    public void testDivide() {

        Assertions.assertEquals(10,calculateMethods.divide(100,10));
        //Calls the actual method: calculateMethods.divide(100, 10)
        //Expected result = 10
        //assertEquals(expected, actual)

    }

    //The second test: the “unhappy path”
    @Test
    public void testDivideByZero() {
        //assertThrows expects that the code inside the lambda (() -> { ... }) throws a specific exception.
        //The first argument ArithmeticException.class is the expected exception type.
        //Inside the lambda, we call calculateMethods.divide(100, 0).
        Assertions.assertThrows(ArithmeticException.class, () -> {
            calculateMethods.divide(100, 0);
        });
    }
}


//Example flow when tests run:
//
//1️⃣ JUnit sees @BeforeEach → runs init() → creates a new CalculateMethods()
//2️⃣ Runs the first test (testDivide())
//3️⃣ Runs init() again → new fresh object
//4️⃣ Runs the second test (testDivideByZero())
