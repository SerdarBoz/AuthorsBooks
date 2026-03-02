package be.ucll.HerhalingLes1.dto;

import java.time.LocalDate;
import java.util.Set;

public class BookDTO {
    private String title;
    private LocalDate publicationDate;
    private Set<Long> authorIds;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getPublicationDate() { return publicationDate; }
    public void setPublicationDate(LocalDate publicationDate) { this.publicationDate = publicationDate; }

    public Set<Long> getAuthorIds() { return authorIds; }
    public void setAuthorIds(Set<Long> authorIds) { this.authorIds = authorIds; }
}
