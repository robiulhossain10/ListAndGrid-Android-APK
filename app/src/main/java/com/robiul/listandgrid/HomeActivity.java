package com.robiul.listandgrid;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    CardView labTest, findDoctor, orderList,healthArticle,buyMedicine,logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        labTest = findViewById(R.id.cardLabTest);
        findDoctor = findViewById(R.id.cardFindDoctor);
        orderList = findViewById(R.id.cardOrderDetails);
        healthArticle = findViewById(R.id.cardHealthDoctor);
        buyMedicine = findViewById(R.id.cardBuyMedicine);
        logout = findViewById(R.id.cardExit);

        labTest.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, LabTestActivity.class));
        });

        findDoctor.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, FindDoctorActivity.class));
        });

        orderList.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, OrderListActivity.class));
        });

        healthArticle.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, HealthArticleActivity.class));
        });

        buyMedicine.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, BuyMedicineActivity.class));
        });

        logout.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
}