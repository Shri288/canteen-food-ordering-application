package com.example.madpro;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Menu extends Activity implements MenuAdapter.OnQuantityChangeListener {
    private ListView menuListView;
    private TextView selectedItemsText, totalPriceText;
    private Button payButton;
    private ArrayList<MenuItem> menuList;
    private MenuAdapter menuAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        menuListView = (ListView) findViewById(R.id.menuListView);
        selectedItemsText = (TextView) findViewById(R.id.selectedItemsText);
        totalPriceText = (TextView) findViewById(R.id.totalPrice);
        payButton = (Button) findViewById(R.id.payButton);

        // Creating menu items list
        menuList = new ArrayList<MenuItem>();
        menuList.add(new MenuItem("Chicken Fried Rice", 80));
        menuList.add(new MenuItem("Veg Fried Rice", 70));
        menuList.add(new MenuItem("Egg Fried Rice", 75));
        menuList.add(new MenuItem("Chicken Noodles", 90));
        menuList.add(new MenuItem("Veg Noodles", 80));
        menuList.add(new MenuItem("Chapati", 30));
        menuList.add(new MenuItem("Paratha", 40));
        menuList.add(new MenuItem("Coffee", 20));
        menuList.add(new MenuItem("Tea", 15));
        menuList.add(new MenuItem("Podi Dosa", 50));
        menuList.add(new MenuItem("Keema Dosa", 90));

        // Set adapter
        menuAdapter = new MenuAdapter(this, menuList, this);
        menuListView.setAdapter(menuAdapter);

        // Pay button click listener
        payButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Menu.this, Payment.class);

                // Convert selected items to a HashMap for Payment activity
                HashMap<String, Integer> cart = new HashMap<String, Integer>();
                int totalPrice = 0;

                for (MenuItem item : menuList) {
                    if (item.getQuantity() > 0) {
                        cart.put(item.getName(), item.getQuantity());
                        totalPrice += item.getTotalPrice();
                    }
                }

                if (cart.isEmpty()) {
                    selectedItemsText.setText("Cart is empty! Add items before proceeding.");
                    return; // Stop the function if cart is empty
                }

                // Pass cart and total price to Payment activity using Bundle
                Bundle extras = new Bundle();
                for (Map.Entry<String, Integer> entry : cart.entrySet()) {
                    extras.putInt(entry.getKey(), entry.getValue());
                }
                intent.putExtras(extras);
                intent.putExtra("totalPrice", totalPrice);

                startActivity(intent);
            }
        });
    }

    @Override
    public void onQuantityChanged() {
        updateCart();
    }

    private void updateCart() {
        StringBuilder cartDetails = new StringBuilder();
        int totalPrice = 0;

        for (MenuItem item : menuList) {
            if (item.getQuantity() > 0) {
                cartDetails.append(item.getName()).append(" x").append(item.getQuantity())
                        .append(" - ₹").append(item.getTotalPrice()).append("\n");
                totalPrice += item.getTotalPrice();
            }
        }

        selectedItemsText.setText(cartDetails.toString().trim());
        totalPriceText.setText("Total: ₹" + totalPrice);
    }
}
