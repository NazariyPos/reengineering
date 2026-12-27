package ua.edu.sumdu.reengineering.lab3;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Порожній список.
 *
 * <p>Реалізований як Singleton: єдиний екземпляр доступний через
 * {@link #instance()}.
 *
 * @author Пось Назарій
 * @since 2026
 */
public final class Empty extends FunList {

    private static final Empty INSTANCE = new Empty();

    private Empty() {
    }

    /**
     * Повертає єдиний екземпляр порожнього списку.
     *
     * @return той самий об'єкт під час кожного виклику
     */
    public static Empty instance() {
        return INSTANCE;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    /**
     * Завжди генерує виняток, оскільки порожній список не має голови.
     *
     * @return ніколи не повертає значення
     * @throws NoSuchElementException завжди
     */
    @Override
    public int head() {
        throw new NoSuchElementException("head() requires a non-empty list");
    }

    /**
     * Завжди генерує виняток, оскільки порожній список не має хвоста.
     *
     * @return ніколи не повертає значення
     * @throws NoSuchElementException завжди
     */
    @Override
    public FunList tail() {
        throw new NoSuchElementException("tail() requires a non-empty list");
    }

    /**
     * Повертає сам список {@code other}, оскільки додавати його нема до чого.
     *
     * @param other список, який потрібно додати; не {@code null}
     * @return список {@code other} без змін
     * @throws NullPointerException якщо {@code other == null}
     */
    @Override
    public FunList append(FunList other) {
        return Objects.requireNonNull(other, "other");
    }

    @Override
    public FunList insertInOrder(int value) {
        return new Cons(value);
    }

    @Override
    public FunList sort() {
        return this;
    }

    @Override
    protected void appendTo(StringBuilder builder) {
        // порожній список нічого не додає
    }
}
