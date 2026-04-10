package com.example.bt5firebase.data.dao;

import androidx.room.Dao;
import androidx.room.Query;

import com.example.bt5firebase.data.model.TheaterEntity;

import java.util.List;

@Dao
public interface TheaterDao {
    @Query("SELECT * FROM Theaters ORDER BY name")
    List<TheaterEntity> getAll();
}
