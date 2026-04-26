package models;

import java.time.LocalDate;

public class Author extends Person {
    private String nationality;
    private LocalDate birthDate;

    public Author(int id, String firstName, String lastName, String nationality, LocalDate birthDate) {
        super(id, firstName, lastName);
        this.nationality = nationality;
        this.birthDate = birthDate;
    }

    @Override
    public String getRole() { return "Author"; }

    public String getNationality() { return nationality; }
    public LocalDate getBirthDate() { return birthDate; }

    @Override
    public String toString() { return getFullName(); }
}