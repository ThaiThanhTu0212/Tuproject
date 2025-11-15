package com.example.viewpage_project.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.viewpage_project.fragment.CategoryFragment;
import com.example.viewpage_project.fragment.HomeFragment;
import com.example.viewpage_project.fragment.ProfileFragment;

import java.util.ArrayList;
import java.util.List;

public class ViewPagerAdapter extends FragmentStateAdapter {

    private List<Fragment> fragments = new ArrayList<>();
    private String[] tabTitles = {"Trang Chủ", "Danh Mục", "Cá Nhân"};

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        fragments.add(new HomeFragment());
        fragments.add(new CategoryFragment());
        fragments.add(new ProfileFragment());
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        return fragments.size();
    }

    public CharSequence getPageTitle(int position) {
        return tabTitles[position];
    }
}