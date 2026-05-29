package com.example.a25_05_2026_firstapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.LinearLayoutCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayoutCompat linearLayoutCompat;
    TextView welcomeTextView;
    TextView displayStudentNameTextView;
    EditText usernameEditText;
    EditText passwordEditText;
    Button btnSubmit;

    @SuppressLint("ResourceAsColor")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        linearLayoutCompat = new
                LinearLayoutCompat(this);

        LinearLayoutCompat.LayoutParams layoutParamsForContainer = new
                LinearLayoutCompat.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        );

        linearLayoutCompat.setLayoutParams(layoutParamsForContainer);
        linearLayoutCompat.setOrientation(LinearLayoutCompat.VERTICAL);
        linearLayoutCompat.setPadding(20, 20, 20, 20);
        linearLayoutCompat.setGravity(Gravity.CENTER_HORIZONTAL | Gravity.CENTER_VERTICAL);

        LinearLayoutCompat.LayoutParams layoutParamsForViews = new
                LinearLayoutCompat.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );

        welcomeTextView = new TextView(this);
        welcomeTextView.setText("Welcome To Android!");
        welcomeTextView.setTextSize(20.0f);
        welcomeTextView.setLayoutParams(layoutParamsForViews);

        linearLayoutCompat.addView(welcomeTextView);

        displayStudentNameTextView = new TextView(this);
        displayStudentNameTextView.setLayoutParams(layoutParamsForViews);
        displayStudentNameTextView.setTextSize(20.0f);
        displayStudentNameTextView.setText("Welcome To Bitcode!");
        displayStudentNameTextView.setTextColor(R.color.black);

        linearLayoutCompat.addView(displayStudentNameTextView);

        usernameEditText = new EditText(this);
        usernameEditText.setLayoutParams(layoutParamsForViews);
        usernameEditText.setHint("Enter username ");
        usernameEditText.setTextColor(R.color.black);

        linearLayoutCompat.addView(usernameEditText);

        passwordEditText = new EditText(this);
        passwordEditText.setTextColor(R.color.black);
        passwordEditText.setHint("Enter password");
        passwordEditText.setLayoutParams(layoutParamsForViews);

        linearLayoutCompat.addView(passwordEditText);

        btnSubmit = new Button(this);
        btnSubmit.setText("Submit");
        btnSubmit.setTextColor(R.color.black);
        btnSubmit.setLayoutParams(layoutParamsForViews);

        linearLayoutCompat.addView(btnSubmit);

        MyBtnClickListener myBtnClickListener = new MyBtnClickListener();

        //way 1 -- attaching listener
        btnSubmit.setOnClickListener(myBtnClickListener);
        setContentView(linearLayoutCompat);
    }

    //way 1 -- of attaching listener
    class MyBtnClickListener implements View.OnClickListener {
        @Override
        public void onClick(View view) {
            if (usernameEditText.getText().toString().equals("Aishwarya") &&
                    (passwordEditText.getText().toString().equals("Aishwarya@1234"))) {
                displayStudentNameTextView.setText("Welcome " +
                        usernameEditText.getText().toString());

                Toast.makeText(MainActivity.this,
                                "Login Success!",
                                Toast.LENGTH_LONG)
                        .show();
            } else {
                Toast.makeText(MainActivity.this, "Login Unsuccessful!",
                                Toast.LENGTH_SHORT)
                        .show();
            }
        }
    }
}