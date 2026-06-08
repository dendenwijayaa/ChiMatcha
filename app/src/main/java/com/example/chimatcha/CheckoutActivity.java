package com.example.chimatcha;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class CheckoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        String itemName = getIntent().getStringExtra("item_name");
        String itemPrice = getIntent().getStringExtra("item_price");
        int itemImage = getIntent().getIntExtra("item_image", 0);
        int quantity = getIntent().getIntExtra("quantity", 1);
        String iceLevel = getIntent().getStringExtra("ice_level");
        String sweetLevel = getIntent().getStringExtra("sweet_level");

        TextView tvName = findViewById(R.id.tv_item_name);
        TextView tvPrice = findViewById(R.id.tv_item_price);
        TextView tvOptions = findViewById(R.id.tv_item_options);
        TextView tvQty = findViewById(R.id.tv_quantity);
        ImageView ivItem = findViewById(R.id.iv_item);
        TextView tvSubtotal = findViewById(R.id.tv_subtotal);
        TextView tvTax = findViewById(R.id.tv_tax);
        TextView tvTotal = findViewById(R.id.tv_total);

        if (itemName != null) tvName.setText(itemName);
        if (itemPrice != null) tvPrice.setText(itemPrice);
        if (itemImage != 0) ivItem.setImageResource(itemImage);
        tvQty.setText("x" + quantity);
        tvOptions.setText(iceLevel + " • " + sweetLevel);

        // Calculate price
        try {
            String priceStr = itemPrice.replace("Rp. ", "").replace(".", "");
            int price = Integer.parseInt(priceStr) * quantity;
            int tax = (int)(price * 0.1);
            int total = price + tax;

            tvSubtotal.setText("Rp. " + String.format("%,d", price).replace(",", "."));
            tvTax.setText("Rp. " + String.format("%,d", tax).replace(",", "."));
            tvTotal.setText("Rp. " + String.format("%,d", total).replace(",", "."));
        } catch (Exception e) {
            tvSubtotal.setText(itemPrice);
            tvTax.setText("Rp. 0");
            tvTotal.setText(itemPrice);
        }

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        findViewById(R.id.btn_place_order).setOnClickListener(v -> {
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Order Confirmed! 🎉")
                    .setMessage("Your order has been placed successfully!\nA confirmation has been sent to your email.")
                    .setPositiveButton("OK", (dialog, which) -> {
                        finish();
                    })
                    .setCancelable(false)
                    .show();
        });
    }
}