# My Personal Library 

## *What will the application do?*

The Personal Library Application is designed to help users manage their book collection and track their reading progress. Its primary features include:

- **Library Management:** Allows users to add and remove books from their personal library, Books will include  details like the title, author, and number of pages.
- **Reading Progress Tracking:** For books that are currently being read, the app tracks the most recent page read, the time spent reading during each session, and calculates total time spent reading once the book is finished.
- **Reading Session Management:** Users can add reading sessions, during which they track how many pages they’ve read and how much time they've spent reading.
- **Reading Status:** Each book will have a status indicating whether it is not started, currently being read, or finished, helping users monitor their reading progress.
- **Reading History Overview:** The app provides a summary of all finished books and total time spent reading, offering an overview of the user’s reading history.

## *Who will use it?*

The application is intended for book lovers and readers who want to manage and track their personal library. Whether you own a large collection of books or want to track individual reading progress, this app provides the tools needed to stay organized.

I created this app to meet my personal needs as an enthusiastic reader with a large home library, but it will be useful for anyone seeking to keep detailed records of their reading activities.

## *User Stories* 

- **Adding a Book to the Library:**
As a user, I want to be able to add a book to my library, specifying details of the book such as the title, author, number of pages, reading status and reading session so that I can keep track of the books I own.

- **Viewing Library List:**
As a user, I want to be able to view a list of all the books in my library.

- **Adding a Reading Session:**
As a user, I want to add a reading session for a book I am currently reading, and when I finish the session, I want to store the number of pages read and minutes spent during the session.

- **Updating Reading Progress:**
As a user, I want to be able to update the reading progress of a book I am currently reading by recording the last page read and the time spent during each reading session.

- **Marking a Book as Finished:**
As a user, I want to be able to mark a book as finished and track how much total time I spent reading it, so I can see how long it took to complete the book.

- **Viewing Finished Books:**
As a user, I want to be able to view a list of all the books that I have finished, so I can review my completed reading history.

- **Removing a Book from the Library:**
As a user, I want to be able to remove a book from my library when I no longer wish to keep it.

- **Saving the application:**
As a user, I want to be able to save my library to file (if I so choose)

- **Load the application:**
As a user, I want to be able to be able to load my library from file (if I so choose) 

# **Instructions for End User:** 
- You can generate the first required action related to the user story "adding multiple books to the library" by clicking the "Add Book" button at the top of the application. Enter the book's details (title, author, and total pages) in the dialog that appears, then click OK to add the book.

- You can generate the second required action related to the user story "adding multiple books to the library" by selecting a book in the table and clicking the "Mark as Read" button. This updates the book's status to "Read" in the table.

- You can locate my visual component by viewing the table in the center of the application. This table dynamically displays all books in the library, including their title, author, total pages, and read status. It updates automatically when books are added, removed, or marked as read.

- You can save the state of my application by clicking the "Save Library" button at the top of the application. This saves the current library state to a file, and a confirmation message will appear upon success.

- You can reload the state of my application by clicking the "Load Library" button at the top of the application. This loads a previously saved library state from a file, and a confirmation message will appear upon success.

# Phase 4 Task 2 
- Event Log:
- Tue Nov 28 20:23:45 PST 2024
- Book added: Harry Potter
- Tue Nov 28 20:25:12 PST 2024
- Book marked as read: Harry Potter
- Tue Nov 28 20:26:03 PST 2024
- Book removed by title: Harry Potter

# Phase 4 task 3
Reflection on UML Design
The UML class diagram shows a clear separation of concerns between the model, persistence, and UI components. The Library class manages Book objects effectively, while JsonReader and JsonWriter handle persistence independently. The GUI, represented by LibraryGuiApp, integrates well with the Library and displays data using BookTableModel.

If given more time, I would improve event logging by adopting an Observer Pattern, allowing the EventLog to automatically track changes in the model without requiring manual calls in each method. This would reduce coupling and improve maintainability. Additionally, further modularizing the LibraryGuiApp by separating GUI initialization from user interaction logic would simplify future enhancements and testing. While these changes might increase initial effort, they would improve the system's flexibility and robustness over time.
