package com.example.gameaplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;

public class IdentificationActivity extends AppCompatActivity implements View.OnClickListener {

    TextView Text1,Text2,Text3;// כותרות המסך
    Button Register,Login;// כפתור מעביר את המשתמש למסך הרשמה, כפתור מעביר את המשתמש למסך התחברות
    FirebaseAuth firebaseAuth;// שולף את המשתמש הנתון
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_identification);

        Text1=findViewById(R.id.eText);
        Text2=findViewById(R.id.eText1);
        Text3=findViewById(R.id.eText2);
        Register=findViewById(R.id.bRegister);
        Login=findViewById(R.id.bLogin);
        firebaseAuth=FirebaseAuth.getInstance();
        Register.setOnClickListener(this);
        Login.setOnClickListener(this);
        OnIntent();
    }

    // הפונקציה בודקת האם המשתמש כבר מחובר לעמוד כלשהוא
    //   אם כן היא משנה את הטקסט של הכפתור ההתחברות להתנתקות
    @Override
    protected void onResume(){
        super.onResume();
        if (firebaseAuth.getCurrentUser() != null) {
            Login.setText("Logout");
            //tv.setText("welcome:" + firebaseAuth.getCurrentUser().getEmail());
        } else {
            Login.setText("Login");
        }
    }

    // הפונקציה מעבירה את המשתמש אם הוא כבר מחובר לעמוד כלשהוא למסך הבא ובעצם מדלגת על מסך זה
    public void OnIntent(){
        if(firebaseAuth.getCurrentUser()!=null){
            Intent intent=new Intent(this, PlayScreenActivity.class);
            startActivity(intent);
        }
    }

    // פונקציה שמפעילה את כל הכפתורים
    @Override
    public void onClick(View v) {
        if (Register==v){
            Intent intent=new Intent(this,RegisterActivity.class);
            startActivity(intent);
        }
        else if (Login == v) {
            if (firebaseAuth.getCurrentUser() == null) {
                Intent intent = new Intent(this, LoginActivity.class);
                startActivity(intent);
            } else {
                firebaseAuth.signOut();
                Login.setText("Login");

            }
        }


    }
}