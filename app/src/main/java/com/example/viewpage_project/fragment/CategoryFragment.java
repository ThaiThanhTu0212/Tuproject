package com.example.viewpage_project.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.viewpage_project.R;
import com.example.viewpage_project.adapter.SimpleAdapter;

import java.util.Arrays;
import java.util.List;

public class CategoryFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        setupRecyclerView(recyclerView, "Danh Mục");
        return view;
    }

    private void setupRecyclerView(RecyclerView recyclerView, String title) {
        List<String> items = Arrays.asList("Điện thoại", "Laptop", "Tai nghe", "Đồng hồ", "Phụ kiện");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new SimpleAdapter(items));
    }
}