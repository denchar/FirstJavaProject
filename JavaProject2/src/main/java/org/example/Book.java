package org.example;

import java.util.Objects;
import java.util.Optional;

public class Book {

    private final String title;
    private final String authorName;
    private final Integer pages;
    private final Integer year;

    public Book(String title, String authorName, Integer pages, Integer year) {
        this.title = title;
        this.authorName = authorName;
        this.pages = pages;
        this.year = year;
    }

    public Book(String title, String authorName, Integer pages) {
        this.title = title;
        this.authorName = authorName;
        this.pages = pages;
        this.year = null;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthorName() {
        return authorName;
    }

    public Integer getPages() {
        return pages;
    }

    public Optional<Integer> getYear() {
       return Optional.ofNullable(this.year);
    }

    @Override
    public String toString() {
        return title + ", " + authorName + ", " + pages + ", " + year;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Book other = (Book) obj;

        return Objects.equals(this.title, other.title) &&
                Objects.equals(this.authorName, other.authorName) &&
                Objects.equals(this.pages, other.pages) &&
                Objects.equals(this.year, other.year);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, authorName, pages, year);
    }
}

