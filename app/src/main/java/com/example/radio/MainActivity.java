package com.example.radio;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }
    public void rb(View view){
        RadioButton rb_member= findViewById(R.id.rd);
        RadioButton rb_nonmember= findViewById(R.id.rdnomember);
        RadioButton rb_non= findViewById(R.id.rdnon);
        if(rb_member.isChecked()){
            Toast.makeText(this, "anda memilih member",Toast.LENGTH_LONG).show();
        } else if (rb_nonmember.isChecked()) {
            Toast.makeText(this,"anda memilih non member",Toast.LENGTH_LONG).show();
        }else {
            Toast.makeText(this,"anda pemilik",Toast.LENGTH_LONG).show();
        }
    }
}