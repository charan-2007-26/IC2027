package Day_7.Library_Management_System;

public abstract class LibraryMember {
    private int memberId;
    private String memberName;
    private String memberType;

    public LibraryMember(int memberId, String memberName, String memberType) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.memberType = memberType;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getMemberType() {
        return memberType;
    }

    public abstract int calculateBorrowLimit();
}