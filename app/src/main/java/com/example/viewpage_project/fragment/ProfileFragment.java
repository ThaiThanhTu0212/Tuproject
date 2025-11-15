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

public class ProfileFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        setupRecyclerView(recyclerView, "Cá Nhân");
        return view;
    }

    private void setupRecyclerView(RecyclerView recyclerView, String title) {
        List<String> items = Arrays.asList("Thông tin cá nhân", "Đơn hàng", "Yêu thích", "Cài đặt", "Đăng xuất");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new SimpleAdapter(items));
    }
}