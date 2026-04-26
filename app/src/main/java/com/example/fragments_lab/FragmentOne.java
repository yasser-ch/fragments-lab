package com.example.fragments_lab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentOne extends Fragment {

    private TextView tvStatus, tvLog;
    private Button btnTransmit;
    private int count = 0;

    private static final String[] TRANSMISSIONS = {
            "📡 Signal capté depuis Andromède...",
            "🌠 Météorite à 3.2 unités astronomiques",
            "🛸 Contact établi avec la base orbitale",
            "🔭 Exoplanète candidate identifiée",
            "⚠️ Anomalie gravitationnelle détectée !",
            "🌌 Nébuleuse cartographiée avec succès"
    };

    public FragmentOne() {
        super(R.layout.fragment_one);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        tvStatus    = view.findViewById(R.id.tvMissionStatus);
        tvLog       = view.findViewById(R.id.tvLifecycleLog);
        btnTransmit = view.findViewById(R.id.btnTransmit);

        btnTransmit.setOnClickListener(v -> {
            tvStatus.setText(TRANSMISSIONS[count % TRANSMISSIONS.length]);
            tvStatus.setTextColor(getResources().getColor(R.color.text_primary, null));
            count++;
        });

        appendLog("→ onViewCreated()");
    }

    @Override
    public void onResume() {
        super.onResume();
        appendLog("→ onResume()");
        android.util.Log.d("FragmentOne", "onResume()");
    }

    @Override
    public void onPause() {
        super.onPause();
        appendLog("→ onPause()");
        android.util.Log.d("FragmentOne", "onPause()");
    }

    private void appendLog(String event) {
        if (tvLog != null) {
            String current = tvLog.getText().toString();
            tvLog.setText(current + "\n" + event);
        }
    }
}