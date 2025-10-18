package com.example.tsdmh_7s22_225_pdos_puno;

import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;

public class Encuesta extends AppCompatActivity {
    TextView txtcal;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_encuesta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtcal = findViewById(R.id.txtcal);
    }
    int r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, resul;
    TextView txtcal;

    public void pre1(View v) {
        if (v.getId() == R.id.p1c) { r1 = 1; } else { r1 = 0; }
    }

    public void pre2(View v) {
        if (v.getId() == R.id.p2c) { r2 = 1; } else { r2 = 0; }
    }

    public void pre3(View v) {
        if (v.getId() == R.id.p3b) { r3 = 1; } else { r3 = 0; }
    }

    public void pre4(View v) {
        if (v.getId() == R.id.p4b) { r4 = 1; } else { r4 = 0; }
    }

    public void pre5(View v) {
        if (v.getId() == R.id.p5b) { r5 = 1; } else { r5 = 0; }
    }

    public void pre6(View v) {
        if (v.getId() == R.id.p6b) { r6 = 1; } else { r6 = 0; }
    }

    public void pre7(View v) {
        if (v.getId() == R.id.p7b) { r7 = 1; } else { r7 = 0; }
    }

    public void pre8(View v) {
        if (v.getId() == R.id.p8b) { r8 = 1; } else { r8 = 0; }
    }

    public void pre9(View v) {
        if (v.getId() == R.id.p9c) { r9 = 1; } else { r9 = 0; }
    }

    public void pre10(View v) {
        if (v.getId() == R.id.p10b) { r10 = 1; } else { r10 = 0; }
    }

    public void pre11(View v) {
        if (v.getId() == R.id.p11b) { r11 = 1; } else { r11 = 0; }
    }

    public void pre12(View v) {
        if (v.getId() == R.id.p12a) { r12 = 1; } else { r12 = 0; }
    }

    public void pre13(View v) {
        if (v.getId() == R.id.p13b) { r13 = 1; } else { r13 = 0; }
    }

    public void pre14(View v) {
        if (v.getId() == R.id.p14b) { r14 = 1; } else { r14 = 0; }
    }

    public void pre15(View v) {
        if (v.getId() == R.id.p15b) { r15 = 1; } else { r15 = 0; }
    }

    public void but(View v) {
        resul = r1 + r2 + r3 + r4 + r5 + r6 + r7 + r8 + r9 + r10 + r11 + r12 + r13 + r14 + r15;
        txtcal = findViewById(R.id.txtcal);
        txtcal.setText("Tu resultado es: " + resul + " de 15");
    }

}