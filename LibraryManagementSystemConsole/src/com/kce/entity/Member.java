package com.kce.entity;

import java.util.ArrayList;
import java.util.List;

public class Member {

	private int memberId;
	private String name;
	private List<BorrowRecord> borrowedBooks = new ArrayList<>();
    private int totalBorrowCount = 0;
    
    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<BorrowRecord> getBorrowedBooks() {
		return borrowedBooks;
	}
	public void setBorrowedBooks(List<BorrowRecord> borrowedBooks) {
		this.borrowedBooks = borrowedBooks;
	}
	public int getTotalBorrowCount() {
		return totalBorrowCount;
	}
	public void setTotalBorrowCount(int totalBorrowCount) {
		this.totalBorrowCount = totalBorrowCount;
	}
	
	public void increaseBorrowCount() {
        totalBorrowCount++;
    }
}
