package com.example.lab02_resend2;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public static void main(String[] args) {

        User Jane = new User();

        Jane.userName = "JJJane";
        Jane.gender = "Famale";
        Jane.age = 21;
        Jane.code = "TripleJ1234";

        Jane.checkCode();

        TextNote note1 = new TextNote();

        note1.title = "Diary3";
        note1.context = "Diary";
        note1.dateCreated = "30/09/2020";

        note1.getSummary();
    }
}