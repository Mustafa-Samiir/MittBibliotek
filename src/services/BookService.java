package services;

import dto.BookDTO;
import repository.BookRepository;
import repository.MemberRepository;
import java.util.List;
import java.util.stream.Collectors;

public class BookService {
    private BookRepository bookRepo = new BookRepository();
    private MemberRepository memberRepo = new MemberRepository();

    public List<BookDTO> getAllBooks() {
        return bookRepo.findAll().stream()
                .map(b -> new BookDTO(b.getId(), b.getTitle(), b.getIsbn(), b.getAvailableCopies()))
                .collect(Collectors.toList());
    }

    public List<BookDTO> search(String kw) {
        return bookRepo.searchBooks(kw).stream()
                .map(b -> new BookDTO(b.getId(), b.getTitle(), b.getIsbn(), b.getAvailableCopies()))
                .collect(Collectors.toList());
    }

    public List<BookDTO> getByCat(String cat) {
        return bookRepo.findByCategory(cat).stream()
                .map(b -> new BookDTO(b.getId(), b.getTitle(), b.getIsbn(), b.getAvailableCopies()))
                .collect(Collectors.toList());
    }

    public String borrow(int b, int m) { return bookRepo.borrowBook(b, m); }
    public String returnB(int b, int m) { return bookRepo.returnBook(b, m); }
    public String extend(int b, int m) { return bookRepo.extendLoan(b, m); }
    public void showProfile(int id) { memberRepo.printProfile(id); }
    public void showAllMembers() { memberRepo.findAllMembers(); }
    public void showAllLoans() { bookRepo.findAllActiveLoans(); }
    public String updateMail(int id, String mail) { return memberRepo.updateEmail(id, mail) ? "Mail uppdaterad!" : "Fel"; }
    public String addMember(String f, String l, String e) { return memberRepo.createMember(f, l, e) ? "Medlem skapad!" : "Fel"; }
    public String addBook(String t, String i, int y, int c) { return bookRepo.addBook(t, i, y, c) ? "Bok tillagd!" : "Fel"; }
    public String editBook(int id, String t, String i) { return bookRepo.updateBook(id, t, i) ? "Bok redigerad!" : "Fel"; }
    public String removeBook(int id) { return bookRepo.deleteBook(id) ? "Bok raderad!" : "Fel"; }
    public String addAuth(String f, String l) { return bookRepo.addAuthor(f, l) ? "Författare tillagd!" : "Fel"; }
    public String editAuth(int id, String f, String l) { return bookRepo.updateAuthor(id, f, l) ? "Författare uppdaterad!" : "Fel"; }
    public String linkCat(int bId, int cId) { return bookRepo.linkBookToCategory(bId, cId) ? "Kategoriserad!" : "Fel"; }
}