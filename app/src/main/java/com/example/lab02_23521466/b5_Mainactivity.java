package com.example.lab02_23521466;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.*;

public class b5_Mainactivity extends AppCompatActivity {

    EditText etName;
    Spinner spThumbnail;
    CheckBox chkPromotion;
    Button btnAdd;
    GridView gvDish;

    ArrayList<Dish> dishes;
    ArrayList<Thumbnail> thumbnails;
    DishAdapter dishAdapter;
    ThumbnailAdapter thumbnailAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.b5_activity_main);

        etName = findViewById(R.id.etName);
        spThumbnail = findViewById(R.id.spThumbnail);
        chkPromotion = findViewById(R.id.chkPromotion);
        btnAdd = findViewById(R.id.btnAdd);
        gvDish = findViewById(R.id.gvDish);

        // Dữ liệu mẫu thumbnail
        thumbnails = new ArrayList<>();
        thumbnails.add(new Thumbnail("Thumbnail 1", R.drawable.first_thumbnail));
        thumbnails.add(new Thumbnail("Thumbnail 2", R.drawable.second_thumbnail));
        thumbnails.add(new Thumbnail("Thumbnail 3", R.drawable.third_thumbnail));
        thumbnails.add(new Thumbnail("Thumbnail 4", R.drawable.fourth_thumbnail));

        thumbnailAdapter = new ThumbnailAdapter(this, thumbnails);
        spThumbnail.setAdapter(thumbnailAdapter);

        dishes = new ArrayList<>();
        dishAdapter = new DishAdapter(this, dishes);
        gvDish.setAdapter(dishAdapter);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            Thumbnail selected = (Thumbnail) spThumbnail.getSelectedItem();
            boolean promo = chkPromotion.isChecked();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter name!", Toast.LENGTH_SHORT).show();
                return;
            }

            dishes.add(new Dish(name, selected.getResId(), promo));
            dishAdapter.notifyDataSetChanged();

            etName.setText("");
            chkPromotion.setChecked(false);
            spThumbnail.setSelection(0);

            Toast.makeText(this, "Added successfully", Toast.LENGTH_SHORT).show();
        });
    }
}
