import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

public class ArrayDequeTest {

    @Test
    public void addFirstTestBasic() {
        Deque<Character> ad1 = new ArrayDeque<>();

        ad1.addFirst('a');
        ad1.addFirst('b');
        ad1.addFirst('c');
        ad1.addFirst('d');
        ad1.addFirst('e');
        ad1.addFirst('f');
        ad1.addFirst('g');
        ad1.addFirst('h');
        assertThat(ad1.toList()).containsExactly('h', 'g', 'f', 'e', 'd', 'c', 'b', 'a').inOrder();
    }

    @Test
    public void addLastTestBasic() {
        Deque<Character> ad1 = new ArrayDeque<>();

        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addLast('c');
        ad1.addLast('d');
        ad1.addLast('e');
        ad1.addLast('f');
        ad1.addLast('g');
        ad1.addLast('h');
        assertThat(ad1.toList()).containsExactly('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h').inOrder();
    }

    @Test
    public void addFirstLastTest() {
        Deque<Character> ad1 = new ArrayDeque<>();

        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addFirst('c');
        ad1.addLast('d');
        ad1.addLast('e');
        ad1.addFirst('f');
        ad1.addLast('g');
        ad1.addLast('h');
        assertThat(ad1.toList()).containsExactly('f', 'c', 'a', 'b', 'd', 'e', 'g', 'h').inOrder();
    }

    @Test
    public void isEmptyTest() {
        Deque<Character> ad1 = new ArrayDeque<>();

        assertThat(ad1.isEmpty()).isTrue();
        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addFirst('c');
        ad1.addLast('d');
        ad1.addLast('e');
        ad1.addFirst('f');
        ad1.addLast('g');
        ad1.addLast('h');
        assertThat(ad1.isEmpty()).isFalse();
    }

    @Test
    public void sizeTest() {
        Deque<Character> ad1 = new ArrayDeque<>();

        assertThat(ad1.size()).isEqualTo(0);
        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addFirst('c');
        ad1.addLast('d');
        assertThat(ad1.size()).isEqualTo(4);
        ad1.addLast('e');
        ad1.addFirst('f');
        ad1.addLast('g');
        ad1.addLast('h');
        assertThat(ad1.size()).isEqualTo(8);
    }

    @Test
    public void getTest() {
        Deque<Character> ad1 = new ArrayDeque<>();

        assertThat(ad1.get(-1)).isNull();
        assertThat(ad1.get(0)).isNull();
        assertThat(ad1.get(100)).isNull();
        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addFirst('c');
        ad1.addLast('d');
        ad1.addLast('e');
        ad1.addFirst('f');
        ad1.addLast('g');
        ad1.addLast('h');
        assertThat(ad1.get(2)).isEqualTo('a');
        assertThat(ad1.get(5)).isEqualTo('e');
        assertThat(ad1.get(6)).isEqualTo('g');
    }

    @Test
    public void removeFirstLastTest() {
        Deque<Character> ad1 = new ArrayDeque<>();

        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addFirst('c');
        ad1.addLast('d');
        ad1.addLast('e');
        ad1.addFirst('f');
        ad1.addLast('g');
        ad1.addLast('h');
        assertThat(ad1.removeFirst()).isEqualTo('f');
        assertThat(ad1.removeFirst()).isEqualTo('c');
        assertThat(ad1.removeLast()).isEqualTo('h');
        assertThat(ad1.removeFirst()).isEqualTo('a');
        assertThat(ad1.removeLast()).isEqualTo('g');
        assertThat(ad1.size()).isEqualTo(3);
        assertThat(ad1.toList()).containsExactly('b', 'd', 'e').inOrder();
    }

    @Test
    public void resizeUpTest() {
        Deque<Character> ad1 = new ArrayDeque<>();

        ad1.addLast('a');
        ad1.addLast('b');
        ad1.addFirst('c');
        ad1.addLast('d');
        ad1.addLast('e');
        ad1.addFirst('f');
        ad1.addLast('g');
        ad1.addLast('h');
        ad1.addFirst('i');
        ad1.addLast('j');
        ad1.addLast('k');
        ad1.addFirst('l');
        ad1.addLast('m');
        ad1.addLast('n');
        ad1.addFirst('o');
        ad1.addLast('p');
        ad1.addLast('q');
        ad1.addFirst('r');
        assertThat(ad1.size()).isEqualTo(18);
        assertThat(ad1.toList()).containsExactly('r', 'o', 'l', 'i', 'f', 'c', 'a', 'b', 'd', 'e', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q').inOrder();
    }
}