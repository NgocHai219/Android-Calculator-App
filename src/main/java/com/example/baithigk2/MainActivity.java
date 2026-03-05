package com.example.baithigk2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtNum1, edtNum2;
    Button btnAdd, btnMod;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ
        edtNum1 = findViewById(R.id.edtNum1);
        edtNum2 = findViewById(R.id.edtNum2);
        btnAdd = findViewById(R.id.btnAdd);
        btnMod = findViewById(R.id.btnPercent);
        txtResult = findViewById(R.id.txtResult);

        // Nút +
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tinhCong();
            }
        });

        // Nút %
        btnMod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tinhChiaLayDu();
            }
        });
    }

    private void tinhCong() {
        String s1 = edtNum1.getText().toString().trim();
        String s2 = edtNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            txtResult.setText("Vui lòng nhập đủ số");
            return;
        }

        int num1 = Integer.parseInt(s1);
        int num2 = Integer.parseInt(s2);

        int result = num1 + num2;

        txtResult.setText(num1 + " + " + num2 + " = " + result);
    }

    private void tinhChiaLayDu() {
        String s1 = edtNum1.getText().toString().trim();
        String s2 = edtNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            txtResult.setText("Vui lòng nhập đủ số");
            return;
        }

        int num1 = Integer.parseInt(s1);
        int num2 = Integer.parseInt(s2);

        if (num2 == 0) {
            txtResult.setText("Không thể chia cho 0");
            return;
        }

        int phanDu = num1 % num2;

        txtResult.setText(num1 + " % " + num2 + " = " + phanDu);
    }
}