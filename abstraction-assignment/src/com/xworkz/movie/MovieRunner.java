
package com.xworkz.movie;

import com.xworkz.movie.impl.BookMyShowImpl;

public class MovieRunner {
    public static void main(String[] args) {
        MovieTicketService service = new BookMyShowImpl();
        service.searchMovie();
        service.bookTicket();
        service.cancelTicket();
    }

    public static interface MovieTicketService {
        void searchMovie();
        void bookTicket();
        void cancelTicket();
    }
}
