package com.example.ignou_students_app;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ProfilePagerAdapter extends FragmentStateAdapter {

    public ProfilePagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new AcademicFragment(); // Academic Details Fragment
            case 1:
                return new ContactFragment(); // Contact Details Fragment
            case 2:
                return new ResourcesFragment(); // Resources Fragment
            default:
                return new AcademicFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3; // Total 3 tabs
    }
}
