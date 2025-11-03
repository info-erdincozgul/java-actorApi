package com.example.actorApi.service;

import com.example.actorApi.entity.Actor;

import java.util.List;

public interface ActorService {
    List<Actor> findAll();

    Actor findById(long id);

    Actor save(Actor actor);

    void delete(Actor actor);
}
