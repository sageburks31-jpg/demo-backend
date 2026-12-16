package com.pluralsight.demo.internship.exception;

public class DuplicateEmailException extends RuntimeException{
    public DuplicateEmailException(String title, String company) {
        super(company + " already has an internship called " + title);
    }
}
