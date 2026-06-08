package com.example.chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;
import java.util.List;

public class ItemDetailActivity extends AppCompatActivity {

    private TextView tvName, tvDesc, tvPriceBadge, tvCategory, btnBack;
    private RatingBar ratingBar;
    private EditText etQuantity, etNotes;
    private Button btnAdd, btnIncrease, btnDecrease;
    private LinearLayout btnHot, btnCool, btnFresh, btnOat, btnAlmond, btnSoy;
    private ImageView ivCover;
    private int itemImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail);

        String itemName = getIntent().getStringExtra("item_name");
        String itemDesc = getIntent().getStringExtra("item_desc");
        String itemPrice = getIntent().getStringExtra("item_price");
        itemImage = getIntent().getIntExtra("item_image", 0);
        float itemRating = getIntent().getFloatExtra("item_rating", 4.5f);

        tvName = findViewById(R.id.tv_item_name);
        tvDesc = findViewById(R.id.tv_item_desc);
        tvPriceBadge = findViewById(R.id.tv_price_badge);
        tvCategory = findViewById(R.id.tv_category);
        ratingBar = findViewById(R.id.rating_bar);
        etQuantity = findViewById(R.id.et_quantity);
        etNotes = findViewById(R.id.et_notes);
        btnBack = findViewById(R.id.btn_back);
        btnAdd = findViewById(R.id.btn_add);
        btnIncrease = findViewById(R.id.btn_increase);
        btnDecrease = findViewById(R.id.btn_decrease);
        btnHot = findViewById(R.id.btn_hot);
        btnCool = findViewById(R.id.btn_cool);
        btnFresh = findViewById(R.id.btn_fresh);
        btnOat = findViewById(R.id.btn_oat);
        btnAlmond = findViewById(R.id.btn_almond);
        btnSoy = findViewById(R.id.btn_soy);
        ivCover = findViewById(R.id.iv_cover);

        if (itemName != null) tvName.setText(itemName);
        if (itemDesc != null) tvDesc.setText(itemDesc);
        if (itemPrice != null) tvPriceBadge.setText(itemPrice);
        ratingBar.setRating(itemRating);
        etQuantity.setText("1");

        // Set cover image
        if (itemImage != 0) {
            ivCover.setImageResource(itemImage);
        } else {
            ivCover.setBackgroundColor(0xFF2D5A27);
        }

        // Preparation method clicks
        List<LinearLayout> prepBtns = Arrays.asList(btnHot, btnCool);
        for (LinearLayout btn : prepBtns) {
            btn.setOnClickListener(v -> {
                for (LinearLayout b : prepBtns) {
                    b.setBackgroundResource(R.drawable.bg_card);
                    ((TextView) b.getChildAt(1)).setTextColor(0xFF666666);
                }
                btn.setBackgroundResource(R.drawable.bg_selected_card);
                ((TextView) btn.getChildAt(1)).setTextColor(0xFFFFFFFF);
            });
        }

        List<LinearLayout> milkBtns = Arrays.asList(btnFresh, btnOat, btnAlmond, btnSoy);
        for (LinearLayout btn : milkBtns) {
            btn.setOnClickListener(v -> {
                for (LinearLayout b : milkBtns) {
                    b.setBackgroundResource(R.drawable.bg_card);
                    ((TextView) b.getChildAt(1)).setTextColor(0xFF666666);
                }
                btn.setBackgroundResource(R.drawable.bg_selected_card);
                ((TextView) btn.getChildAt(1)).setTextColor(0xFFFFFFFF);
            });
        }

        btnIncrease.setOnClickListener(v -> {
            int qty = Integer.parseInt(etQuantity.getText().toString());
            etQuantity.setText(String.valueOf(qty + 1));
        });

        btnDecrease.setOnClickListener(v -> {
            int qty = Integer.parseInt(etQuantity.getText().toString());
            if (qty > 1) etQuantity.setText(String.valueOf(qty - 1));
        });

        btnBack.setOnClickListener(v -> {
            finish();
            overridePendingTransition(R.anim.slide_out_left, R.anim.slide_in_right);
        });

        btnAdd.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) btnAdd.setAlpha(0.8f);
            else if (event.getAction() == MotionEvent.ACTION_UP) btnAdd.setAlpha(1.0f);
            return false;
        });

        btnAdd.setOnClickListener(v -> validateAndOrder());
    }

    private void validateAndOrder() {
        String qtyStr = etQuantity.getText().toString().trim();
        if (qtyStr.isEmpty() || Integer.parseInt(qtyStr) <= 0) {
            Toast.makeText(this, "Quantity must be filled and not 0", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, CheckoutActivity.class);
        intent.putExtra("item_name", tvName.getText().toString());
        intent.putExtra("item_price", tvPriceBadge.getText().toString());
        intent.putExtra("item_image", itemImage);
        intent.putExtra("quantity", Integer.parseInt(etQuantity.getText().toString()));
        intent.putExtra("ice_level", "Normal Ice");
        intent.putExtra("sweet_level", "75% Sugar");
        startActivity(intent);
    }
}