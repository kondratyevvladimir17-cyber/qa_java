import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;
import static org.mockito.Mockito.when;


@RunWith(MockitoJUnitRunner.class)
public class LionTests {

    @Mock
    private Feline felineMock;


    @Test
    public void testGetKittens() throws Exception {
        when(felineMock.getKittens()).thenReturn(1);
        Lion lion = new Lion("Самка");
        lion.setFeline(felineMock);
        int kittens = lion.getKittens();
        assertEquals(1, kittens);
    }

    @Test
    public void testDoesHaveMane() throws Exception {
        Lion lion = new Lion("Самец");
        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void testGetFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(felineMock.getFood("Хищник")).thenReturn(expectedFood);
        Lion lion = new Lion("Самец");
        lion.setFeline(felineMock);
        List<String> food = lion.getFood();
        assertEquals(expectedFood, food);
    }
}