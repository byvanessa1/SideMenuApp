package com.example.sidemenuappnew;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private LinearLayout menuLayout;
    private FrameLayout contentFrame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        menuLayout = findViewById(R.id.left_drawer);
        contentFrame = findViewById(R.id.content_frame);
        setupMenu();
    }

    private void setupMenu() {
        String[] menuItems = {"Home", "Profile", "Settings"};

        for (String item : menuItems) {
            TextView textView = new TextView(this);
            textView.setText(item);
            textView.setTextSize(20);
            textView.setPadding(40, 40, 40, 40);

            textView.setOnClickListener(v -> {
                Toast.makeText(this, item + " clicked",
                        Toast.LENGTH_SHORT).show();
                drawerLayout.closeDrawers();
            });

            menuLayout.addView(textView);
        }
    }
}