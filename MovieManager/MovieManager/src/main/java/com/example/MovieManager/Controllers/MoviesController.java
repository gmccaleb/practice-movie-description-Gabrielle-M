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
            String query = "Please give a short detailed description of this movie without any spoilers: " + movie.getTitle();

            // try/catch for generateContent to work
            try {
                GenerateContentResponse response = client.models.generateContent("gemini-2.0-flash-001", query, null);

                // sets movie description to whatever AI said
                movie.setDescription(response.text());
            } catch (IOException | HttpException e) {
                System.err.println("Error communicating with Gemini:");
            }

            // Add movie to list
            movies.add(movie);

            return movie;
        }


    }

