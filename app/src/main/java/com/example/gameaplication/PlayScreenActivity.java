package com.example.gameaplication;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class PlayScreenActivity extends AppCompatActivity implements View.OnClickListener {

    TextView gText;// כותרת
    LinearLayout y;
    FirebaseAuth firebaseAuth;// שולף את הנתונים של המשתמש הנתון
    FirebaseDatabase firebaseDatabase;// מאגר הנתונים של המשתמש

    Button playButton,settingsButton,exit;// כפתור 1: בעת לחיצתו מעביר את המשתמש למסך הבא
    // כפתור 2: בעת לחיצתו פותח דיאלוג(מסך פנימי) ששם ניתן לשלוט במוזיקה (לכבות,להתדליק)
    // כפתור 3: בעת לחיצתו מנתק את המשתמש מחשבון הנתון ותוח דיאלוג ששם ניתן לבחור אם להתחבר מחדש או להירשם מחדש



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playscreen);

        firebaseAuth=FirebaseAuth.getInstance();
        firebaseDatabase=FirebaseDatabase.getInstance();
        gText=findViewById(R.id.gText);

        playButton = findViewById(R.id.playButton1);
        settingsButton=findViewById(R.id.settingsButton1);
        exit=findViewById(R.id.Exit);


        playButton.setOnClickListener(this);
        settingsButton.setOnClickListener(this);
        exit.setOnClickListener(this);




    }

    // פונקציה זו מייצרת דיאלוג חדש שבו ניתן לשלוט על המוזיקה (לכבות,להדליק)
    // ובכך מעדכנת את הפיצ'ר שאותו אנו רואים ואת הכפתורים
    //כלומר אם אנו לוחצים על להדליק הכפתור להדליק נעלם ומופיע כפתור לכבות וגם התמונה של הפיצ'ר משתנה כך שנוכל להבדיל
    private void showCustomDialog() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View dialogView= getLayoutInflater().inflate(R.layout.general_dialog_layout, null);
        TextView dText = dialogView.findViewById(R.id.dText);
        TextView dMusic = dialogView.findViewById(R.id.dMusic);
        ImageView dState = dialogView.findViewById(R.id.dState);
        Button on = dialogView.findViewById(R.id.dOn);
        Button off = dialogView.findViewById(R.id.dOff);

        boolean isSoundServiceRunning = SoundManager.getInstance().isSoundServiceRunning(PlayScreenActivity.this);

        if (isSoundServiceRunning) {
            on.setVisibility(View.GONE);
            dState.setImageDrawable(ContextCompat.getDrawable(PlayScreenActivity.this, R.drawable.sound2));
        } else {
            off.setVisibility(View.GONE);
            dState.setImageDrawable(ContextCompat.getDrawable(PlayScreenActivity.this, R.drawable.sound1));
        }


        on.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.getInstance().startSoundService(PlayScreenActivity.this);
                on.setVisibility(View.GONE);
                off.setVisibility(View.VISIBLE);
                //off.setEnabled(true);
                dState.setImageDrawable(ContextCompat.getDrawable(PlayScreenActivity.this, R.drawable.sound2));
            }
        });

        off.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.getInstance().stopSoundService(PlayScreenActivity.this);
                off.setVisibility(View.GONE);
                on.setVisibility(View.VISIBLE);
                //on.setEnabled(true);
                dState.setImageDrawable(ContextCompat.getDrawable(PlayScreenActivity.this, R.drawable.sound1));
            }
        });

        bottomSheetDialog.setContentView(dialogView);

        bottomSheetDialog.show();
    }

    // פונקציה זו מייצרת דיאלוג חדש שמופיע כאשר לוחצים על פיצ'ר יציאה שבעצם בעת לחיצתו מנתק את המשתמש מהחשבון הנתון
    // בדיאלוג זה המשתמש יכול לבחור אם הוא רוצה להתחבר מחדש או להירשם
    // ולפי בחירתו הוא מועבר או לדף הרשמה או להתחברות
    private void showCustomDialog2() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.identification_dialog_layout, null);

        TextView Text1 = dialogView.findViewById(R.id.Text1);
        TextView Text2 = dialogView.findViewById(R.id.Text2);
        Button Register = dialogView.findViewById(R.id.R1);
        Button Login = dialogView.findViewById(R.id.R2);

        LinearLayout linear1 = dialogView.findViewById(R.id.y1);
        LinearLayout linear2 = dialogView.findViewById(R.id.y2);
        LinearLayout linear3 = dialogView.findViewById(R.id.y3);

        firebaseAuth.signOut();
        Login.setText("Login");

        builder.setView(dialogView);
        AlertDialog dialog = builder.create();


        Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PlayScreenActivity.this, RegisterActivity.class);
                startActivity(intent);
                dialog.dismiss();
            }
        });
        Login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PlayScreenActivity.this, LoginActivity.class);
                startActivity(intent);
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    // פונקציה שמפעילה את כל הכפתורים
    @Override
    public void onClick(View v) {
        if (playButton==v){
            Intent intent= new Intent(this, CategoryActivity.class);
            startActivity(intent);
        }
        if (exit==v){
            showCustomDialog2();
        }
        if(settingsButton==v){
            showCustomDialog();
        }

    }
}