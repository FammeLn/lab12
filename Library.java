package lab12;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Library implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean removeBook(int bookId) {
        Optional<Book> b = books.stream().filter(x -> x.getId() == bookId).findFirst();
        if (b.isPresent()) {
            books.remove(b.get());
            return true;
        }
        return false;
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public Optional<Loan> loanBook(int bookId, int memberId, LocalDate loanDate, LocalDate dueDate) {
        Optional<Book> bookOpt = books.stream().filter(b -> b.getId() == bookId && b.isAvailable()).findFirst();
        Optional<Member> memberOpt = members.stream().filter(m -> m.getId() == memberId).findFirst();
        if (bookOpt.isPresent() && memberOpt.isPresent()) {
            Book book = bookOpt.get();
            Member member = memberOpt.get();
            Loan loan = new Loan(book, member, loanDate, dueDate);
            book.setAvailable(false);
            loans.add(loan);
            member.addLoan(loan);
            return Optional.of(loan);
        }
        return Optional.empty();
    }

    public boolean returnLoan(int loanId) {
        Optional<Loan> loanOpt = loans.stream().filter(l -> l.getId() == loanId && !l.isReturned()).findFirst();
        if (loanOpt.isPresent()) {
            Loan loan = loanOpt.get();
            loan.markReturned();
            return true;
        }
        return false;
    }

    public List<Book> searchByTitle(String query) {
        String q = query.toLowerCase();
        List<Book> res = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(q)) res.add(b);
        }
        return res;
    }

    public List<Book> searchByAuthor(String authorName) {
        String q = authorName.toLowerCase();
        List<Book> res = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().getName().toLowerCase().contains(q)) res.add(b);
        }
        return res;
    }

    public List<Book> getBooks() { return books; }
    public List<Member> getMembers() { return members; }
    public List<Loan> getLoans() { return loans; }

    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        }
    }

    public static Library loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Library) ois.readObject();
        }
    }
}
