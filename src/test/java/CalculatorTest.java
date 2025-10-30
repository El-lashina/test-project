import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorTest {
    private Calculator calculator;

    @Before
    public void setUp() {
        calculator = new Calculator();
    }

    @Test                     // ❗️ обязательно добавляем аннотацию @Test
    public void whenAdded2Plus2ResultMustBe4() {   // ❗️ создаем именно void метод с именем (+ пустые параметры)// создаем объект класса проверяемого метода
        int result = calculator.add(2, 2);
        assertEquals(4, result);  // ✅ (ожидаемое значение, фактическое значение)
    }

    @Test
    public void when5Minus2ResultMustBe3() {
        int result = calculator.minus(5, 2);
        assertEquals(3, result);
    }

    @Test
    public void when6Del3ResultMustBe2() {
        assertEquals(2, calculator.del(6, 3));
    }

    @Test
    public void when3Proizv2ResultMustBe6() {
            assertEquals(6, calculator.proizv(3, 2));
    }
}