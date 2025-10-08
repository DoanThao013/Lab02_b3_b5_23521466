package com.example.lab02_23521466;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class DishAdapter extends ArrayAdapter<Dish> {
    private Context context;
    private List<Dish> dishes;

    public DishAdapter(Context context, List<Dish> dishes) {
        super(context, 0, dishes);
        this.context = context;
        this.dishes = dishes;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_dish, parent, false);

        Dish dish = dishes.get(position);
        ImageView img = convertView.findViewById(R.id.imgDish);
        TextView tv = convertView.findViewById(R.id.tvDishName);
        ImageView star = convertView.findViewById(R.id.imgStar);

        img.setImageResource(dish.getThumbnail());
        tv.setText(dish.getName());
        star.setVisibility(dish.isPromotion() ? View.VISIBLE : View.GONE);

        return convertView;
    }
}
