package ua.edu.sumdu.reengineering.lab3;

/**
 * Незмінюваний навчальний список цілих чисел.
 *
 * <p>Список або порожній ({@link Empty}), або складається з голови та хвоста,
 * який також є списком ({@link Cons}). Жодна операція не змінює наявні списки,
 * тому результат може спільно використовувати їхні вузли.
 *
 * <p>Операції реалізовано рекурсивно, тому глибина викликів залежить від
 * довжини списку. Для списків із тисячами елементів можливий
 * {@link StackOverflowError}.
 *
 * @author Пось Назарій
 * @since 2026
 */
public abstract sealed class FunList permits Empty, Cons {

    /** Доступний лише для {@link Empty} та {@link Cons}. */
    FunList() {
    }

    /**
     * Перевіряє, чи список порожній.
     *
     * @return {@code true}, якщо список не містить елементів
     */
    public abstract boolean isEmpty();

    /**
     * Повертає перший елемент списку.
     *
     * @return перший елемент
     * @throws java.util.NoSuchElementException якщо список порожній
     */
    public abstract int head();

    /**
     * Повертає список без першого елемента.
     *
     * @return хвіст списку; для списку з одного елемента – порожній список
     * @throws java.util.NoSuchElementException якщо список порожній
     */
    public abstract FunList tail();

    /**
     * Повертає список, що містить елементи поточного списку,
     * після яких розташовані елементи {@code other}.
     * Якщо один зі списків порожній, повертає інший без копіювання.
     *
     * @param other список, який потрібно додати; не {@code null}
     * @return об'єднаний список; поточний список і {@code other} не змінюються
     * @throws NullPointerException якщо {@code other == null}
     */
    public abstract FunList append(FunList other);

    /**
     * Повертає список із вставленим значенням, зберігаючи неспадаючий порядок.
     *
     * <p>Поточний список уже має бути відсортований у неспадаючому порядку.
     * Ця умова не перевіряється: для невідсортованого списку порядок елементів
     * результату не гарантується.
     *
     * @param value значення, яке потрібно вставити
     * @return новий відсортований список; поточний список не змінюється
     */
    public abstract FunList insertInOrder(int value);

    /**
     * Повертає список із тими самими елементами в неспадаючому порядку.
     * Повторювані значення зберігаються.
     *
     * @return відсортований список; поточний список не змінюється
     */
    public abstract FunList sort();

    /**
     * Дописує елементи списку до {@code builder}, розділяючи їх одним пробілом,
     * без дужок і без пробілів на початку та в кінці.
     *
     * @param builder буфер, до якого дописується текст; не {@code null}
     */
    protected abstract void appendTo(StringBuilder builder);

    /**
     * Повертає текстове подання списку: елементи в круглих дужках, розділені
     * одним пробілом, наприклад {@code ()}, {@code (5)} або {@code (1 2 3)}.
     *
     * @return текстове подання списку
     */
    @Override
    public final String toString() {
        StringBuilder builder = new StringBuilder("(");
        appendTo(builder);
        return builder.append(")").toString();
    }
}
