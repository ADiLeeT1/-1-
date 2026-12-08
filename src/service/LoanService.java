package service;

import exception.LibraryException;
import model.Book;
import model.Librarian;
import model.Loan;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class LoanService {
    private List<Loan> loans = new ArrayList<>();

    public Loan borrowBook(User user, Book book, Librarian librarian) throws LibraryException {
        if (!book.isAvailable()) {
            throw new LibraryException("Книга «" + book.getTitle() + "» уже выдана");
        }
        if (countActiveLoans(user) >= user.getMaxLoanLimit()) {
            throw new LibraryException("Превышен лимит: не больше " + user.getMaxLoanLimit() + " книг одновременно");
        }
        Loan loan = new Loan(loans.size() + 1, user, book);
        librarian.confirmLoan(loan);
        book.setAvailable(false);
        loans.add(loan);
        return loan;
    }

    public void returnBook(User user, int loanId) throws LibraryException {
        for (Loan loan : loans) {
            boolean sameId = loan.getId() == loanId;
            boolean sameUser = loan.getUser().getId() == user.getId();
            boolean active = loan.getDetails().getStatus().equals("ACTIVE");
            if (sameId && sameUser && active) {
                loan.getDetails().setStatus("RETURNED");
                loan.getBook().setAvailable(true);
                return;
            }
        }
        throw new LibraryException("Активная выдача с ID " + loanId + " не найдена");
    }

    public List<Loan> getUserLoans(User user) {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getUser().getId() == user.getId()) {
                result.add(loan);
            }
        }
        return result;
    }

    private int countActiveLoans(User user) {
        int count = 0;
        for (Loan loan : getUserLoans(user)) {
            if (loan.getDetails().getStatus().equals("ACTIVE")) {
                count++;
            }
        }
        return count;
    }
}
