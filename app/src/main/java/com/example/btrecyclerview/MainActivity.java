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
        personList.add(new Person(R.drawable.ic_people, "Thái Thanh Tú", "Sinh viên UTE"));
        personList.add(new Person(R.drawable.ic_people, "Trương Đức Huy", "Designer"));
        personList.add(new Person(R.drawable.ic_people, "Nguyễn Văn Hoàng", "Developer"));
        personList.add(new Person(R.drawable.ic_people, "Lê Thị Lan", "Tester"));
        personList.add(new Person(R.drawable.ic_people, "Nguyễn Ngọc Tuấn", "Tester"));

        adapter = new PersonAdapter(this, personList);
        recyclerView.setAdapter(adapter);
    }
}
