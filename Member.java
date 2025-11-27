package lab12;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Member extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private int memberNumber;
    private List<Loan> loans = new ArrayList<>();

    public Member(int id, String name, int memberNumber) {
        super(id, name);
        this.memberNumber = memberNumber;
    }

    public int getMemberNumber() {
        return memberNumber;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    void addLoan(Loan loan) {
        loans.add(loan);
    }

    void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    @Override
    public String toString() {
        return String.format("Member{id=%d, name='%s', memberNumber=%d}", id, name, memberNumber);
    }
}
