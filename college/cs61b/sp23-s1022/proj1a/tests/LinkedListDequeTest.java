import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.List;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDequeTest {

     @Test
     @DisplayName("LinkedListDeque has no fields besides nodes and primitives")
     void noNonTrivialFields() {
         Class<?> nodeClass = NodeChecker.getNodeClass(LinkedListDeque.class, true);
         List<Field> badFields = Reflection.getFields(LinkedListDeque.class)
                 .filter(f -> !(f.getType().isPrimitive() || f.getType().equals(nodeClass) || f.isSynthetic()))
                 .toList();

         assertWithMessage("Found fields that are not nodes or primitives").that(badFields).isEmpty();
     }

     @Test
     /** In this test, we have three different assert statements that verify that addFirst works correctly. */
     public void addFirstTestBasic() {
         Deque<String> lld1 = new LinkedListDeque<>();

         lld1.addFirst("back"); // after this call we expect: ["back"]
         assertThat(lld1.toList()).containsExactly("back").inOrder();

         lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
         assertThat(lld1.toList()).containsExactly("middle", "back").inOrder();

         lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]
         assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();

         /* Note: The first two assertThat statements aren't really necessary. For example, it's hard
            to imagine a bug in your code that would lead to ["front"] and ["front", "middle"] failing,
            but not ["front", "middle", "back"].
          */
     }

     @Test
     /** In this test, we use only one assertThat statement. IMO this test is just as good as addFirstTestBasic.
      *  In other words, the tedious work of adding the extra assertThat statements isn't worth it. */
     public void addLastTestBasic() {
         Deque<String> lld1 = new LinkedListDeque<>();

         lld1.addLast("front"); // after this call we expect: ["front"]
         lld1.addLast("middle"); // after this call we expect: ["front", "middle"]
         lld1.addLast("back"); // after this call we expect: ["front", "middle", "back"]
         assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
     }

     @Test
     /** This test performs interspersed addFirst and addLast calls. */
     public void addFirstAndAddLastTest() {
         Deque<Integer> lld1 = new LinkedListDeque<>();

         /* I've decided to add in comments the state after each call for the convenience of the
            person reading this test. Some programmers might consider this excessively verbose. */
         lld1.addLast(0);   // [0]
         lld1.addLast(1);   // [0, 1]
         lld1.addFirst(-1); // [-1, 0, 1]
         lld1.addLast(2);   // [-1, 0, 1, 2]
         lld1.addFirst(-2); // [-2, -1, 0, 1, 2]

         assertThat(lld1.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
     }

    // Below, you'll write your own tests for LinkedListDeque.
    @Test
    /* This test is used to determine whether the isEmpty() and size() methods are working correctly */
    public void isEmptyAndSizeTest() {
        Deque<Integer> lld1 = new LinkedListDeque<>();

        assertThat(lld1.isEmpty()).isEqualTo(true);

        lld1.addFirst(2);
        assertThat(lld1.size()).isEqualTo(1);

        lld1.addFirst(1);
        assertThat(lld1.size()).isEqualTo(2);

        lld1.addLast(3);
        assertThat(lld1.size()).isEqualTo(3);

        lld1.addLast(4);
        assertThat(lld1.size()).isEqualTo(4);

        assertThat(lld1.toList()).containsExactly(1, 2, 3, 4).inOrder();
        assertThat(lld1.isEmpty()).isEqualTo(false);
    }

    @Test
    /* This test is used to check whether the get() method is working correctly */
    public void getTest() {
        Deque<Integer> lld1 = new LinkedListDeque<>();
        Deque<String> lld2 = new LinkedListDeque<>();

        lld1.addFirst(1);

        assertThat(lld1.get(1000)).isEqualTo(null);

        lld1.addFirst(2);
        lld1.addLast(3);

        assertThat(lld1.get(1)).isEqualTo(1);

        lld2.addFirst("Last");
        lld2.addFirst("Middle");
        lld2.addFirst("First");

        assertThat(lld2.get(1000)).isEqualTo(null);
        assertThat(lld2.get(1)).isEqualTo("Middle");
    }

    @Test
    /* This test is used to check whether the getRecursive() method is working correctly */
    public void getRecursiveTest() {
        Deque<Integer> lld1 = new LinkedListDeque<>();
        Deque<String> lld2 = new LinkedListDeque<>();

        assertThat(lld1.getRecursive(0)).isEqualTo(null);

        lld1.addFirst(1);

        assertThat(lld1.getRecursive(1000)).isEqualTo(null);

        lld1.addFirst(2);
        lld1.addLast(3);

        assertThat(lld1.getRecursive(1)).isEqualTo(1);

        assertThat(lld2.getRecursive(0)).isEqualTo(null);

        lld2.addFirst("Last");
        lld2.addFirst("Middle");
        lld2.addFirst("First");

        assertThat(lld2.getRecursive(1000)).isEqualTo(null);
        assertThat(lld2.getRecursive(1)).isEqualTo("Middle");
    }

    @Test
    /* This test is used to check whether the removeFirst() and removeLast() method is working correctly */
    public void removeFirstAndRemoveLastTest() {
        Deque<Double> lld1 = new LinkedListDeque<>();

        lld1.addFirst(1.0);
        lld1.addFirst(2.0);
        lld1.addFirst(3.0);
        assertThat(lld1.removeFirst()).isEqualTo(3.0);
        assertThat(lld1.removeFirst()).isEqualTo(2.0);
        assertThat(lld1.removeFirst()).isEqualTo(1.0);
        assertThat(lld1.isEmpty()).isEqualTo(true);
        assertThat(lld1.removeFirst()).isEqualTo(null);

        lld1.addLast(4.0);
        lld1.addLast(5.0);
        lld1.addLast(6.0);
        assertThat(lld1.removeLast()).isEqualTo(6.0);
        assertThat(lld1.removeLast()).isEqualTo(5.0);
        assertThat(lld1.removeLast()).isEqualTo(4.0);
        assertThat(lld1.isEmpty()).isEqualTo(true);
        assertThat(lld1.removeLast()).isEqualTo(null);
    }
}