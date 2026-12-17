package sia.book_tracker;

import jakarta.persistence.*; 
import java.time.LocalDate;
// import sia.book_tracker.BookFormat;
// import sia.book_tracker.BookLanguage;

import org.springframework.format.annotation.DateTimeFormat;

@Entity  
public class Book {

    @Id                                                   // this is the unique ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // the database picks the number
    private Long id;

    private String title, author;

    @Enumerated(EnumType.STRING)   // store the name (e.g. "ENGLISH"), not a number
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private BookLanguage language;

    @Enumerated(EnumType.STRING)  
    private BookFormat format;

    private String seriesName; // Optional
    private Integer volumeNumber; // Optional
    private boolean isRead, isSoiled;

    private LocalDate date; // Optional
    private String coverUrl; // Optional

    @Column(length = 2000)   // NEW: default limit is 255 characters, which is short for notes
    private String notes; // Optional

    public Book() {}
    
    // Base Constructor
    public Book (String title, String author, BookLanguage language, BookFormat format, boolean isRead, boolean isSoiled) {
        this.title = title;
        this.author = author;
        this.language = language;
        this.format = format;
        this.isRead = isRead;
        this.isSoiled = isSoiled;
        this.seriesName = null;
        this.volumeNumber = -1;
        this.date = null;
        this.coverUrl = null;
        this.notes = null;
    }

    // Constructor with Additional Details
    public Book (String title, String author, BookLanguage language, BookFormat format, boolean isRead, boolean isSoiled, String seriesName, Integer volumeNumber, LocalDate date, String coverUrl, String notes) {
        this.title = title;
        this.author = author;
        this.language = language;
        this.format = format;
        this.isRead = isRead;
        this.isSoiled = isSoiled;
        this.seriesName = seriesName;
        this.volumeNumber = volumeNumber;
        this.date = date;
        this.coverUrl = coverUrl;
        this.notes = notes;
    }



    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public BookLanguage getLanguage() { return language; }
    public void setLanguage(BookLanguage language) { this.language = language; }

    public BookFormat getFormat() { return format; }
    public void setFormat(BookFormat format) { this.format = format; }

    public String getSeriesName() { return seriesName; }
    public void setSeriesName(String seriesName) { this.seriesName = seriesName; }

    public Integer getVolumeNumber() { return volumeNumber; }
    public void setVolumeNumber(Integer volumeNumber) { this.volumeNumber = volumeNumber; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean isRead) { this.isRead = isRead; }

    public boolean isSoiled() { return isSoiled; }
    public void setSoiled(boolean isSoiled) { this.isSoiled = isSoiled; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
