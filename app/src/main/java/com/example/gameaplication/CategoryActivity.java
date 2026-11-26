package com.example.gameaplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class CategoryActivity extends AppCompatActivity implements View.OnClickListener {


    LinearLayout  b2, b3,b4;// התאמות ויזואליות
    TextView hang, dHang, category;// כותרות
    Button settings, record;// כפתור 1: פותח דיאלוג הגדרות שבו ניתן לשלוט בהגדרות
    // כפתור 2: מציג את השיא של המשתמש

    // כפתורים אלו הם הקטגוריות של המשחק כלומר המשתמש יכול לבחור מאיזו קטגוריה הוא מעוניין לנחש את המילים
    // ולפי בחירת המשתמש בקטגוריה ממסך זה המשתמש מועבר לדף המשחק עם אותה קטגוריה של מילים
    Button food,animals, clothes, countries,jobs,nature;
    FirebaseAuth firebaseAuth;// שליפת נתוני המשתמש הנתון
    FirebaseDatabase firebaseDatabase;// מאגר הנתונים של המשתמש

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        b2 = findViewById(R.id.B2);
        b3 = findViewById(R.id.B3);
        b4 = findViewById(R.id.B4);
        hang = findViewById(R.id.Hang);
        dHang = findViewById(R.id.dHang);
        category = findViewById(R.id.Category);
        settings = findViewById(R.id.settingsButton);
        record = findViewById(R.id.bRecord);
        food = findViewById(R.id.Food);
        animals = findViewById(R.id.Animals);
        clothes = findViewById(R.id.Clothes);
        countries = findViewById(R.id.Countries);
        jobs=findViewById(R.id.Jobs);
        nature=findViewById(R.id.Nature);

        food.setOnClickListener(this);
        countries.setOnClickListener(this);
        animals.setOnClickListener(this);
        clothes.setOnClickListener(this);
        jobs.setOnClickListener(this);
        nature.setOnClickListener(this);
        settings.setOnClickListener(this);


        firebaseAuth=FirebaseAuth.getInstance();
        firebaseDatabase=FirebaseDatabase.getInstance();


        String currentUserUid = firebaseAuth.getCurrentUser().getUid();
        updateUserTimerInFirebase(currentUserUid);
    }

    // פונקציה זו בודקת האם הזמן השיא של המשתמש הוא "00:00:00" כלומר אם המשתמש הוא משתמש חדש שעוד לא שיחק
    // אם הוא חדש אז הוא מעדכן את הטקסט של הכפתור כך שלא יהיה "00:00:00"
    // אם למשתמש יש כבר שיא אז הוא פשוט משאיר את השיא של המשתמש
    private void updateUserTimerInFirebase(String uid) {
        DatabaseReference databaseReference = firebaseDatabase.getReference("users").child(uid).child("timer");
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String existingTime = snapshot.getValue(String.class);
                    if (existingTime.equals("00:00:00")) {
                        record.setText("Your record is: ");
                    } else {
                        record.setText("Your record is: " + existingTime);
                    }
                }else {

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    // פונקציה זו מייצרת דיאלוג חדש שבו ניתן לשלוט על המוזיקה (לכבות,להדליק)
    // ובכך מעדכנת את הפיצ'ר שאותו אנו רואים ואת הכפתורים
    //כלומר אם אנו לוחצים על להדליק הכפתור להדליק נעלם ומופיע כפתור לכבות וגם התמונה של הפיצ'ר משתנה כך שנוכל להבדיל
    private void showCustomDialog1() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View dialogView= getLayoutInflater().inflate(R.layout.general_dialog_layout, null);
        TextView dText = dialogView.findViewById(R.id.dText);
        TextView dMusic = dialogView.findViewById(R.id.dMusic);
        ImageView dState = dialogView.findViewById(R.id.dState);
        Button on = dialogView.findViewById(R.id.dOn);
        Button off = dialogView.findViewById(R.id.dOff);

        boolean isSoundServiceRunning = SoundManager.getInstance().isSoundServiceRunning(CategoryActivity.this);

        if (isSoundServiceRunning) {
            on.setVisibility(View.GONE);
            dState.setImageDrawable(ContextCompat.getDrawable(CategoryActivity.this, R.drawable.sound2));
        } else {
            off.setVisibility(View.GONE);
            dState.setImageDrawable(ContextCompat.getDrawable(CategoryActivity.this, R.drawable.sound1));
        }

        on.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.getInstance().startSoundService(CategoryActivity.this);
                on.setVisibility(View.GONE);
                off.setVisibility(View.VISIBLE);
                //off.setEnabled(true);
                dState.setImageDrawable(ContextCompat.getDrawable(CategoryActivity.this, R.drawable.sound2));
            }
        });

        off.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.getInstance().stopSoundService(CategoryActivity.this);
                off.setVisibility(View.GONE);
                on.setVisibility(View.VISIBLE);
                //on.setEnabled(true);
                dState.setImageDrawable(ContextCompat.getDrawable(CategoryActivity.this, R.drawable.sound1));
            }
        });
        bottomSheetDialog.setContentView(dialogView);

        bottomSheetDialog.show();

    }

    // פונקציה זו מייצרת דיאלוג חדש שבו רשום בקצרה הוראות המשחק
    // בעצם משתמש שאינו מבין כיצד לשחק יכול לבדוק
    private void showCustomDialog2() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View dialogView= getLayoutInflater().inflate(R.layout.instructions_dialog_layout, null);
        TextView Howto = dialogView.findViewById(R.id.HowTo);
        TextView Description = dialogView.findViewById(R.id.TDescription);
        Button  GotIt=dialogView.findViewById(R.id.TGot);

        GotIt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
            }

        });
        bottomSheetDialog.setContentView(dialogView);

        bottomSheetDialog.show();
    }

    // זוהי פונקציה שבונה דיאלוג חדש שממנה ניתן לגשת לשני הידאלוגים האחרים
    // general, הוראות המשחק
    private void showCustomDialog() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View dialogView= getLayoutInflater().inflate(R.layout.settings_dialog_layout, null);
        TextView dDone = dialogView.findViewById(R.id.DoneB);
        TextView dSettings = dialogView.findViewById(R.id.SetB);
        Toolbar Bar1 = dialogView.findViewById(R.id.bar1);
        Toolbar Bar2 = dialogView.findViewById(R.id.bar2);


        Bar1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showCustomDialog1();
                bottomSheetDialog.dismiss();
            }

        });
        Bar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showCustomDialog2();
                bottomSheetDialog.dismiss();
            }

        });
        dDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
            }

        });
        bottomSheetDialog.setContentView(dialogView);

        bottomSheetDialog.show();
    }

    // פונקציה שמפעילה את כל הכפתורים
    // 4 מהכפתורים הנ"ל מעבירים את המשתמש לדף המשחק עם אותה קטגוריה שבחר שממנה יצטרך יהיה לגלות את המילים
    // כפתור אחרון פותח למשתמש את הדיאלוג של ההגדרות
    @Override
    public void onClick(View v) {
        if (v == countries) {
            String selectedCategory = "Countries";
            Intent intent = new Intent(this, HangmanActivity.class);
            intent.putExtra("SELECTED_CATEGORY", selectedCategory);
            startActivity(intent);

        }
        if (v == food) {
            String selectedCategory = "Food";
            Intent intent = new Intent(this, HangmanActivity.class);
            intent.putExtra("SELECTED_CATEGORY", selectedCategory);
            startActivity(intent);

        }
        if (v == animals) {
            String selectedCategory = "Animals";
            Intent intent = new Intent(this, HangmanActivity.class);
            intent.putExtra("SELECTED_CATEGORY", selectedCategory);
            startActivity(intent);

        }
        if (v == clothes) {
            String selectedCategory = "Clothes";
            Intent intent = new Intent(this, HangmanActivity.class);
            intent.putExtra("SELECTED_CATEGORY", selectedCategory);
            startActivity(intent);

        }
        if (v == jobs) {
            String selectedCategory = "Jobs";
            Intent intent = new Intent(this, HangmanActivity.class);
            intent.putExtra("SELECTED_CATEGORY", selectedCategory);
            startActivity(intent);

        }
        if (v == nature) {
            String selectedCategory = "Natures";
            Intent intent = new Intent(this, HangmanActivity.class);
            intent.putExtra("SELECTED_CATEGORY", selectedCategory);
            startActivity(intent);

        }
        if (v==settings){
            showCustomDialog();
        }
    }
}