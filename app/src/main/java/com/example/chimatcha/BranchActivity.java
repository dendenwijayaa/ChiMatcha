package com.example.chimatcha;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class BranchActivity extends AppCompatActivity {

    private RecyclerView rvBranches;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branch);

        sessionManager = new SessionManager(this);

        rvBranches = findViewById(R.id.rv_branches);
        rvBranches.setLayoutManager(new GridLayoutManager(this, 2));
        BranchAdapter adapter = new BranchAdapter(this, DataSource.getBranches());
        rvBranches.setAdapter(adapter);

        setupBottomNav();
    }

    private void setupBottomNav() {
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            overridePendingTransition(R.anim.slide_out_left, R.anim.slide_in_right);
            finish();
        });
        findViewById(R.id.nav_items).setOnClickListener(v -> {
            startActivity(new Intent(this, ItemActivity.class));
            overridePendingTransition(R.anim.slide_out_left, R.anim.slide_in_right);
            finish();
        });
        findViewById(R.id.nav_branch).setOnClickListener(v -> {
            // Already on branch
        });
        findViewById(R.id.nav_logout).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Log Out")
                    .setMessage("Are you sure you want to log out?")
                    .setPositiveButton("OK", (dialog, which) -> {
                        sessionManager.logout(this);
                        Intent intent = new Intent(this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}