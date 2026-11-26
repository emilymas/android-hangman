package com.example.gameaplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

LinearLayout linearLayout2;// תמונת איש תלוי
TextView Abc1,Abc2,Abc3,Word,Text;//בניית מסך הנתון
Button Skip;// כפתור שמעביר אותנו למסך הבא
FirebaseAuth firebaseAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        linearLayout2=findViewById(R.id.Background2);
        Text=findViewById(R.id.eText);
        Abc1=findViewById(R.id.Abc1);
        Abc2=findViewById(R.id.Abc2);
        Abc3=findViewById(R.id.Abc3);
        Word=findViewById(R.id.Word);
        Skip=findViewById(R.id.bSkip);

        firebaseAuth=FirebaseAuth.getInstance();

        Skip.setOnClickListener(this);

    }


// פונקציה שמפעילה את הכפתור
    @Override
    public void onClick(View v) {
        if (Skip==v){
            Intent intent=new Intent(this, IdentificationActivity.class);
            startActivity(intent);
        }

    }
}