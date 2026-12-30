package com.bsit.eve_tasbeehapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnC ;
    Button btn3, btn1, btnR, btnNoL;
    TextView view ;

    int count = 0;
    int limit = 0;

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

        btn3 = findViewById(R.id.btn33);
        btn1 = findViewById(R.id.btn100);
        btnR = findViewById(R.id.btnReset);
        btnNoL = findViewById(R.id.btnNoLimit);
        btnC = findViewById(R.id.btnCount);

        view = findViewById(R.id.txtCount);

        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(limit== 33 ) {
                    view.setText("" + count);
                }
                else if (limit == 100 ){
                    count++;
                    view.setText("" + count);
                }

            }
        });

        btnR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count = 0;
                view.setText("" + count);

            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(count ==100 & count >= 100 ) {
                    view.setText("" + count);
                }
                else {
                    count++;
                    view.setText("" + count);
                }

            }
        });
    }
}