
package com.example.android.lab04;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_MESSAGE =
            "com.example.android.lab04.extra.MESSAGE";

    private String mOrderMessage = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (getResources().getResourceEntryName(item.getItemId())) {

            case "action_order":
                Intent intent = new Intent(MainActivity.this, OrderActivity.class);
                intent.putExtra(EXTRA_MESSAGE, mOrderMessage);
                startActivity(intent);
                return true;

            case "action_status":
                displayToast(getString(R.string.action_status_message));
                return true;

            case "action_favorites":
                displayToast(getString(R.string.action_favorites_message));
                return true;

            case "action_contact":
                displayToast(getString(R.string.action_contact_message));
                return true;

            default:
                return super.onOptionsItemSelected(item);
        }
    }

    public void displayToast(String message) {
        Toast.makeText(getApplicationContext(), message,
                Toast.LENGTH_SHORT).show();
    }

    public void onClickShowAlert(View view) {
        AlertDialog.Builder myAlertBuilder = new AlertDialog.Builder(this);

        myAlertBuilder.setTitle(R.string.alert_title);
        myAlertBuilder.setMessage(R.string.alert_message);

        myAlertBuilder.setPositiveButton(R.string.ok,
                (dialog, which) -> displayToast(getString(R.string.pressed_ok)));

        myAlertBuilder.setNegativeButton(R.string.cancel,
                (dialog, which) -> displayToast(getString(R.string.pressed_cancel)));

        myAlertBuilder.show();
    }

    public void openDessertActivity(View view) {
        Intent intent = new Intent(this, DessertActivity.class);
        startActivity(intent);
    }
}
