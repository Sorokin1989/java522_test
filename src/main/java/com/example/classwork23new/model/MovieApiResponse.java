package com.example.classwork23new.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class MovieApiResponse {

  public String totalResults;
  @JsonProperty("Response")
    public String response;
//   public Movie[] Search;

    @JsonProperty("Search")
    public ArrayList<Movie> movies=new ArrayList<>();
//   public List<Movie> search;
    public String AUTHOR="Dima Sorokin";


}


