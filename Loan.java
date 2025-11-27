package lab12;

import java.io.Serializable;
import java.time.LocalDate;

public class Loan implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int counter = 1;
    private int id;
    private Book book;
    private Member member;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private boolean returned;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        this.id = counter++;
        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public int getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned() {
        this.returned = true;
        this.book.setAvailable(true);
        this.member.removeLoan(this);
    }

    @Override
    public String toString() {
        return String.format("Loan{id=%d, book=%s, member=%s, loanDate=%s, dueDate=%s, returned=%b}",
                id, book.getTitle(), member.getName(), loanDate, dueDate, returned);
    }
}
