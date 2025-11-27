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
