package Day_7.Library_Management_System;

public class StudentMember extends LibraryMember {
    public StudentMember(int memberId, String memberName) {
        super(memberId, memberName, "STUDENT");
    }

    @Override
    public int calculateBorrowLimit() {
        return 3;
    }
}