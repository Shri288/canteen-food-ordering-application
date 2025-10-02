package com.example.madpro;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.BaseAdapter;

import java.util.ArrayList;

public class PaymentAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<String> orderList;

    public PaymentAdapter(Context context, ArrayList<String> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @Override
    public int getCount() {
        return orderList.size();
    }

    @Override
    public Object getItem(int position) {
        return orderList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.paymentitem, parent, false);
        }

        TextView orderDetails = (TextView) convertView.findViewById(R.layout.food_item);
        orderDetails.setText(orderList.get(position));

        return convertView;
    }
}
