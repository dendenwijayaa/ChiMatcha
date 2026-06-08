package com.example.chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private LinearLayout carouselDots, featuredRow;
    private TextView tvGreeting;
    private TabLayout tabLayout;
    private RecyclerView rvItems;
    private ItemAdapter itemAdapter;
    private SessionManager sessionManager;
    private Handler autoScrollHandler = new Handler();
    private int currentPage = 0;
    private List<MatchaItem> allItems;
    private List<Integer> carouselImages = new ArrayList<>(Arrays.asList(
            R.drawable.banner_1,
            R.drawable.banner_2,
            R.drawable.banner_3
    ));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        sessionManager = new SessionManager(this);

        tvGreeting = findViewById(R.id.tv_greeting);
        tvGreeting.setText(String.format("Welcome, %s!", sessionManager.getUsername()));

        // Carousel
        viewPager = findViewById(R.id.viewpager_carousel);
        carouselDots = findViewById(R.id.carousel_dots);
        CarouselAdapter carouselAdapter = new CarouselAdapter(this, carouselImages);
        viewPager.setAdapter(carouselAdapter);
        setupDots(carouselImages.size());

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentPage = position;
                updateDots(position);
            }
        });

        startAutoScroll();

        // Tabs
        tabLayout = findViewById(R.id.tab_layout);
        tabLayout.addTab(tabLayout.newTab().setText("Popular Now"));
        tabLayout.addTab(tabLayout.newTab().setText("Our Best Sellers"));
        tabLayout.addTab(tabLayout.newTab().setText("Categories"));

        // Featured horizontal row
        featuredRow = findViewById(R.id.featured_row);
        setupFeaturedRow();

        // RecyclerView
        rvItems = findViewById(R.id.rv_items);
        rvItems.setLayoutManager(new LinearLayoutManager(this));
        rvItems.setNestedScrollingEnabled(false);
        rvItems.setHasFixedSize(false);
        allItems = DataSource.getAllItems();
        itemAdapter = new ItemAdapter(this, allItems);
        rvItems.setAdapter(itemAdapter);

        // Search
        EditText etSearch = findViewById(R.id.et_search);
        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();
                if (query.isEmpty()) {
                    itemAdapter.updateItems(allItems);
                } else {
                    List<MatchaItem> filtered = new ArrayList<>();
                    for (MatchaItem item : allItems) {
                        if (item.getName().toLowerCase().contains(query)) {
                            filtered.add(item);
                        }
                    }
                    itemAdapter.updateItems(filtered);
                }
            }
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {}
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        setupBottomNav();
    }

    private void setupFeaturedRow() {
        List<MatchaItem> items = DataSource.getAllItems();
        featuredRow.removeAllViews();
        int sizePx = (int) (getResources().getDisplayMetrics().density * 160);

        int widthPx = (int) (getResources().getDisplayMetrics().density * 120);

        for (int i = 0; i < Math.min(items.size(), 5); i++) {
            MatchaItem item = items.get(i);

            FrameLayout card = new FrameLayout(this);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(widthPx, sizePx);
            cardParams.setMargins(0, 0, 60, 0);
            card.setLayoutParams(cardParams);

            android.graphics.drawable.GradientDrawable shape = new android.graphics.drawable.GradientDrawable();
            shape.setColor(0xFFB8D4A8);
            shape.setCornerRadius(24f * getResources().getDisplayMetrics().density);
            card.setBackground(shape);
            card.setClipToOutline(true);

            ImageView iv = new ImageView(this);
            iv.setLayoutParams(new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT));
            iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            iv.setPadding(0, 0, 0, 20);
            if (item.getImageResId() != 0) {
                iv.setImageResource(item.getImageResId());
            }
            card.addView(iv);

            android.widget.LinearLayout overlay = new android.widget.LinearLayout(this);
            FrameLayout.LayoutParams overlayParams = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT);
            overlayParams.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
            overlay.setLayoutParams(overlayParams);
            overlay.setPadding(8, 4, 8, 8);
            overlay.setBackgroundColor(0x00000000);

            TextView tvName = new TextView(this);
            tvName.setText(item.getName());
            tvName.setTextColor(0xFFFFFFFF);
            tvName.setTextSize(11f);
            tvName.setTypeface(null, android.graphics.Typeface.BOLD);
            tvName.setMaxLines(2);
            tvName.setGravity(Gravity.CENTER);
            tvName.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));

            overlay.addView(tvName);
            card.addView(overlay);
            featuredRow.addView(card);

            card.setOnClickListener(v -> {
                Intent intent = new Intent(this, ItemDetailActivity.class);
                intent.putExtra("item_name", item.getName());
                intent.putExtra("item_desc", item.getDescription());
                intent.putExtra("item_price", item.getPrice());
                intent.putExtra("item_rating", item.getRating());
                startActivity(intent);
            });
        }
    }

    private void setupDots(int count) {
        carouselDots.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView dot = new ImageView(this);
            dot.setImageResource(i == 0 ? R.drawable.dot_active : R.drawable.dot_inactive);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(6, 0, 6, 0);
            dot.setLayoutParams(params);
            carouselDots.addView(dot);
        }
    }

    private void updateDots(int activePos) {
        for (int i = 0; i < carouselDots.getChildCount(); i++) {
            ImageView dot = (ImageView) carouselDots.getChildAt(i);
            dot.setImageResource(i == activePos ? R.drawable.dot_active : R.drawable.dot_inactive);
        }
    }

    private void startAutoScroll() {
        autoScrollHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                int next = (currentPage + 1) % carouselImages.size();
                viewPager.setCurrentItem(next, true);
                autoScrollHandler.postDelayed(this, 3000);
            }
        }, 3000);
    }

    private void setupBottomNav() {
        findViewById(R.id.nav_home).setOnClickListener(v -> {});
        findViewById(R.id.nav_items).setOnClickListener(v -> {
            startActivity(new Intent(this, ItemActivity.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        autoScrollHandler.removeCallbacksAndMessages(null);
    }
}