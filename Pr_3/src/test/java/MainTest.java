import org.example.Main;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void testMainSuccess() {
        System.setIn(new ByteArrayInputStream("10\n5\n+\n".getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        assertTrue(out.toString().contains("Результат: 15.0"));
    }

    @Test
    void testMainInvalidNumber() {
        System.setIn(new ByteArrayInputStream("abc\n".getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        assertTrue(out.toString().contains("Помилка: введено не число"));
    }

    @Test
    void testMainUnknownOperation() {
        System.setIn(new ByteArrayInputStream("4\n2\n%\n".getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        assertTrue(out.toString().contains("Невідома операція"));
    }

    @Test
    void testMainDivisionByZero() {
        System.setIn(new ByteArrayInputStream("8\n0\n/\n".getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        assertTrue(out.toString().contains("Ділення на нуль неможливе"));
    }
}