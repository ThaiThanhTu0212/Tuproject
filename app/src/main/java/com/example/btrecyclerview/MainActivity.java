package com.example.btrecyclerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PersonAdapter adapter;
    private List<Person> personList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        personList = new ArrayList<>();
        personList.add(new Person(R.drawable.ic_people, "Nguyễn Anh Tuấn", "Sinh viên UTE"));
        personList.add(new Person(R.drawable.ic_people, "Trần Thị Minh", "Designer"));
        personList.add(new Person(R.drawable.ic_people, "Phạm Văn Long", "Developer"));
        personList.add(new Person(R.drawable.ic_people, "Lê Thị Hồng", "Tester"));

        adapter = new PersonAdapter(this, personList);
        recyclerView.setAdapter(adapter);
    }
}
