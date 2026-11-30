package Day_7.Library_Management_System;

public class FacultyMember extends LibraryMember {
    public FacultyMember(int memberId, String memberName) {
        super(memberId, memberName, "FACULTY");
    }

    @Override
    public int calculateBorrowLimit() {
        return 10;
    }
}