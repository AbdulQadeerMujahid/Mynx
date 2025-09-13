package com.netflixclone.Activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.hassaan.netflixclone.DatabaseHelper;
import com.hassaan.netflixclone.ForgetPassword;
import com.hassaan.netflixclone.R;
import com.hassaan.netflixclone.RegisterActivity;

public class loginActivity extends AppCompatActivity {
    DatabaseHelper myDb;
    EditText ed1 ;
    EditText ed2;
    Button btn;
    boolean login=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        ed1 = (EditText) findViewById(R.id.ed1);
        ed2 = (EditText) findViewById(R.id.ed2);
        btn = (Button) findViewById(R.id.btn);
        myDb = new DatabaseHelper(this);
    }
    public void main(View view) {

        final String username = ed1.getText().toString();
        final String password = ed2.getText().toString();

        Cursor resultSet = myDb.getData();
        boolean userExists = false;
        boolean passwordExists = false;

        while (resultSet.moveToNext()) {
            if (resultSet.getString(1).equals(username)) {
                userExists = true;
            }
            if (resultSet.getString(2).equals(password)) {
                passwordExists = true;
            }
        }

        if (userExists && passwordExists) {
            Toast.makeText(getApplicationContext(), "login successfull", Toast.LENGTH_LONG).show();
            login=true;
        }
        if(login){
            Intent intent = new Intent(this,MainActivity.class);
            startActivity(intent);
        }
    }
    public void register(View view){
        Intent intent = new Intent(this, RegisterActivity.class);
        startActivity(intent);

    }
    public void forgot(View view){
        Intent intent = new Intent(this, ForgetPassword.class);
        startActivity(intent);

    }
}