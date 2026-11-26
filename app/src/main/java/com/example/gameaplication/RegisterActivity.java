package com.example.gameaplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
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
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Timer;

public class  RegisterActivity extends AppCompatActivity implements View.OnClickListener{
    FirebaseAuth firebaseAuth;// שומר במאגר הנתונים את המשתמש לפי דואר וסיסמא
    Button btnRegister,btnCancel;// כפתור ששומר את הנתונים ומכניס לאפליקציה , כפתור שמוציא את המשתמש מהמסך הנתון וחוזר למסך הקודם
    EditText etUser,etEmail,etPassword;// תיבות טקסט שאותם צריך המשתמש למלא ( שם משתמש, אימייל, וסיסמא)
    TextView lText1,lText2;// כותרות במסך הנתון
    //LinearLayout linearLayout2;
    FirebaseDatabase firebaseDatabase;// מאגר נתונים שבו נשמרים הנתונים של המשתמש
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        firebaseAuth=FirebaseAuth.getInstance();
        firebaseDatabase=FirebaseDatabase.getInstance();
        btnRegister=findViewById(R.id.rRegister);
        btnCancel=findViewById(R.id.rCancel);
        lText1=findViewById(R.id.lText1);
        lText2=findViewById(R.id.lText2);
        etUser=findViewById(R.id.RName);
        etEmail=findViewById(R.id.REmail);
        etPassword=findViewById(R.id.RPassword);
        //linearLayout2=findViewById(R.id.rBackground1);
        btnRegister.setOnClickListener(this);
        btnCancel.setOnClickListener(this);


    }

    // פונקציה שלאחר מילוי הפרטים יוצרת משתמש חדש ב firebase
    // ומכניסה לאחר מכן את המשתמש לאפליקציה
    public void register(String email, String password){
        Intent intent=new Intent(this, PlayScreenActivity.class);
        firebaseAuth.createUserWithEmailAndPassword(email,password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){
                            Toast.makeText(RegisterActivity.this,"success",Toast.LENGTH_LONG).show();
                            String uid=firebaseAuth.getCurrentUser().getUid();
                            String userName=etUser.getText().toString();
                            CreateUser(uid,userName,email);
                            startActivity(intent);
                            //finish();
                        }
                        else{
                            Toast.makeText(RegisterActivity.this,"error",Toast.LENGTH_LONG).show();
                        }}
                });

    }
    // פונקציה שמפעילה את כל הכפתורים
    @Override
    public void onClick(View v) {
      if (btnRegister==v){
          String email=etEmail.getText().toString();
          String password=etPassword.getText().toString();
          if (password.length()<6){
              Toast.makeText(RegisterActivity.this,"password is no long enough",Toast.LENGTH_LONG).show();
          }
          register(email,password);
      }
      else if (btnCancel==v){
          Intent intent=new Intent(this, IdentificationActivity.class);
          startActivity(intent);
      }
    }

    // פונקציה שיוצרת משתמש חדש ב firebase
    public void CreateUser(String uid,String userName,String email){
        DatabaseReference databaseReference = firebaseDatabase.getReference("users");
        int initialCoins = 0;
        String timer="00:00:00";
        User user = new User(userName,email,uid,initialCoins,timer);
        databaseReference.child(uid).setValue(user);

    }
}