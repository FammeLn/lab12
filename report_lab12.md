# Отчёт по лабораторной работе №12

**Студент:** Нурсултан Оспанов
**Преподаватель:** Гулбану Абсаматовна
**Группа:** ВИСсИИ
**Дата:** 20.11.2025

---

**Цель работы:**
- Разработать на Java объектно-ориентированную модель согласно UML-диаграмме; реализовать основные операции системы (добавление/поиск книг, регистрация читателей, выдача и возврат книг), подготовить демонстрацию работы и диаграмму классов в формате Mermaid.

**Краткое задание:**
- Построить систему управления библиотекой с классами `Book`, `Author`, `Member`, `Loan`, `Library` и базовым классом `Person`. Сделать CLI-демонстрацию в `MainLab12`.

---

**Реализованные компоненты**ё
- Пакет: `lab12`
- Классы:
  - `Person` — абстрактный базовый класс для людей (id, name).
  - `Author` — автор книги (наследник `Person`).
  - `Member` — читатель, содержит список текущих займов.
  - `Book` — описание книги (id, title, author, available).
  - `Loan` — запись заемa (книга, читатель, дата выдачи, дата возврата, состояние).
  - `Library` — менеджер коллекций: добавление/удаление книг, регистрация читателей, выдача/возврат, поиск.
  - `MainLab12` — демонстрация сценариев использования.

Все исходники находятся в `lab12/`.

---

**Дизайн и заметки по реализации**
- Для сериализации состояния библиотеки использована стандартная Java-сериализация (`saveToFile` / `loadFromFile`). Это упрощённый подход, приемлемый для учебной работы. При необходимости можно заменить на JSON (Jackson) для переносимости.
- Выдача книги помечает книгу как `available = false` и создаёт объект `Loan`, добавляемый в список займов и в список займов `Member`.
- Возврат вызывает `markReturned()` у `Loan`, который устанавливает книгу как доступную и удаляет займ из списка читателя.

---

**Код диаграммы (Mermaid)**
(тот же код сохранён в `lab12/mermaid.md`)

```mermaid
classDiagram
    Person <|-- Author
    Person <|-- Member
    Member "1" o-- "*" Loan : has
    Book "1" <-- "*" Loan : loanedIn
    Library o-- "*" Book
    Library o-- "*" Member
    Library o-- "*" Loan

    class Person {
      int id
      String name
    }
    class Author {
    }
    class Member {
      int memberNumber
      List~Loan~ loans
    }
    class Book {
      int id
      String title
      Author author
      boolean available
    }
    class Loan {
      int id
      Book book
      Member member
      LocalDate loanDate
      LocalDate dueDate
      boolean returned
    }
    class Library {
      List~Book~ books
      List~Member~ members
      List~Loan~ loans
      +addBook(Book)
      +registerMember(Member)
      +loanBook(bookId, memberId)
      +returnLoan(loanId)
    }
```

---

**Инструкция по сборке и запуску (Windows PowerShell)**

Перейдите в каталог проекта и скомпилируйте файлы:

```powershell
cd 'D:\VUZ-files\5_semester\UML'
javac .\lab12\*.java
java -cp . lab12.MainLab12
```

**Пример вывода (фрагмент):**

```
Loan created: Loan{id=1, book=Введение в UML, member=Студент А, loanDate=2025-11-20, dueDate=2025-12-04, returned=false}
Книга 1 уже выдана, выдача отказана для member 2
Книги автора 'Иван': [Book{id=1, title='Введение в UML', author='Иван Иванов', available=false}, Book{id=3, title='UML на практике', author='Иван Иванов', available=true}]
Returned loan 1: true
Library saved to library.dat
Loaded library books: [Book{id=1, title='Введение в UML', author='Иван Иванов', available=true}, Book{id=2, title='Продвинутое проектирование', author='Пётр Петров', available=true}, Book{id=3, title='UML на практике', author='Иван Иванов', available=true}]
--- Demo finished ---
```

---

**Список файлов (в `lab12/`)**
- `Person.java`, `Author.java`, `Book.java`, `Member.java`, `Loan.java`, `Library.java`, `MainLab12.java`
- `README.md` — инструкции по сборке (копия)
- `mermaid.md` — код диаграммы
- `archive/` — содержит исходники `ArticleConverter.java` и `Main.java` (архивные/ненужные файлы проекта)

---

**Возможные улучшения**
- Заменить Java-сериализацию на JSON через Jackson для удобного обмена данными.
- Добавить JUnit‑тесты для методов `loanBook`, `returnLoan`, `searchByTitle`.
- Добавить CLI-меню для интерактивного управления библиотекой или минимальный GUI.

---

Если нужно, могу подготовить готовый `pom.xml` (Maven) с зависимостью на Jackson и тестами JUnit, а также добавить более подробный отчёт в формате Word/PDF.

