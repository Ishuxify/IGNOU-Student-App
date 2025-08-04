package com.example.ignou_students_app;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ContactFragment extends Fragment {

   TextView mobileValue,emailValue,addressValue;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       View view= inflater.inflate(R.layout.fragment_contact, container, false);

       mobileValue=view.findViewById(R.id.mobileValue);
       emailValue=view.findViewById(R.id.emailValue);
       addressValue=view.findViewById(R.id.addressValue);

       return view;
    }
}