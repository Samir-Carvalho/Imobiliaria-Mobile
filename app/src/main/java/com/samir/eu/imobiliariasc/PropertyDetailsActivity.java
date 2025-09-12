package com.samir.eu.imobiliariasc.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.samir.eu.imobiliariasc.R;
import com.samir.eu.imobiliariasc.model.Imovel;

public class PropertyDetailsActivity extends AppCompatActivity {

    // 1. Declaração dos componentes da interface
    private ImageView propertyImage;
    private TextView propertyTitle;
    private TextView propertyPrice;
    private TextView propertyDescription;
    private FloatingActionButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Associa esta classe ao seu layout XML
        setContentView(R.layout.activity_property_details);


    }
}