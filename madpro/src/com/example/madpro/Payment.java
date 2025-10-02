package com.example.madpro;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashMap;

public class Payment extends Activity {
    private ListView orderListView;
    private TextView totalPriceText;
    private Button confirmPaymentButton;
    private ImageView qrImage;
    private ArrayList<String> orderList;
    private int totalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        orderListView = (ListView) findViewById(R.id.orderListView);
        totalPriceText = (TextView) findViewById(R.id.totalPriceText);
        confirmPaymentButton = (Button) findViewById(R.id.confirmPaymentButton);
        qrImage = (ImageView) findViewById(R.id.qrImage);

        // Get Cart Data
        Intent intent = getIntent();
        @SuppressWarnings("unchecked")
        HashMap<String, Integer> cart = (HashMap<String, Integer>) intent.getSerializableExtra("cart");
        if (cart == null) {
            cart = new HashMap<String, Integer>();
        }
        totalPrice = intent.getIntExtra("totalPrice", 0);

        // Convert cart to list
        orderList = new ArrayList<String>();
        for (String item : cart.keySet()) {
            orderList.add(item + " x " + cart.get(item));
        }

        // Show items in ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, orderList);
        orderListView.setAdapter(adapter);

        // Show total price
        totalPriceText.setText("Total: ₹" + totalPrice);

        // Confirm Payment Button Click
        confirmPaymentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (totalPrice <= 0) {
                    Toast.makeText(Payment.this, "Cart is empty! Add items before payment.", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent confirmationIntent = new Intent(Payment.this, Confirmation.class);
                confirmationIntent.putExtra("totalPrice", totalPrice);
                startActivity(confirmationIntent);
                finish();
            }
        });

        // QR Image Click - Open Google Pay with UPI Payment
        qrImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (totalPrice <= 0) {
                    Toast.makeText(Payment.this, "Cannot proceed with ₹0 payment.", Toast.LENGTH_SHORT).show();
                    return;
                }

                String upiUri = "upi://pay?pa=shrimithaa@upi&pn=YourName&mc=0000&tid=123456&tr=789101112" +
                        "&tn=Payment%20for%20Food%20Order&am=" + totalPrice + "&cu=INR";

                Intent payIntent = new Intent(Intent.ACTION_VIEW);
                payIntent.setData(Uri.parse(upiUri));

                try {
                    startActivity(payIntent);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(Payment.this, "Google Pay not installed!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
