package com.example.gameaplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener {

    FirebaseAuth firebaseAuth;// מכניס את המשתמש אם הנתונים שניתנו קיימים

    FirebaseDatabase firebaseDatabase;// מאגר נתונים שבו נשמרים הנתונים של המשתמש
    TextView lText;// כותרת של המסך הנתון
    EditText lEmail,lPassword;// תיבות טקסט שאותם ממלא משתמש בפרטים (אימייל, סיסמא)
    Button lCancel,lLogin;// כפתור שמחזיר את המשתמש למסך הקודם, כפתור שמכניס את המשתמש לאפליקציה



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        firebaseAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();
        lText = findViewById(R.id.lText);
        lEmail = findViewById(R.id.lEmail);
        lPassword = findViewById(R.id.lPassword);
        lCancel = findViewById(R.id.lCancel1);
        lLogin = findViewById(R.id.lLogin1);
        lCancel.setOnClickListener(this);
        lLogin.setOnClickListener(this);

    }

    // פונקציה המכניסה את המשתמש לעמוד הקיים שלו לפי הנתונים שקיבלה
    public void login(String email, String password){
        Intent intent = new Intent(this, PlayScreenActivity.class);
        firebaseAuth.signInWithEmailAndPassword(email,password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){
                            Toast.makeText(LoginActivity.this,"success",Toast.LENGTH_LONG).show();
                            startActivity(intent);
                            //finish();
                        }
                        else{
                            Toast.makeText(LoginActivity.this,"error",Toast.LENGTH_LONG).show();
                        }}
                });

    }
    // פונקציה שמפעילה את כל הכפתורים
    @Override
    public void onClick(View v) {
        if (lLogin==v){
            String email=lEmail.getText().toString();
            String password=lPassword.getText().toString();
            login(email,password);
        }
        else if (lCancel==v){
            Intent intent=new Intent(this, IdentificationActivity.class);
            startActivity(intent);
        }
    }
}