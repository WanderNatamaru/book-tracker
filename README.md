# Book Tracker
This is a personal project I wanted to do in order to keep track of the books that I read. And since I have a book on Spring, I figured I would create a web application to do just that. Currently I'm using it to track 124+ of my books so it's pretty neat for me.

![Library page](/screenshots/library-screenshot.png)
![Stats page](/screenshots/stats-screenshot.png)

## Features

- Add, edit, and delete books
- Store title, author, language, format, series, volume number, read status, and notes
- Filter books by different fields
- View reading stats

## Architecture

Creating/Adding/Deleting a book
```mermaid
graph TD;
    Browser-->BookController;
    BookController-->BookService;
    BookService-->BookRepository;
    BookRepository-->Database[(H2 Database)];
    BookController-->Template[Thymeleaf Page];
    Template-->Browser;
```

## Tech Stack

- Java 25
- Spring Boot
- Thymeleaf
- H2 database (SQL)
- Maven

## Getting Started

1. Clone the repository:
   ```
   git clone https://github.com/WanderNatamaru/book-tracker.git
   ```
2. Go into the folder:
   ```
   cd book-tracker
   ```
3. Run the app:
   ```
   ./mvnw spring-boot:run
   ```
4. Open http://localhost:8080 in your browser.

## What I Learned

- How Spring Boot connects a web page, the code behind it, and a database
- Reinforced the concept of the MVC software architectural pattern, handling GET and POST requests, and server-side loading template engines to generate HTML
- I can now track my manga and light novel collection! 
