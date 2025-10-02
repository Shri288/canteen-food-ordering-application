package com.example.madpro;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.BaseAdapter;
import java.util.ArrayList;

public class MenuAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<MenuItem> menuList;
    private OnQuantityChangeListener listener;

    public interface OnQuantityChangeListener {
        void onQuantityChanged();
    }

    public MenuAdapter(Context context, ArrayList<MenuItem> menuList, OnQuantityChangeListener listener) {
        this.context = context;
        this.menuList = (menuList != null) ? menuList : new ArrayList<MenuItem>(); // Prevent NullPointerException
        this.listener = listener;
    }

    @Override
    public int getCount() {
        return (menuList != null) ? menuList.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return (menuList != null && position < menuList.size()) ? menuList.get(position) : null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (menuList == null || position >= menuList.size()) {
            return convertView; // Prevent crash
        }

        final ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.menu_item, parent, false);
            holder = new ViewHolder();

            holder.itemName = (TextView) convertView.findViewById(R.id.itemName);
            holder.itemPrice = (TextView) convertView.findViewById(R.id.itemPrice);
            holder.itemQuantity = (TextView) convertView.findViewById(R.id.itemQuantity);
            holder.increaseButton = (Button) convertView.findViewById(R.id.increaseButton);
            holder.decreaseButton = (Button) convertView.findViewById(R.id.decreaseButton);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        final MenuItem menuItem = menuList.get(position);
        if (menuItem == null) {
            return convertView;
        }

        holder.itemName.setText(menuItem.getName());
        holder.itemPrice.setText("₹" + menuItem.getPrice());
        holder.itemQuantity.setText(String.valueOf(menuItem.getQuantity()));

        holder.increaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuItem.increaseQuantity();
                holder.itemQuantity.setText(String.valueOf(menuItem.getQuantity()));
                if (listener != null) {
                    listener.onQuantityChanged();
                }
            }
        });

        holder.decreaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuItem.decreaseQuantity();
                holder.itemQuantity.setText(String.valueOf(menuItem.getQuantity()));
                if (listener != null) {
                    listener.onQuantityChanged();
                }
            }
        });

        return convertView;
    }

    static class ViewHolder {
        TextView itemName, itemPrice, itemQuantity;
        Button increaseButton, decreaseButton;
    }
}
