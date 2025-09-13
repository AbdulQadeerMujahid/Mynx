package com.netflixclone.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Movie;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;


import com.hassaan.netflixclone.Adapter.Adaptery;
import com.hassaan.netflixclone.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

public class MainActivity extends AppCompatActivity {
    //popular movies https://api.themoviedb.org/3/movie/157336?api_key=6768777a5b0a0656fa744a9d36f4b61e
    public static  String JSON_URL = "https://api.themoviedb.org/3/movie/top_rated?api_key=6768777a5b0a0656fa744a9d36f4b61e";
    public static  String JSON_URL2 = "https://api.themoviedb.org/3/movie/upcoming?api_key=6768777a5b0a0656fa744a9d36f4b61e";
    private EditText searchEditText;
    List<MovieModel> movieList,movieList2;
    RecyclerView recyclerView,recyclerView2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        searchEditText = findViewById(R.id.search);
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMovieList(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


        movieList = new ArrayList<>();
        movieList2 = new ArrayList<>();
        recyclerView = findViewById(R.id.rv1);
        recyclerView2 = findViewById(R.id.rv2);
        GetData getData = new GetData();
        getData.execute();
        GetData2 getData2 = new GetData2();
        getData2.execute();

    }
    public class GetData extends AsyncTask<String, String, String> {

        @Override
        protected String doInBackground(String... strings) {
            String current = "";
            HttpsURLConnection urlConnection = null;
            try {
                URL url = new URL(JSON_URL);
                urlConnection = (HttpsURLConnection) url.openConnection();
                InputStream is = urlConnection.getInputStream();
                InputStreamReader isr = new InputStreamReader(is);

                int data = isr.read();
                while (data != -1) {
                    current += (char) data;
                    data = isr.read();
                }
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                if (urlConnection != null) {
                    urlConnection.disconnect();
                }
            }
            return current; // Moved outside the try block
        }

        @Override
        protected void onPostExecute(String s) {
            try {
                JSONObject jsonObject = new JSONObject(s);
                JSONArray  jsonArray = jsonObject.getJSONArray("results");
                for(int i = 0;i<jsonArray.length();i++){
                JSONObject jsonObject1 = jsonArray.getJSONObject(i);
                MovieModel movieModel = new MovieModel();
                movieModel.setId(jsonObject1.getString("vote_average"));
                movieModel.setName(jsonObject1.getString("title"));
                movieModel.setImg(jsonObject1.getString("poster_path"));

                movieList.add(movieModel);
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
            PutDataIntoRecyclerView1(movieList);
        }
    }
    private void PutDataIntoRecyclerView1(List<MovieModel> movieList){
        Adaptery adaptery = new Adaptery(this, movieList);
        LinearLayoutManager llManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(llManager);
        recyclerView.setAdapter(adaptery);
    }
    public class GetData2 extends AsyncTask<String, String, String> {

        @Override
        protected String doInBackground(String... strings) {
            String current = "";
            HttpsURLConnection urlConnection = null;
            try {
                URL url = new URL(JSON_URL2);
                urlConnection = (HttpsURLConnection) url.openConnection();
                InputStream is = urlConnection.getInputStream();
                InputStreamReader isr = new InputStreamReader(is);

                int data = isr.read();
                while (data != -1) {
                    current += (char) data;
                    data = isr.read();
                }
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                if (urlConnection != null) {
                    urlConnection.disconnect();
                }
            }
            return current; // Moved outside the try block
        }

        @Override
        protected void onPostExecute(String s) {
            try {
                JSONObject jsonObject = new JSONObject(s);
                JSONArray  jsonArray = jsonObject.getJSONArray("results");
                for(int i = 0;i<jsonArray.length();i++){
                    JSONObject jsonObject1 = jsonArray.getJSONObject(i);
                    MovieModel movieModel = new MovieModel();
                    movieModel.setId(jsonObject1.getString("vote_average"));
                    movieModel.setName(jsonObject1.getString("title"));
                    movieModel.setImg(jsonObject1.getString("poster_path"));

                    movieList2.add(movieModel);
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
            PutDataIntoRecyclerView2(movieList2);
        }
    }
    private void PutDataIntoRecyclerView2(List<MovieModel> movieList){
        Adaptery adaptery2 = new Adaptery(this, movieList2);
        LinearLayoutManager llManager2 = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView2.setLayoutManager(llManager2);
        recyclerView2.setAdapter(adaptery2);
    }
    private void filterMovieList(String query) {
        // Filter the first RecyclerView
        List<MovieModel> filteredList1 = filterList(movieList, query);
        PutDataIntoRecyclerView1(filteredList1);

        // Filter the second RecyclerView
        List<MovieModel> filteredList2 = filterList(movieList2, query);
        PutDataIntoRecyclerView2(filteredList2);
    }
    private List<MovieModel> filterList(List<MovieModel> originalList, String query) {
        List<MovieModel> filteredList = new ArrayList<>();
        for (MovieModel movie : originalList) {
            // filtering based on movie name that search.getText.toString
            if (movie.getName().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(movie);
            }
        }
        return filteredList;
    }
}