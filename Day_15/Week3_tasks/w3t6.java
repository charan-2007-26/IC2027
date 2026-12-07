package Week3_tasks;

import java.util.Scanner;

class Movie{
    String Movie_name;
    double ticket_price;
    int available_Seats;
    int booked_Seats;
    
    public Movie(String movie_name, double ticket_price, int available_Seats, int booked_Seats) {
        Movie_name = movie_name;
        this.ticket_price = ticket_price;
        this.available_Seats = available_Seats;
        this.booked_Seats = booked_Seats;
    }
    void Book_Tickets(){
        if (available_Seats>=booked_Seats) {
             booked_Seats++;
             System.out.println(booked_Seats);
             available_Seats-=booked_Seats;
        }else{
            System.out.println("All Seats are Reserved");
        }
     
    }void Cancel_Tickets(){
        booked_Seats--;
        available_Seats++;


    }void available_Seats(){
        System.out.println("Available Seats : "+available_Seats);
    }

}

public class w3t6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Movie movie=new Movie("Krish", 250, 40, 0);
        boolean con=true;
       while (con!=false) {
         System.out.println("1.Book Ticket \n2.cancel ticket \n3.check available seats\n4.exit");
        System.out.println("Selet your chooice :");
        int ch=sc.nextInt();
        switch (ch) {
            case 1: 
                movie.Book_Tickets();
                break;

            case 2: 
                movie.Cancel_Tickets();
                break;  
            case 3: 
                movie.available_Seats();
                break;       
            case 4:
                System.out.println("Existing>>>>");
                con=false;
                break;
            default:
                break;
        }
       }
    }
    
}
