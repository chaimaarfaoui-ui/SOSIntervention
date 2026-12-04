package tn.fsegt.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 1 - splash screen: tban 1.5 thenya w baad tet7all HomeActivity
 */
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // 2 - nestanew 1500 ms w baad nemchiw lil l accueil (HomeActivity)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, HomeActivity.class));
            finish(); // 3 - nsakrou l splash bech ma yarja3ch bel back
        }, 1500);
    }
}
