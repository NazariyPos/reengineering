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
Prompt:
...
Files changed:
...
Test result:
...

## 3. Documentation Agent
Prompt:
...
What I changed after manual review:
...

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
