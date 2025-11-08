package com.example.assessmenttestresult;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String TAG = MainActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onBookAppointmentClicked(View view) {
        Log.d(TAG, "Book Appointment button clicked.");
        Toast.makeText(this, "Opening appointment booking screen...", Toast.LENGTH_SHORT).show();
    }

    public void onHomeClicked(View view) {
        Log.d(TAG, "Home button clicked.");
        Toast.makeText(this, "Going back to Home...", Toast.LENGTH_SHORT).show();
    }
}