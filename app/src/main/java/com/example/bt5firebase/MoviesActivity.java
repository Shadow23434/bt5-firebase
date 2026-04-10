package com.example.bt5firebase;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bt5firebase.data.AppDatabase;
import com.example.bt5firebase.data.dao.MovieDao;
import com.example.bt5firebase.data.model.MovieEntity;
import com.example.bt5firebase.ui.adapter.MovieAdapter;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

public class MoviesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movies);

        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.rvMovies);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        MovieDao movieDao = AppDatabase.getInstance(this).movieDao();
        ensureAvengersEndgame(movieDao);

        List<MovieEntity> movies = movieDao.getAll();
        recyclerView.setAdapter(new MovieAdapter(movies));
    }

    private void ensureAvengersEndgame(MovieDao movieDao) {
        if (movieDao.countByTitle("Avengers: Endgame") > 0) {
            return;
        }

        MovieEntity movie = new MovieEntity();
        movie.title = "Avengers: Endgame";
        movie.genre = "Action, Sci-Fi";
        movie.durationMinutes = 181;
        movie.rating = "8.4";
        movieDao.insert(movie);
    }
}
