package com.example.chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ItemActivity extends AppCompatActivity {

    private LinearLayout sidebarCategories;
    private RecyclerView rvItems;
    private ItemAdapter itemAdapter;
    private List<MatchaItem> allItems;
    private SessionManager sessionManager;
    private int selectedCategoryIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item);

        sessionManager = new SessionManager(this);
        allItems = DataSource.getAllItems();

        sidebarCategories = findViewById(R.id.sidebar_categories);
        rvItems = findViewById(R.id.rv_items);
        rvItems.setLayoutManager(new LinearLayoutManager(this));
        itemAdapter = new ItemAdapter(this, allItems);
        rvItems.setAdapter(itemAdapter);

        setupSidebar();
        setupBottomNav();
    }

    private void setupSidebar() {
        List<String> categories = DataSource.getCategories();
        sidebarCategories.removeAllViews();
        sidebarCategories.setGravity(android.view.Gravity.CENTER_VERTICAL);

        for (int i = 0; i < categories.size(); i++) {
            final int index = i;
            final String cat = categories.get(i);

            TextView tv = new TextView(this);
            tv.setText(cat);
            tv.setTextSize(13f);
            tv.setPadding(12, 16, 8, 16);
            tv.setGravity(android.view.Gravity.START);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            tv.setLayoutParams(params);

            if (i == selectedCategoryIndex) {
                tv.setTextColor(getResources().getColor(R.color.primary));
                tv.setTypeface(null, android.graphics.Typeface.BOLD);
            } else {
                tv.setTextColor(0xFF888888);
                tv.setTypeface(null, android.graphics.Typeface.NORMAL);
            }

            tv.setOnClickListener(v -> {
                selectedCategoryIndex = index;
                setupSidebar();
                filterItems(cat);
            });

            sidebarCategories.addView(tv);
        }
    }

    private void filterItems(String category) {
        if ("All".equals(category)) {
            itemAdapter.updateItems(allItems);
        } else {
            List<MatchaItem> filtered = new ArrayList<>();
            for (MatchaItem item : allItems) {
                if (item.getCategory().equals(category)) filtered.add(item);
            }
            itemAdapter.updateItems(filtered);
        }
    }

    private void setupBottomNav() {
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            overridePendingTransition(R.anim.slide_out_left, R.anim.slide_in_right);
            finish();
        });
        findViewById(R.id.nav_items).setOnClickListener(v -> {});
        findViewById(R.id.nav_branch).setOnClickListener(v -> {
            startActivity(new Intent(this, BranchActivity.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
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