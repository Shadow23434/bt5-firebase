package com.example.bt5firebase.data.dao;

import androidx.room.Dao;
import androidx.room.Query;

import com.example.bt5firebase.data.model.MovieEntity;

import java.util.List;

@Dao
public interface MovieDao {
    @Query("SELECT * FROM Movies ORDER BY title")
    List<MovieEntity> getAll();
}
