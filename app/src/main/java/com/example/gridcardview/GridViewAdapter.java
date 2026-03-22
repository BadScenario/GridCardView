package com.example.gridcardview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class GridViewAdapter extends BaseAdapter {

    private List<WebModel> list;
    private Context context;
    private LayoutInflater layoutInflater;

    public GridViewAdapter(List<WebModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (layoutInflater == null) {
            layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        }

        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.view_item, null);
        }

        ImageView image = convertView.findViewById(R.id.webImageIV);
        TextView text = convertView.findViewById(R.id.nameWebTV);

        image.setImageResource(list.get(position).getImage());
        text.setText(list.get(position).getName());

        return convertView;
    }
}
