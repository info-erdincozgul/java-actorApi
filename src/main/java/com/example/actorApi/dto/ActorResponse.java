package com.example.actorApi.dto;

import com.example.actorApi.entity.Movie;

import java.time.LocalDate;
import java.util.List;

public record ActorResponse(long id, String firstName, String lastName, LocalDate birthDate, List<Movie> movies) {
}
