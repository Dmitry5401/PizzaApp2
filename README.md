<a id="readme-top"></a>
<h1>PizzaApp2</h1>

Приложение на Java: пользователь входит под логином из памяти процесса, набирает пиццы из фиксированного меню и видит сумму и сохранённый заказ. Заказы лежат в `HashMap` до конца процесса. Точка входа — `guru.qa.Main`. По умолчанию интерфейс — диалоги Swing (`PizzaSwingUi`). Консольный вариант `PizzaConsoleUi` в коде есть, в `Main` он закомментирован.

## ☑️ Содержание:

- [Технологии](#tools)
- [Сценарий](#scenario)
- [Структура проекта](#structure)
- [Сборка и запуск](#run)
- [Тесты](#tests)
- [Автор](#author)

<a id="tools"></a>
## :ballot_box_with_check: Технологии

| | |
| --- | --- |
| Java | уровень проекта — JDK 25 (`.idea/misc.xml`) |
| Gradle | 9.2.1, wrapper `gradlew` / `gradlew.bat` |
| Swing | `javax.swing.JOptionPane` в `PizzaSwingUi` |
| Консоль | `java.util.Scanner` в `PizzaConsoleUi` |
| JUnit 6 | Jupiter подключён в `build.gradle`, тестовых классов нет |

Код на Java, сборка — Gradle. В `settings.gradle` имя проекта — `PizszaApp2`, группа `guru.qa`, версия `1.0-SNAPSHOT`. `build.gradle` не задаёт toolchain и не подключает плагин `application`, поэтому задачи `./gradlew run` нет: класс запускается командой `java` или кнопкой Run в IDE.

`Main` объявлен как `static void main()` без `String[] args`. Такой метод запускает JDK 25. На JDK 21 исходники компилируются, но без флага `--enable-preview` лаунчер пишет `Main method not found in class guru.qa.Main`.

<p align="right"><a href="#readme-top">back to top</a></p>

<a id="scenario"></a>
## :ballot_box_with_check: Сценарий

`Main` создаёт три репозитория в памяти и три экрана, затем по очереди вызывает логин, заказ и итог.

### Вход

Диалоги `Username:` и `Password:`. Пароль вводится в обычное текстовое поле, символы не скрываются.

Пользователи заданы в `InMemoryUserRepository`:

| Логин | Пароль |
| --- | --- |
| `dima` | `123` |
| `elena` | `321` |

Сравнение логина и пароля точное, с учётом регистра. Если пользователя нет или пароль не совпал, Swing показывает окно `ERROR` с текстом `Bad credentials :`. После закрытия окна поток `main` бросает `IllegalStateException: Authentification failed` (строка в коде написана так).

### Меню и заказ

Меню задано в `InMemoryMenuRepository` и показывается как `toString` списка:

| Название | Цена |
| --- | --- |
| `peperoni` | 850 |
| `margarita` | 600 |

Дальше вопрос `Pick pizza from menu: `. В ответ нужно имя целиком, например `peperoni`. Другое имя даёт окно `ERROR` с текстом `Pizza with name: <имя> not found`, и вопрос задаётся снова.

После каждой найденной пиццы — окно `Continue?` с текстом `Would you like to continue: y/n` и кнопками Yes и No. Yes добавляет ещё одну пиццу в тот же заказ, No заканчивает набор. Сумма считается как сумма `price` выбранных пицц (`UserOrder.totalPrice`).

Заказ кладётся в `InMemoryOrderRepository` (карта по логину, только на время процесса). Затем два окна:

- `Order Price` — целое число, сумма текущего заказа;
- `Orders` — `toString` заказов этого пользователя. В строке есть и пиццы, и пароль: `User.toString()` печатает поле `password`.

В консольной реализации те же шаги идут через `System.in` / `System.out`. Остановка набора — строка ровно `n` (`"y"`, пустая строка и любой другой текст продолжают заказ). Сумма печатается так: `Please pay for delivery: <сумма>`. Любая ошибка (`showError`) печатает текст и вызывает `System.exit(0)`.

<p align="right"><a href="#readme-top">back to top</a></p>

<a id="structure"></a>
## :ballot_box_with_check: Структура проекта

Сценарий в `Main`. Модели, хранение и тексты экранов разложены по пакетам. Репозитории — интерфейс и одна реализация в памяти. `PizzaUi` прячет Swing и консоль от логина, меню и итога.

```text
src/main/java/guru/qa
├── Main.java                          # логин, заказ, итог; включён PizzaSwingUi
├── model
│   ├── Pizza.java                     # название и цена
│   ├── User.java                      # логин и пароль
│   └── UserOrder.java                 # пользователь, пиццы, totalPrice()
├── repository
│   ├── UserRepository.java
│   ├── MenuRepository.java
│   ├── OrderRepository.java
│   ├── InMemoryUserRepository.java    # dima/123 и elena/321
│   ├── InMemoryMenuRepository.java    # peperoni 850, margarita 600
│   └── InMemoryOrderRepository.java   # заказы в HashMap до конца процесса
└── view
    ├── PizzaUi.java                   # вопросы и сообщения
    ├── PizzaSwingUi.java              # JOptionPane, класс по умолчанию
    ├── PizzaConsoleUi.java            # Scanner, в Main закомментирован
    ├── LoginUI.java
    ├── LoginUiImpli.java              # проверка логина и пароля
    ├── MenuUi.java
    ├── MenuUiImpl.java                # цикл выбора пицц и saveOrder
    ├── CartUi.java
    └── CartUiImpl.java                # сумма и список заказов пользователя
```

Каталога `src/test` нет.

<p align="right"><a href="#readme-top">back to top</a></p>

<a id="run"></a>
## :ballot_box_with_check: Сборка и запуск

Нужен JDK 25 и для Swing — графический сеанс. Wrapper JDK не скачивает: `JAVA_HOME` (или `java` в `PATH`) должен быть тем JDK, которым и собираете, и запускаете. Байткод получится версии этого JDK.

```sh
./gradlew compileJava
java -cp build/classes/java/main guru.qa.Main
```

Windows:

```bat
gradlew.bat compileJava
java -cp build\classes\java\main guru.qa.Main
```

На JDK 21 та же команда `java` точку входа не принимает. Запуск собранных на JDK 21 классов:

```sh
java --enable-preview -cp build/classes/java/main guru.qa.Main
```

В IDE откройте проект и запустите `guru.qa.Main`. В `.idea` выбран JDK 25.

Консоль вместо Swing: в `Main` закомментируйте `new PizzaSwingUi()` и раскомментируйте `new PizzaConsoleUi()`, затем снова `./gradlew compileJava` и ту же команду `java`. Консоли графический сеанс не нужен.

После закрытия окна `Orders` метод `main` уже закончился, но процесс может не завершиться: окна `JOptionPane.showInternalMessageDialog` остаются у AWT. Остановите запуск из IDE или завершите процесс в терминале.

<p align="right"><a href="#readme-top">back to top</a></p>

<a id="tests"></a>
## :ballot_box_with_check: Тесты

В `build.gradle` подключены JUnit Jupiter `6.0.0` (BOM `org.junit:junit-bom:6.0.0`) и `useJUnitPlatform()`. Тестовых классов в репозитории нет, каталога `src/test` тоже нет.

```sh
./gradlew test
```

Сборка при этом успешна, задача `test` помечается как `NO-SOURCE`: проверок она не выполняет.

<p align="right"><a href="#readme-top">back to top</a></p>

<a id="author"></a>
## :ballot_box_with_check: Автор

Дмитрий Костюченко

<p align="right"><a href="#readme-top">back to top</a></p>
