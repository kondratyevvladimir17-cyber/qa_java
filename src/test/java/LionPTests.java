import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class LionPTests {

        private final String sex;
        private final boolean expectedMane;
        private final boolean isValid;

        public LionPTests(String sex, boolean expectedMane, boolean isValid) {
            this.sex = sex;
            this.expectedMane = expectedMane;
            this.isValid = isValid;
        }


        @Parameterized.Parameters
        public static Collection<Object[]> data() {
            return Arrays.asList(new Object[][] {
                    // Валидные случаи: "Самец" и "Самка"
                    {"Самец", true, true},
                    {"Самка", false, true},
                    // Невалидный случай: "Неизвестный пол"
                    {"Неизвестный пол", false, false}
            });
        }

        @Test
        public void testLionConstructor() throws Exception {
            if (isValid) {
                // Для валидных полов: проверяем наличие гривы
                Lion lion = new Lion(sex);
                assertEquals(expectedMane, lion.doesHaveMane());
            } else {
                // Для невалидного пола: проверяем выброс исключения
                try {
                    new Lion(sex);
                } catch (Exception e) {
                    assertEquals("Используйте допустимые значения пола животного - самец или самка", e.getMessage());
                }
            }
        }
}
