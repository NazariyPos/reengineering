package ua.edu.sumdu.reengineering.lab3;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FunListTest {

    @Test
    void emptyShouldBeSingleton() {
        assertSame(Empty.instance(), Empty.instance());
    }

    @Test
    void emptyHeadAndTailShouldThrow() {
        FunList empty = Empty.instance();

        assertThrows(NoSuchElementException.class, empty::head);
        assertThrows(NoSuchElementException.class, empty::tail);
    }

    @Test
    void oneArgumentConstructorShouldUseEmptyTail() {
        FunList list = new Cons(5);

        assertEquals(5, list.head());
        assertSame(Empty.instance(), list.tail());
    }

    @Test
    void constructorShouldRejectNullTail() {
        assertThrows(NullPointerException.class, () -> new Cons(1, null));
    }

    @Test
    void toStringShouldSeparateElementsWithSingleSpace() {
        assertEquals("()", Empty.instance().toString());
        assertEquals("(5)", new Cons(5).toString());
        assertEquals("(-2 0 7 7)",
                new Cons(-2, new Cons(0, new Cons(7, new Cons(7)))).toString());
    }

    @Test
    void appendShouldPreserveSources() {
        FunList left = new Cons(1, new Cons(2));
        FunList right = new Cons(3);

        FunList result = left.append(right);

        assertEquals("(1 2 3)", result.toString());
        assertEquals("(1 2)", left.toString());
        assertEquals("(3)", right.toString());
    }

    @Test
    void appendShouldRejectNull() {
        FunList list = new Cons(1);
        FunList empty = Empty.instance();

        assertThrows(NullPointerException.class, () -> list.append(null));
        assertThrows(NullPointerException.class, () -> empty.append(null));
    }

    @Test
    void sortShouldOrderElementsAndPreserveSource() {
        FunList source = new Cons(3, new Cons(1, new Cons(2)));

        assertEquals("(1 2 3)", source.sort().toString());
        assertEquals("(3 1 2)", source.toString());
    }

    @Test
    void appendWithEmptyShouldReturnOriginal() {
        FunList list = new Cons(1, new Cons(2));
        FunList empty = Empty.instance();

        assertSame(list, list.append(empty));
        assertSame(list, empty.append(list));
    }

    @Test
    void insertInOrderAtBeginning() {
        FunList list = new Cons(2, new Cons(4));
        FunList result = list.insertInOrder(1);

        assertEquals("(1 2 4)", result.toString());
    }

    @Test
    void insertInOrderAtMiddleOrEnd() {
        FunList list = new Cons(2, new Cons(4));

        assertEquals("(2 3 4)", list.insertInOrder(3).toString());
        assertEquals("(2 4 5)", list.insertInOrder(5).toString());
    }

    @Test
    void sortWithDuplicateValues() {
        FunList list = new Cons(3, new Cons(1, new Cons(3, new Cons(2))));
        assertEquals("(1 2 3 3)", list.sort().toString());
    }
}
