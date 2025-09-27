package com.example.myapplication;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText x,y;
    Button z;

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
        connect();
    }

    private void connect() {
        x=findViewById(R.id.etweightMain);
        y=findViewById(R.id.editTextText2);
        z=findViewById(R.id.button);;
    }

    public void clac(View view) {
        String v=x.getText().toString();
        String h=y.getText().toString();
        if (v.isEmpty()|| !TextUtils.isDigitsOnly(v)||!TextUtils.isDigitsOnly(v)||v.isEmpty()){
            Toast.makeText(this,"checkyou inputs",Toast.LENGTH_SHORT).show();
            return;
        }
        Double sum1,sum2;

        sum1=Double.parseDouble(v);
        sum2=Double.parseDouble(h);
        Double bmi=sum1/(sum2*sum2);
        Toast toast = Toast.makeText(this, "your bmi is" + bmi, Toast.LENGTH_SHORT);
        toast.show();
    }
}