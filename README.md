# Лабораторна робота № 3

Навчальний Java-компонент: незмінюваний функціональний список цілих чисел `FunList`
з Javadoc-документацією та JUnit-тестами.

## Вимоги

- JDK 21 або новіша
- Maven 3.9+

## Збірка та тестування

```
mvn clean test
```

## Структура

- `FunList` — абстрактний незмінюваний список, спільний контракт;
- `Cons` — непорожній список: голова і хвіст, який також є `FunList`;
- `Empty` — порожній список, єдиний екземпляр (Singleton).

## Приклад

```java
FunList list = new Cons(1, new Cons(2, new Cons(3)));
System.out.println(list); // (1 2 3)
```

## Javadoc

```
mvn javadoc:javadoc
```

Згенеровані сторінки: `target/reports/apidocs/index.html`.

## AI-assisted workflow

Під час розробки використовувалися такі ролі Gemini CLI:
- **Code Review Agent**: аналіз коду без внесення змін;
- **Test Agent**: створення 4 додаткових тестів;
- **Documentation Agent**: перевірка та вдосконалення Javadoc і README.md;
- **Verification Agent**: перевірка збірки, тестів, Javadoc і вмісту репозиторію.

Код і тести, згенеровані AI, перевіряються автоматичними тестами та студентом.
