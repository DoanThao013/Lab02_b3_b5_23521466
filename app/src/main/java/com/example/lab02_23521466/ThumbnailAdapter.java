package com.example.lab02_23521466;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class ThumbnailAdapter extends ArrayAdapter<Thumbnail> {
    private Context context;
    private List<Thumbnail> thumbnails;

    public ThumbnailAdapter(Context context, List<Thumbnail> thumbnails) {
        super(context, 0, thumbnails);
        this.context = context;
        this.thumbnails = thumbnails;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // view hiển thị sau khi chọn
        if (convertView == null)
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_selected_thumbnail, parent, false);

        TextView tv = convertView.findViewById(R.id.tvSelectedThumb);
        tv.setText(thumbnails.get(position).getName());
        return convertView;
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        // view hiển thị trong dialog spinner
        if (convertView == null)
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_thumbnail, parent, false);

        ImageView img = convertView.findViewById(R.id.imgThumb);
        TextView tv = convertView.findViewById(R.id.tvThumbName);
        Thumbnail t = thumbnails.get(position);
        img.setImageResource(t.getResId());
        tv.setText(t.getName());
        return convertView;
    }
}
