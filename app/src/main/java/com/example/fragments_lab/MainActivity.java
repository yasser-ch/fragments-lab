package com.example.fragments_lab;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button btnMission, btnPropulsion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMission    = findViewById(R.id.btnMission);
        btnPropulsion = findViewById(R.id.btnPropulsion);

        if (savedInstanceState == null) {
            loadFragment(new FragmentOne(), false);
        }

        btnMission.setOnClickListener(v -> {
            setActiveTab(true);
            loadFragment(new FragmentOne(), true);
        });

        btnPropulsion.setOnClickListener(v -> {
            setActiveTab(false);
            loadFragment(new FragmentTwo(), true);
        });
    }

    private void loadFragment(Fragment fragment, boolean backStack) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction()
                .setReorderingAllowed(true)
                .setCustomAnimations(
                        android.R.anim.fade_in,
                        android.R.anim.fade_out
                )
                .replace(R.id.cosmos_container, fragment);

        if (backStack) ft.addToBackStack(null);
        ft.commit();
    }

    private void setActiveTab(boolean isMission) {
        if (isMission) {
            btnMission.setBackgroundResource(R.drawable.bg_tab_active);
            btnMission.setTextColor(getColor(R.color.white));
            btnPropulsion.setBackgroundColor(android.graphics.Color.TRANSPARENT);
            btnPropulsion.setTextColor(getColor(R.color.text_secondary));
        } else {
            btnPropulsion.setBackgroundResource(R.drawable.bg_tab_active);
            btnPropulsion.setTextColor(getColor(R.color.white));
            btnMission.setBackgroundColor(android.graphics.Color.TRANSPARENT);
            btnMission.setTextColor(getColor(R.color.text_secondary));
        }
    }
}