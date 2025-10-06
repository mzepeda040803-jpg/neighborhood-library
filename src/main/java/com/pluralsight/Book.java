package com.pluralsight;


public class Book {
    private int bookId;
    private String isBn;
    private String title;
    private boolean isCheckedOut;
    private String checkedOutTo;

    public Book(int bookId, String isBn, String title) {
        this.bookId = bookId;
        this.isBn = isBn;
        this.title = title;
    }

    public int getBookId() {
        return bookId;
    }

    public String getIsBn() {
        return isBn;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void checkOut(String name) {

    }

    public void checkIn(String name) {

    }


}

