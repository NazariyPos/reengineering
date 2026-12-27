# AI LOG

## 1. Code Review Agent
Tool: Gemini CLI 0.74.1, модель `gemini-3-flash-preview`, вхід через Gemini API Key.

Prompt:

```text
Проаналізуй @src/main/java як code reviewer.

Не змінюй жодних файлів.

Перевір:
1. чи справді FunList immutable;
2. чи Empty реалізований як один Singleton;
3. чи append не модифікує вхідні списки;
4. чи insertInOrder коректний для початку, середини і кінця;
5. чи sort зберігає всі елементи;
6. чи є ризики NullPointerException;
7. чи public API імена та відповідальності зрозумілі.

Поверни таблицю:
- проблема;
- файл/метод;
- чому це проблема;
- мінімальне виправлення;
- критичність: high/medium/low.

Не пропонуй косметичні зміни, якщо вони не впливають на читабельність або коректність.
```

Key findings:

| № | Зауваження | Файл/метод | Критичність |
|---|---|---|---|
| 1 | Немає `equals` та `hashCode` | `FunList` | High |
| 2 | Ризик `StackOverflowError` на довгих списках | `Cons`: `append`, `insertInOrder`, `sort`, `appendTo` | Medium |
| 3 | `appendTo` не перевіряє `builder` на `null` | `Cons.appendTo` | Low |
| 4 | `append(Empty.instance())` створює зайву копію списку | `Cons.append` | Low |

Незмінюваність, Singleton, `insertInOrder` і `sort` агент визнав коректними. Файли він не змінював.

My decision:
- Accepted: № 2 (частково) та № 4.
- Rejected: № 1 та № 3.

Reason:
- № 2 – погоджуюсь. Перевірка показала, що `append` та `insertInOrder` працюють для 5 000 елементів, але переповнюють стек для 10 000. Рекурсивну реалізацію залишено, оскільки вона відповідає навчальній структурі, а обмеження описано в Javadoc класу `FunList`.
- № 4 – погоджуюсь. Списки незмінювані, тому замість копії можна безпечно повернути `this`. Зміну внесено після перегляду зауважень.
- № 1 – не погоджуюсь. Завдання не вимагає порівняння списків за значенням, а така зміна розширила б контракт класу. Критичність High завищена, бо жодна наявна операція не працює неправильно.
- № 3 – не погоджуюсь. Метод викликається лише з `toString()` та рекурсивно, тому `null` туди не потрапляє.

## 2. Test Agent
Tool: Gemini CLI 0.74.1, окрема сесія після `/clear`.

Prompt:

```text
Працюй як Test Agent.

Проаналізуй @src/main/java та наявні тести в @src/test/java.

Заборонено змінювати production code.
Не видаляй і не послаблюй наявні тести.

Додай 4 нові JUnit-тести, які перевіряють випадки, що ще не покриті.
Обов'язково включи:
- append з Empty;
- insertInOrder на початок;
- insertInOrder у середину або кінець;
- sort для списку з повторюваними значеннями.

Після змін запусти `mvn test`.
Якщо тест падає, не підганяй тест під код. Спочатку поясни, чи це дефект реалізації або дефект тесту.
```

Files changed:
- `src/test/java/ua/edu/sumdu/reengineering/lab3/FunListTest.java` – додано 4 тести:
  - `appendWithEmptyShouldReturnOriginal`;
  - `insertInOrderAtBeginning`;
  - `insertInOrderAtMiddleOrEnd`;
  - `sortWithDuplicateValues`.

Наявні тести та production code не змінено, що підтверджує `git diff`.

Test result:

```text
Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Перевірка корисності тестів: у копію коду навмисно внесено помилки. Втрату повторюваних значень під час вставки попередні 8 тестів не виявляли, а новий `sortWithDuplicateValues` виявляє.

## 3. Documentation Agent
Tool: Gemini CLI 0.74.1, модель `gemini-3-flash-preview`.

Prompt:

```text
Працюй як Documentation Agent.

Перевір Javadoc у @src/main/java та @README.md.

Можна змінювати лише:
- Javadoc-коментарі;
- README.md.

Не змінюй логіку Java-коду і сигнатури методів.

Для кожного public API перевір:
- призначення;
- параметри;
- return;
- винятки;
- immutability / side effects, якщо це важливо.

Не документуй очевидне на кшталт "getter returns value".

Додаткові правила:
- Змінюй Javadoc лише там, де він неточний або неповний. Не перефразовуй правильні описи.
- Кожне твердження має відповідати коду. Не називай результат "новим" списком, якщо метод може повернути наявний об'єкт.
- У README.md заміни TODO коротким описом ролей Gemini CLI. Використані ролі: Code Review Agent (аналіз коду без змін), Test Agent (4 додаткові тести), Documentation Agent (перевірка Javadoc і README). Інших ролей не вигадуй.

Після змін один раз запусти `mvn javadoc:javadoc`.
Якщо генерація має warnings або errors — виправ документацію.
Наприкінці коротко підсумуй, що змінено і чому.
```

Files changed:
- `README.md` – замість TODO додано опис використаних ролей Gemini CLI;
- `FunList.java` – в описі результату `insertInOrder` прибрано слово «новий».

Логіку коду та сигнатури методів не змінено. `mvn javadoc:javadoc` завершується успішно, без попереджень.

What I changed after manual review:
- Додаткових правок не внесено, обидві зміни прийнято. Опис ролей відповідає виконаній роботі. Формулювання для `insertInOrder` стало менш детальним, але залишилося правильним.

## 4. Verification Agent
Build:
Tests:
Javadoc:
Open issues:

## Final reflection
1. Яку корисну помилку або edge case знайшов AI?
2. Де AI запропонував сумнівну або зайву зміну?
3. Яку зміну я відхилив і чому?
4. Чому зелені тести не є абсолютним доказом коректності?
