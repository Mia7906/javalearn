import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DogTest {

    @Test
    public void nameTest() {
        Dog dog = new Dog("Джек", 4);
        assertEquals("Джек", dog.getName());
    }

    @Test
    public void ageTest() {
        Dog dog = new Dog("Джек", 25);
        assertEquals(25, dog.getAge());
    }


    @Test
    public void updateAge() {
        Dog dog = new Dog("Джек", 2);
        assertThrows(IllegalArgumentException.class, () -> dog.updateAge(-1));
    }

    @Test
    public void updateAge2() {
        Dog dog = new Dog("Джек", 2);
        dog.updateAge(25);
        assertEquals(25, dog.getAge());
    }

    @Test
    public void updateName() {
        Dog dog = new Dog("Джек", 2);
        dog.updateName("Рекс");
        assertEquals("Рекс", dog.getName());
    }


    @Test
    public void newName() {
        Dog dog = new Dog("Бобик", 2);
        assertEquals("Бобик", dog.getName());
    }

    @Test
    public void ageError() {
        assertThrows(IllegalArgumentException.class, () -> new Dog("Джек", -1));
    }

    @Test
    public void ageError2() {
        assertThrows(IllegalArgumentException.class, () -> new Dog("Джек", 26));
    }


}
