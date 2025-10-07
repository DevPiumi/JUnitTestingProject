import com.example.Code;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CodeTest {
    @Test
    public void test() {
        Code code = new Code();
        assertEquals("Hello World!", code.sayHello());
    }
}
