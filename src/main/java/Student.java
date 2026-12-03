import java.util.List;

public class Student {

    private String fullName;
    private List<Book> listOfBook;

    public Student(String fullName, List<Book> listOfBook) {
        this.fullName = fullName;
        validateBookList(listOfBook);
        this.listOfBook = listOfBook;
    }

    public Student() { }

    public String toString() {
        return "ФИО: " + fullName + "\nСписок книг:\n" + listOfBook + "\n----\n";
    }


    private void validateBookList(List<Book> books) {
        if (books == null || books.size() < 5) {
            throw new IllegalArgumentException("Должно быть минимум 5 книг");
        }
    }


    public String getFullName() {
        return this.fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<Book> getListOfBook() {
        return listOfBook;
    }

    public void setListOfBook(List<Book> listOfBook) {
        validateBookList(listOfBook);
        this.listOfBook = listOfBook;
    }

    public void updateBookList(Book b) {
        this.listOfBook.add(b);
    }
}
