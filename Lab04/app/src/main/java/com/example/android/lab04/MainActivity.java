
package com.example.android.lab04;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickShowAlert(View view) {

        AlertDialog.Builder myAlertBuilder =
                new AlertDialog.Builder(this);

        myAlertBuilder.setTitle(R.string.alert_title);

        myAlertBuilder.setMessage(R.string.alert_message);

        myAlertBuilder.setPositiveButton(R.string.ok,
                (dialog, which) -> {
                    Toast.makeText(this,
                            R.string.pressed_ok,
                            Toast.LENGTH_SHORT).show();
                });

        myAlertBuilder.setNegativeButton(R.string.cancel,
                (dialog, which) -> {
                    Toast.makeText(this,
                            R.string.pressed_cancel,
                            Toast.LENGTH_SHORT).show();
                });

        myAlertBuilder.show();
    }

    public void showFoodOrder(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, OrderActivity.class);
        startActivity(intent);
    }

    public void openDessertActivity(View view) {
        Intent intent = new Intent(this, DessertActivity.class);
        startActivity(intent);
    }
}
