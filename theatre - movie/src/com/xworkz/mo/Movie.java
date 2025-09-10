package com.xworkz.mo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Movie {

    private int movieId;
    private String movieName;
    private String genre;
    private String language;
    private int duration;
    private int rating;
}