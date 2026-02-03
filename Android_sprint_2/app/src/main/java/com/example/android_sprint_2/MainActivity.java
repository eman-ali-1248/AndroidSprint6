package com.example.android_sprint_2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdaptor;
    ArrayList<String> dataList;
    Button add_city;
    Button delete_city;
    Button confirm;
    EditText add_text;
    int index=-1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        cityList=findViewById(R.id.city_list);
        add_city=findViewById(R.id.add_city);
        delete_city=findViewById(R.id.delete_city);
        confirm=findViewById(R.id.confirm);
        add_text=findViewById(R.id.adding);
        String []cities={"Edmonton","Vancouver","Moscow","Sydney","Berlin","Vienna","Tokyo","Beijing","Osaka","New Delhi"};
        dataList=new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));
        cityAdaptor=new ArrayAdapter<>(this,R.layout.content,dataList);
        cityList.setAdapter(cityAdaptor);
        cityList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                index=position;
                Toast.makeText(MainActivity.this,
                        "Selected: " + dataList.get(position),
                        Toast.LENGTH_SHORT).show();
            }
        });
        add_city.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                add_text.setText("");
                add_text.requestFocus();
            }
        });
        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newCity = add_text.getText().toString().trim();
                if (newCity.isEmpty()) {
                    return;
                }
                dataList.add(newCity);
                cityAdaptor.notifyDataSetChanged();
                add_text.setText("");
                Toast.makeText(MainActivity.this,
                        "Added: " + newCity,
                        Toast.LENGTH_SHORT).show();
            }
        });
        delete_city.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(index==-1) {
                    return;
                }
                String removed=dataList.remove(index);
                cityAdaptor.notifyDataSetChanged();
                index=-1;
                Toast.makeText(MainActivity.this,
                        "Deleted: " + removed,
                        Toast.LENGTH_SHORT).show();
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}