package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    //declare the variables to be able to reference it later
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    Button AddButton;
    Button RemoveButton;
    EditText CityName;

    int cityPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cityList = findViewById(R.id.city_list);
        AddButton = findViewById(R.id.add_city);
        RemoveButton = findViewById(R.id.remove_city);
        CityName = findViewById(R.id.edit_text);

        String []cities = {"Edmonton", "Vancouver"};

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>( this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        AddButton.setOnClickListener(v -> {
            String cityName = CityName.getText().toString();
            if(!cityName.isEmpty())
            {
                dataList.add(cityName);
                cityAdapter.notifyDataSetChanged();
                CityName.setText("");
            }
        });

        cityList.setOnItemClickListener((parent, view, position, id)->{
            cityPosition = position;
        });

        RemoveButton.setOnClickListener(v ->{
            if(cityPosition != -1 && !dataList.isEmpty()){

                dataList.remove(cityPosition);
                cityAdapter.notifyDataSetChanged();

                cityPosition = -1;
            }
        });
    }
}