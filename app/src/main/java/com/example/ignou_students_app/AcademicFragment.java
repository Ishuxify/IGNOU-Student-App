package com.example.ignou_students_app;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


public class AcademicFragment extends Fragment {

    TextView courseValue,collegeValue,yearValue;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       View view= inflater.inflate(R.layout.fragment_academic, container, false);


       courseValue=view.findViewById(R.id.courseValue);
       collegeValue=view.findViewById(R.id.collegeValue);
       yearValue=view.findViewById(R.id.yearValue);


       //bhia dekh ab isme jo details h voh hum either user sai get krke set krwa lenge ya phir api integrate krenge.


       return view;
    }
}