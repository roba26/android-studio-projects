
package com.example.android.lab04;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    private static final String TAG_ACTIVITY = "OrderActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);
    }

    public void displayToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }


    public void onRadioButtonClicked(View view) {

        int id = view.getId();

        if (id == R.id.sameday) {

            displayToast(getString(R.string.chosen)
                    + getString(R.string.same_day_messenger_service));

        } else if (id == R.id.nextday) {

            displayToast(getString(R.string.chosen)
                    + getString(R.string.next_day_ground_delivery));

        } else if (id == R.id.pickup) {

            displayToast(getString(R.string.chosen)
                    + getString(R.string.pick_up));

        } else {

            displayToast(getString(R.string.nothing_clicked));
        }
    }

}
