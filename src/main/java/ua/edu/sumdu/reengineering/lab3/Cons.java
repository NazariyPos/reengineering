package ua.edu.sumdu.reengineering.lab3;

import java.util.Objects;

/**
 * Непорожній список, що складається з голови та хвоста.
 *
 * @author Пось Назарій
 * @since 2026
 */
public final class Cons extends FunList {

    private final int head;
    private final FunList tail;

    /**
     * Створює список із заданих голови та хвоста.
     *
     * @param head перший елемент
     * @param tail решта списку; не {@code null}, для списку з одного елемента –
     *             {@link Empty#instance()}
     * @throws NullPointerException якщо {@code tail == null}
     */
    public Cons(int head, FunList tail) {
        this.head = head;
        this.tail = Objects.requireNonNull(tail, "tail");
    }

    /**
     * Створює список з одного елемента. Його хвостом є {@link Empty#instance()}.
     *
     * @param head єдиний елемент списку
     */
    public Cons(int head) {
        this(head, Empty.instance());
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int head() {
        return head;
    }

    @Override
    public FunList tail() {
        return tail;
    }

    @Override
    public FunList append(FunList other) {
        Objects.requireNonNull(other, "other");
        if (other.isEmpty()) {
            return this;
        }
        return new Cons(head, tail.append(other));
    }

    @Override
    public FunList insertInOrder(int value) {
        if (value <= head) {
            return new Cons(value, this);
        }
        return new Cons(head, tail.insertInOrder(value));
    }

    @Override
    public FunList sort() {
        return tail.sort().insertInOrder(head);
    }

    @Override
    protected void appendTo(StringBuilder builder) {
        builder.append(head);
        if (!tail.isEmpty()) {
            builder.append(' ');
            tail.appendTo(builder);
        }
    }
}
