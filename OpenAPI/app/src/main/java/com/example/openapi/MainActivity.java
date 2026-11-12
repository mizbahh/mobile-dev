package com.example.openapi;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private static final String BASE_URL = "https://api.openbrewerydb.org/v1/breweries";

    private EditText etCity;
    private BreweryAdapter adapter;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCity = findViewById(R.id.etCity);
        Button btnSearch = findViewById(R.id.btnSearch);
        RecyclerView rv = findViewById(R.id.rvBreweries);

        adapter = new BreweryAdapter(new ArrayList<>(), this::openInMaps);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> {
            String city = etCity.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "Please enter a city", Toast.LENGTH_SHORT).show();
                return;
            }
            fetchBreweries(city);
        });
    }

    private void fetchBreweries(String city) {
        executor.execute(() -> {
            List<Brewery> results = new ArrayList<>();
            String error = null;
            HttpURLConnection conn = null;
            try {
                String cityParam = URLEncoder.encode(
                        city.toLowerCase().replace(" ", "_"), "UTF-8");
                URL url = new URL(BASE_URL + "?by_city=" + cityParam + "&per_page=200");

                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                reader.close();

                JSONArray array = new JSONArray(sb.toString());
                for (int i = 0; i < array.length(); i++) {
                    JSONObject o = array.getJSONObject(i);
                    if (o.isNull("latitude") || o.isNull("longitude")) continue;

                    String name = o.getString("name");
                    double lat = Double.parseDouble(o.get("latitude").toString());
                    double lng = Double.parseDouble(o.get("longitude").toString());
                    results.add(new Brewery(name, lat, lng));
                }
            } catch (Exception e) {
                error = "Could not load breweries: " + e.getMessage();
            } finally {
                if (conn != null) conn.disconnect();
            }

            final String finalError = error;
            mainHandler.post(() -> {
                if (finalError != null) {
                    Toast.makeText(this, finalError, Toast.LENGTH_LONG).show();
                    return;
                }
                adapter.setBreweries(results);
                if (results.isEmpty()) {
                    Toast.makeText(this, "No mappable breweries found", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void openInMaps(Brewery b) {
        Uri uri = Uri.parse("geo:" + b.getLatitude() + "," + b.getLongitude()
                + "?z=17&q=" + Uri.encode(b.getName()));
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.setPackage("com.google.android.apps.maps");
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Google Maps is not installed", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}