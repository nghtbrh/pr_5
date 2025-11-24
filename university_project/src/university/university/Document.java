package university.university;

import java.time.LocalDate;

public class Document {
    protected String title;
    protected LocalDate date;

    public Document(String title) {
        this.title = title;
        this.date = LocalDate.now();
    }

    public String getTitle() {
        return title;
    }

    public void process() {
        System.out.println("Document.process() called for: " + title);
    }

    @Override
    public String toString() {
        return "Document{" + title + ", дата: " + date + "}";
    }
}


