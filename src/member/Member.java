package models;

import java.time.LocalDate;

public class Member extends Person {
    private String email;
    private String phone;
    private LocalDate membershipDate;
    private String membershipType;
    private String status;

    public Member(int id, String firstName, String lastName, String email, String phone,
                  LocalDate membershipDate, String membershipType, String status) {
        super(id, firstName, lastName);
        this.email = email;
        this.phone = phone;
        this.membershipDate = membershipDate;
        this.membershipType = membershipType;
        this.status = status;
    }

    @Override
    public String getRole() { return "Member"; }

    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LocalDate getMembershipDate() { return membershipDate; }
    public String getMembershipType() { return membershipType; }
    public String getStatus() { return status; }
}