package com.example.actorApi.dto;

import com.example.actorApi.entity.Actor;
import com.example.actorApi.entity.Movie;
import lombok.Data;

import java.util.List;

@Data
public class ActorRequest {
    private List<Movie> movies;
    private Actor actor;
}
