package com.example.fragments_lab;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentTwo extends Fragment {

    private TextView tvPercent, tvStatus;
    private SeekBar seekPower;
    private int power = 0;
    private static final String KEY_POWER = "engine_power";

    public FragmentTwo() {
        super(R.layout.fragment_two);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        tvPercent = view.findViewById(R.id.tvPowerPercent);
        tvStatus  = view.findViewById(R.id.tvEngineStatus);
        seekPower = view.findViewById(R.id.seekPower);

        if (savedInstanceState != null) {
            power = savedInstanceState.getInt(KEY_POWER, 0);
            seekPower.setProgress(power);
            updateUI(power);
        }

        seekPower.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                power = p;
                updateUI(p);
            }
            @Override public void onStartTrackingTouch(SeekBar s) {}
            @Override public void onStopTrackingTouch(SeekBar s) {}
        });
    }

    private void updateUI(int p) {
        tvPercent.setText(p + "%");

        String status;
        if      (p == 0)   status = "Moteur en veille";
        else if (p < 25)   status = "🔵 Démarrage en cours...";
        else if (p < 50)   status = "🟢 Croisière sub-orbitale";
        else if (p < 75)   status = "🟡 Propulsion interplanétaire";
        else if (p < 100)  status = "🟠 Vitesse hypersonique !";
        else               status = "🔴 PLEINE PUISSANCE COSMOS !";

        tvStatus.setText(status);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_POWER, power);
    }
}