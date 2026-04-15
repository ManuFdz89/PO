package model;

import java.io.Serializable;

public class Libro implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String Title;
    private int Year;
    private String Publisher;
    private int Pages;

    public Libro() {
    }

    public Libro(int id, String Title, int Year, String Publisher, int Pages) {
        this.id = id;
        this.Title = Title;
        this.Year = Year;
        this.Publisher = Publisher;
        this.Pages = Pages;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return Title; }
    public void setTitle(String Title) { this.Title = Title; }

    public int getYear() { return Year; }
    public void setYear(int Year) { this.Year = Year; }

    public String getPublisher() { return Publisher; }
    public void setPublisher(String Publisher) { this.Publisher = Publisher; }

    public int getPages() { return Pages; }
    public void setPages(int Pages) { this.Pages = Pages; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%d) - Editorial: %s - Páginas: %d",
                id, Title, Year, Publisher, Pages);
    }
}