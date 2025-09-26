package piwele.ds;

import org.junit.Test;
import static org.junit.Assert.*;

public class SinglyLinkedListTest {

    @Test
    public void testContains_bug() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        assertTrue("List should contain 'C'", list.contains("C"));
    }
}