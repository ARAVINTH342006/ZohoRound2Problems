package com.java.practice.zoho.advance.round3.coding;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

abstract class Scanner1{
    static Scanner scan=new Scanner(System.in);
}
class Book{
    private int book_id;
    private String book_name;
    private String author;
    private boolean isAvailable;

    Book(int book_id,String book_name,String author){
        this.book_id=book_id;
        this.book_name=book_name;
        this.author=author;
        this.isAvailable=true;
    }

    public int getBookId(){
        return book_id;
    }
    public String getBookName(){
        return book_name;
    }
    public String getAuthorName(){
        return author;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }
    public void setIsAvailable(boolean isAvailable){
        this.isAvailable=isAvailable;
    }
}
class Library extends Scanner1{
    static private Map<Integer,Book> books=new HashMap<>();
    public void addBook(int id){
        System.out.println("Enter BookName=");
        String bookName=scan.next();
        System.out.println("Enter AuthorName=");
        String authorName=scan.next();
        books.put(id,new Book(id,bookName,authorName));
        System.out.println("|BookId|="+id+"|Name|="+bookName+"|Author|="+authorName+" is added in library");
    }
    public void showBook(){
        for(int id:books.keySet()){
            Book currBook=books.get(id);
            System.out.println(
                    currBook.getBookId()+"|"
                            +currBook.getBookName()+"|"
                            +currBook.getAuthorName()+"|"
                            +currBook.getIsAvailable()
            );
        }
    }
    public void issueBook(String title){
        boolean availabelCheck=true;
        for(int key:books.keySet()){
            Book currBook=books.get(key);
            if(title.equals(currBook.getBookName())){
                if(currBook.getIsAvailable()){
                    currBook.setIsAvailable(false);
                    System.out.println(currBook.getBookId()+"|"+currBook.getBookName()+"|"+currBook.getAuthorName()+" is issued");
                }
                else{
                    System.out.println("!It is not Available");

                }
                availabelCheck=false;
            }
        }
        if(availabelCheck){
            System.out.println("!Book is not in library");
        }
    }
    public void returnBook(int id){
        Book currBook=books.get(id);
        if(!currBook.getIsAvailable()){
            currBook.setIsAvailable(true);
            System.out.println(id+"|"+currBook.getBookName()+"|"+currBook.getAuthorName()+" is returned");
        }
        else{
            System.out.println("!!!Already book is available in library");
        }

    }
}
public class LibraryManagementSystem extends Scanner1{
    static int bookId=1;
    public static void main(String[] args) {
        Library library=new Library();
        while(true){
            System.out.println("=========LibraryManagementSystem=========");
            System.out.println("1.AddBook");
            System.out.println("2.ShowBook");
            System.out.println("3.IssuedBook");
            System.out.println("4.ReturnBook");
            System.out.println("5.Exit");

            System.out.println("Enter the choice=");

            int choice=scan.nextInt();

            switch (choice){
                case 1->library.addBook(bookId++);
                case 2->library.showBook();
                case 3->{
                    System.out.println("Enter Tittle=");
                    String title=scan.next();
                    library.issueBook(title);
                }
                case 4->{
                    System.out.println("Enter BookId=");
                    int id=scan.nextInt();
                    library.returnBook(id);
                }
                case 5->{
                    System.out.println("!Bye");
                    return;
                }
                default -> {
                    System.out.println("!Invalid choice");
                }
            }

        }
    }
}
