import java.time.LocalDate;
import java.util.Objects;

public class Book {

    private String title;
    private int numberOfPages;
    private LocalDate publishDate;

    public Book(String title, int numberOfPages, LocalDate publishDate) {
        this.title = title;
        this.numberOfPages = numberOfPages;
        this.publishDate = publishDate;
    }

    public Book() { }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Book book = (Book) obj;
        return numberOfPages == book.numberOfPages
                && Objects.equals(title, book.title)
                && Objects.equals(publishDate, book.publishDate);
    }

    @Override
    public int hashCode(){
        return Objects.hash(title, numberOfPages, publishDate);
    }

    @Override
    public String toString() {
        return "\nНазвание книги: " + this.title + ", количество страниц: "
                + this.numberOfPages + ", год публикации: " + this.publishDate;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }

}
