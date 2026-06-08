package com.example.chimatcha;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BranchDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branch_detail);

        String name = getIntent().getStringExtra("branch_name");
        String address = getIntent().getStringExtra("branch_address");
        int imageRes = getIntent().getIntExtra("branch_image", 0);

        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvAddress = findViewById(R.id.tv_detail_address);
        ImageView ivDetail = findViewById(R.id.iv_branch_detail);
        ImageView ivPhoto = findViewById(R.id.iv_branch_photo);

        if (name != null) tvName.setText(name);
        if (address != null) tvAddress.setText(address);
        if (imageRes != 0) {
            ivDetail.setImageResource(imageRes);
            ivPhoto.setImageResource(imageRes);
        }
    }
}
