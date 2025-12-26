package com.android.support;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
class CustomAdapter extends ArrayAdapter<String> {
    private Context context;
    private List<String> list;
    private int resource;

    public CustomAdapter(Context context, int i, List<String> list) {
        super(context, i, list);
        this.context = context;
        this.list = list;
        this.resource = i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(this.resource, viewGroup, false);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(1, Color.parseColor("#FFFF82FF"));
        gradientDrawable.setColor(Color.parseColor("#FF292A2A"));
        viewGroup.setElevation(0.0f);
        viewGroup.setBackground(gradientDrawable);
        TextView textView = (TextView) view.findViewById(16908308);
        textView.setText(this.list.get(i));
        textView.setTextColor(Color.parseColor("#ffffffff"));
        textView.setGravity(19);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(40, this.context)));
        return view;
    }

    private int dp(int i, Context context) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }
}
