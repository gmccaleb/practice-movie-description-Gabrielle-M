package com.example.MovieManager.Controllers;

import com.example.MovieManager.Models.Movie;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    // creates movie list
        private List<Movie> movies = new ArrayList<>();


        @GetMapping
        public List<Movie> getAllMovies(){
           return movies;
        }


        @PostMapping
        public Movie addMovie(@RequestBody Movie movie){


            // New instance of AI client
            Client client = new Client();

            // Prompt that AI will answer
            String query1 = "Please give a short detailed description of this movie without any spoilers: " + movie.getTitle();
            String query2 = "Please give a list of 3 similar movies, titles only no other text, based off this title: " + movie.getTitle() + ", this rating on a scale of 5: " + movie.getRating()
                    + ", and these comments: " + movie.getComments() + ". Do not explain reasoning, I want the response to be in this format: title1, title2, title3";

            // try/catch for generateContent to work
            try {
                GenerateContentResponse response1 = client.models.generateContent("gemini-2.5-flash-lite", query1, null);

                // sets movie description to whatever AI said
                movie.setDescription(response1.text());

                GenerateContentResponse response2 = client.models.generateContent("gemini-2.5-flash-lite", query2, null);

                // sets movie description to whatever AI said
                movie.setSuggestions(response2.text());
            } catch (IOException | HttpException e) {
                System.err.println("Error communicating with Gemini:");
            }


            // Add movie to list
            movies.add(movie);

            return movie;
        }

    @GetMapping("/suggestions/{title}")
    public String getMovieSuggestions(@PathVariable String title){

           String suggestions = "";
            for(Movie movie:movies){
                if(movie.getTitle().equals(title)){
                    suggestions = movie.getSuggestions();
                }else{
                    suggestions = null;
                }

            }
            return suggestions;

    }


    }

