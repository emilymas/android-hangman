package com.example.gameaplication;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Timer;

public class HangmanActivity extends AppCompatActivity implements View.OnClickListener {

    private final GameManager gameManager = new GameManager();// מופע של המחלקה המנהלת את המשחק

    private LinearLayout BackWord, LettersParent, LettersRow1, LettersRow2, LettersRow3, h1, h2, h3, h4, Buttons;// זה כל הליאוטים כולל של המקלדת והכפתורים
    private RelativeLayout imageB, relative2;// זה כל הרלטיב ליאוטים
    private ImageView image1;// תמונת מצב הנוכחית של איש תלוי

    private TextView gameResultTextView,timerText, word, coins, lettersUsed, category;
    //word- מילה שאותה המשתמש בונה
    // timerText- הטיימר שאותו אנו רואים בלוח המשחק
    // coins- מספר המטבעות שאותו המשתמש השיג עד כו
    // lettersUsed- האותיות שאותם המשתמש השתמש בהם כבר
    // category- סוג הקטגוריה הנתונה שממנה המשתמש מגלה את המילים
    // gameResultTextView- מתעדכנת כאשר המשחק הסתיים האם המשתמש ניצח או הפסיד
    private TextView a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;// תיבות טקסט המשמשות כמקלדת בלוח המשחק
    private Button cancel, plusLetter, undoLetter, NewGame, seeWrong;
    // cancel- כפתור שמחזיר את המשתמש חזרה לדף הקטגוריות
    // NewGame- כפתור זה מאתחל את המשחק כמשחק חדש
    // כפתורי עזרה:
    //plusLetter-מגלה ומוסיף את האות הנכונה הנמצאת במילה המקורית למילה שבעצם אותה המשתמש בונה
    // undoLetter- כפתור זה מוריד את הטעות שאותה עשה המשתמש ובעצם מעלה את מספר הניסיונות שנשאר למשתמש
    // seeWrong- כפתור זה מראה למשתמש את האות הלא נכונה(שלא נמצאת במילה המקורית)

    private int Coins, Counts;
    // Coins- מספר המטבעות שהמשתמש צבר עד כו
    // Counts -(כמות הפעמים שהמשתמש שיחק בקטגוריה הנתונה ברצף) NewGame מספר הפעמים שהמשתמש לחץ על הכפתור

    private CountUpTimer countUpTimer;// מופע של הטיימר

    FirebaseAuth firebaseAuth;// שליפת נתוני המשתמש הנתון
    FirebaseDatabase firebaseDatabase;// מאגר הנתונים של המשתמש



    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hangman);

        firebaseAuth=FirebaseAuth.getInstance();
        firebaseDatabase=FirebaseDatabase.getInstance();
        timerText=findViewById(R.id.Timer);

        imageB = findViewById(R.id.Relative1);
        BackWord = findViewById(R.id.BackWord);
        LettersParent = findViewById(R.id.lettersParentLayout);
        LettersRow1 = findViewById(R.id.lettersRow1);
        LettersRow2 = findViewById(R.id.lettersRow2);
        LettersRow3 = findViewById(R.id.lettersRow3);

        cancel = findViewById(R.id.Can1);
        category = findViewById(R.id.Cat1);
        plusLetter = findViewById(R.id.Letter);
        undoLetter = findViewById(R.id.UndoL);
        h3 = findViewById(R.id.h3);
        h4 = findViewById(R.id.h4);
        coins = findViewById(R.id.Coins1);
        NewGame = findViewById(R.id.NewGame);
        seeWrong = findViewById(R.id.SeeWrong);
        relative2 = findViewById(R.id.Relative2);

        seeWrong.setOnClickListener(this);
        NewGame.setOnClickListener(this);
        plusLetter.setOnClickListener(this);
        undoLetter.setOnClickListener(this);
        cancel.setOnClickListener(this);

        image1 = findViewById(R.id.image1);
        gameResultTextView = findViewById(R.id.gameResultTextView);
        word = findViewById(R.id.word);
        lettersUsed = findViewById(R.id.lettersUsedTextView);
        a = findViewById(R.id.a);
        b = findViewById(R.id.b);
        c = findViewById(R.id.c);
        d = findViewById(R.id.d);
        e = findViewById(R.id.e);
        f = findViewById(R.id.f);
        g = findViewById(R.id.g);
        h = findViewById(R.id.h);
        i = findViewById(R.id.i);
        j = findViewById(R.id.j);
        k = findViewById(R.id.k);
        l = findViewById(R.id.l);
        m = findViewById(R.id.m);
        n = findViewById(R.id.n);
        o = findViewById(R.id.o);
        p = findViewById(R.id.p);
        q = findViewById(R.id.q);
        r = findViewById(R.id.r);
        s = findViewById(R.id.s);
        t = findViewById(R.id.t);
        u = findViewById(R.id.u);
        v = findViewById(R.id.v);
        w = findViewById(R.id.w);
        x = findViewById(R.id.x);
        y = findViewById(R.id.y);
        z = findViewById(R.id.z);

        // מעדכן את הטקסט של הטיימר כל פעם שהוא משתנה
        countUpTimer = new CountUpTimer(new CountUpTimer.OnTickListener() {
            @Override
            public void onTick(String formattedTime) {
                timerText.setText(formattedTime);
            }
        });


        // שולף מהקטגורי אקטיביתי את הקטגוריה שאותה בחר המשתמש
        String selectedCategory = getIntent().getStringExtra("SELECTED_CATEGORY");

        // מעדכן לפי המשתמש הנוכחי את הטקסט של הכמות המטבעות הנוכחי של המשתמש
        String currentUserUid = firebaseAuth.getCurrentUser().getUid();
        getUserFromFirebase(currentUserUid, new UserCallback() {
            @Override
            public void onUserCallback(User currentUser) {
                if (currentUser != null) {
                    Coins = currentUser.getCoins();
                    coins.setText("Coins:" + Coins);
                } else {
                }
            }
        });


        category.setText(selectedCategory);
        // מאתחלת את המשחק עם הקטגוריה הנתונה
        startNewGame(selectedCategory);
        NewGame.setVisibility(View.GONE);


        GameState gameState = gameManager.startNewGame(selectedCategory);
        updateUI(gameState);

        //  מאתחלת את המקלדת,ובעת לחיצה על איבריה היא מעדכנת את המצב של המשחק עם אותם השינויים שקרו ומעלימה את האיבר
        for (int i = 0; i < LettersParent.getChildCount(); i++) {
            View childLayout = LettersParent.getChildAt(i);

            if (childLayout instanceof LinearLayout) {
                LinearLayout lettersLayout = (LinearLayout) childLayout;

                for (int j = 0; j < lettersLayout.getChildCount(); j++) {
                    View child = lettersLayout.getChildAt(j);

                    if (child instanceof TextView) {
                        TextView letterView = (TextView) child;

                        letterView.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                GameState gameState = gameManager.play(letterView.getText().charAt(0));
                                updateUI(gameState);
                                letterView.setVisibility(View.GONE);

                            }
                        });
                    }
                }
            }
        }


    }


    // זוהי פונקציה המפעילה את הטיימר
    private void startTimer() {
        countUpTimer.startTimer();
    }

    // זוהי פונקציה העוצרת את הטיימר ושומרת את הזמן
    //  ומעדכנת את הזמן הנתון בזמן החדש אם הזמן החדש קטן מהזמן הנתון
    private void stopTimerWon() {
        countUpTimer.stopTimer();
        String tm=countUpTimer.getFormattedTime();
        String currentUserUid = firebaseAuth.getCurrentUser().getUid();
        updateUserTimerInFirebase(currentUserUid,tm);

    }
    // זוהי פונקציה העוצרת את הטיימר ולא שומרת את הזמן
    private void stopTimerLost() {
        countUpTimer.stopTimer();

    }

    // זוהי פונקציה השולפת את הזמן הנתון של המשתמש
    // ומעדכנת את הזמן הנתון בזמן החדש  רק אם הוא יותר קטן מהזמן הנתון
    // אם לא היא משאירה אותו כמו שיש
    // אם הזמן הנתון הוא בעצם ריק כלומר "00:00:00" אז הפונקציה מעדכנת את הזמן הנתון עם הזמן החדש
    private void updateUserTimerInFirebase(String uid, String newTime) {
        DatabaseReference databaseReference = firebaseDatabase.getReference("users").child(uid).child("timer");
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String existingTime = snapshot.getValue(String.class);
                    if (existingTime.equals("00:00:00")){
                        databaseReference.setValue(newTime);
                        Log.d("HangmanActivity", "onDataChange: the existing time was null");
                    } else if (compareTimes(existingTime, newTime) < 0) {
                        Log.d("HangmanActivity", "onDataChange: the new time is bigger");

                    }
                     else {
                        databaseReference.setValue(newTime);
                        Log.d("HangmanActivity", "onDataChange: the time is" + newTime);
                    }
                } else {
                    databaseReference.setValue(newTime);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    // פונקציה שבעצם משווה את הזמנים בין הזמן הנתון ששלפו מהשמשתמש לבין הזמן החדש
    // אם הזמן החדש קטן מהזמן הנתון אז הפנקציה מחזירה 1
    // אם הזמן החדש גדול מהזמן הנתון אז הפונקציה מחזירה -1
    // אם יש טעות בזמן הפונקציה מחזירה 0
    private int compareTimes(String time1, String time2) {
        try {
            int hours1 = Integer.parseInt(time1.substring(0, 2));
            int minutes1 = Integer.parseInt(time1.substring(3, 5));
            int seconds1 = Integer.parseInt(time1.substring(6, 8));

            int hours2 = Integer.parseInt(time2.substring(0, 2));
            int minutes2 = Integer.parseInt(time2.substring(3, 5));
            int seconds2 = Integer.parseInt(time2.substring(6, 8));

            // Additional checks
            if (hours1 < 0 || hours1 > 23 || minutes1 < 0 || minutes1 > 59 || seconds1 < 0 || seconds1 > 59 ||
                    hours2 < 0 || hours2 > 23 || minutes2 < 0 || minutes2 > 59 || seconds2 < 0 || seconds2 > 59) {
                return 0;
            }

            if (hours1 < hours2) {
                return -1;
            } else if (hours1 > hours2) {
                return 1;
            }

            if (minutes1 < minutes2) {
                return -1;
            } else if (minutes1 > minutes2) {
                return 1;
            }

            if (seconds1 < seconds2) {
                return -1;
            } else if (seconds1 > seconds2) {
                return 1;
            }

            return 0;
        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
            e.printStackTrace();
            return 0;
        }
    }


    // פונקציה זו מייצרת דיאלוג שבו המשתמש נשאל האם הוא רוצה להחליף קטגוריה
    // בעת לחיצה על כן המשתמש יועבר לדף הקטגוריות
    // בעת לחיצה על לא המשתמש ימשיך לשחק את המשחק
    private void CreateDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.notificationcategory_dialog_layout, null);

        TextView textViewDialog1 = dialogView.findViewById(R.id.textViewDialog1);
        TextView textViewDialog2 = dialogView.findViewById(R.id.textViewDialog2);
        textViewDialog1.setText("Do you want to change");
        textViewDialog2.setText("the category?");

        Button buttonPositive = dialogView.findViewById(R.id.buttonPositive);
        Button buttonNegative = dialogView.findViewById(R.id.buttonNegative);
        buttonPositive.setText("Yes");
        buttonNegative.setText("No");
        LinearLayout linear = dialogView.findViewById(R.id.l1);

        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        buttonPositive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HangmanActivity.this, CategoryActivity.class);
                startActivity(intent);
                dialog.dismiss();
            }
        });

        buttonNegative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopTimerLost();
                startTimer();
                dialog.dismiss();
            }
        });

        dialog.show();
    }
    // זוהי פונקציה היוצרת דיאלוג שמתריע שאין למשתמש מספיק מטבעות ונעלם לאחר 2.5 שניות
    private void CreateDialog1(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.notification2_dialog_layout, null);

        TextView text = dialogView.findViewById(R.id.dSorry);
        TextView text2 = dialogView.findViewById(R.id.dSorry2);

        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        dialog.show();

        int delayMillis = 2500;
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Dismiss the dialog after the delay
                dialog.dismiss();
            }
        }, delayMillis);


    }

    // זוהי פונקציה האחראית לעידכון והתאמת האלמנטים החזותיים על המסך בהתבסס על מצב המשחק הנוכחי
    private void updateUI(GameState gameState) {
        if (gameState instanceof GameState.Lost) {
            showGameLost(((GameState.Lost) gameState).getWordToGuess());
        } else if (gameState instanceof GameState.Running) {
            GameState.Running runningState = (GameState.Running) gameState;
            word.setText(runningState.getUnderscoreWord());
            lettersUsed.setText("Letters used: " + runningState.getLettersUsed());
            image1.setImageDrawable(ContextCompat.getDrawable(this, runningState.getDrawable()));
        } else if (gameState instanceof GameState.Won) {
            showGameWon(((GameState.Won) gameState).getWordToGuess());
        }
    }

    // זוהי פונקציה האחראית לעיצוב המסך ועידכון אלמנטים כאשר המשתמש הפסיד במשחק
    // כגון: לעדכן את המילה שהמשתמש בונה למילה הנכונה שאותה הוא לא הצליח לגלות, טקסט שהוא הפסיד, עידכון התמונה למצב האחרון,
    // היעלמות המקלדת, היעלמות הכפתורים לעזרה, עוצר את הטיימר עם הפונקציה stopTimerLost שהיא לא שומרת את הזמן כיוון שהוא הפסיד
    //   והופעת הכפתור NewGame שבאמצעותו ניתן להתחיל לשחק משחק חדש
    private void showGameLost(String wordToGuess) {
        word.setText(wordToGuess);
        gameResultTextView.setText("You Lost!");
        gameResultTextView.setTextColor(Color.RED);
        image1.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.f8));
        LettersParent.setVisibility(View.GONE);
        for (int i = 0; i < LettersParent.getChildCount(); i++) {
            View childLayout = LettersParent.getChildAt(i);

            if (childLayout instanceof LinearLayout) {
                LinearLayout lettersLayout = (LinearLayout) childLayout;

                for (int j = 0; j < lettersLayout.getChildCount(); j++) {
                    View child = lettersLayout.getChildAt(j);

                    if (child instanceof TextView) {
                        TextView letterView = (TextView) child;
                        letterView.setVisibility(View.GONE);
                    }
                }
            }
        }
        coins.setText("Coins:" + Coins);
        plusLetter.setVisibility(View.GONE);
        undoLetter.setVisibility(View.GONE);
        seeWrong.setVisibility(View.GONE);
        NewGame.setVisibility(View.VISIBLE);
        stopTimerLost();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    // זוהי פונקציה האחראית לעיצוב המסך ועידכון אלמנטים כאשר המשתמש ניצח במשחק
    //כגון: לעדכן את המילה שהמשתמש בונה למילה הנכונה שאותה הוא הצליח לגלות, טקסט שהוא ניצח,
    //היעלמות המקלדת, היעלמות הכפתורים לעזרה, עוצר את הטיימר עם הפונקציה stopTimerWon שהיא שומרת את הזמן כיוון שהוא ניצח
    // והופעת הכפתור NewGame שבאמצעותו ניתן להתחיל לשחק משחק חדש
    // מעדכן את הניקוד של המשתמש( מוסיף 10 נקודות לסך המטבעות של המשתמש)
    private void showGameWon(String wordToGuess) {
        word.setText(wordToGuess);
        gameResultTextView.setText("You Won!");
        gameResultTextView.setTextColor(Color.GREEN);
        LettersParent.setVisibility(View.GONE);
        for (int i = 0; i < LettersParent.getChildCount(); i++) {
            View childLayout = LettersParent.getChildAt(i);

            if (childLayout instanceof LinearLayout) {
                LinearLayout lettersLayout = (LinearLayout) childLayout;

                for (int j = 0; j < lettersLayout.getChildCount(); j++) {
                    View child = lettersLayout.getChildAt(j);

                    if (child instanceof TextView) {
                        TextView letterView = (TextView) child;
                        letterView.setVisibility(View.GONE);
                    }
                }
            }
        }
        String currentUserUid = firebaseAuth.getCurrentUser().getUid();

        getUserFromFirebase(currentUserUid, new UserCallback() {
            @Override
            public void onUserCallback(User currentUser) {
                if (currentUser != null) {
                    int newCoins = currentUser.getCoins() + 10;
                    int oldCoins = currentUser.getCoins();
                    updateUserCoinsInFirebase(currentUserUid, newCoins);
                    Coins = newCoins;
                    coins.setText("Coins:" + Coins);
                    Log.d("HangmanActivity", "Old Coins: " + oldCoins);
                    Log.d("HangmanActivity", "New Coins: " + newCoins);
                } else {
                }
            }
        });
        plusLetter.setVisibility(View.GONE);
        undoLetter.setVisibility(View.GONE);
        seeWrong.setVisibility(View.GONE);
        NewGame.setVisibility(View.VISIBLE);
        stopTimerWon();
    }

    //זוהי פונקציה האחראית לעיצוב המסך עידכון ואיתחול האלמנטים כאשר המשתמש התחיל לשחק במשחק חדש
    // כגון: הופעת המקלדת, הופעת כפתורי עזרה, היעלמות כפתור NewGame והפעלת טיימר
    private void startNewGame(String selectedCategory) {
        gameResultTextView.setText("");
        GameState gameState = gameManager.startNewGame(selectedCategory);
        LettersParent.setVisibility(View.VISIBLE);

        for (int i = 0; i < LettersParent.getChildCount(); i++) {
            View childLayout = LettersParent.getChildAt(i);

            if (childLayout instanceof LinearLayout) {
                LinearLayout lettersLayout = (LinearLayout) childLayout;

                for (int j = 0; j < lettersLayout.getChildCount(); j++) {
                    View child = lettersLayout.getChildAt(j);

                    if (child instanceof TextView) {
                        TextView letterView = (TextView) child;
                        letterView.setVisibility(View.VISIBLE);
                    }
                }
            }
        }
        coins.setText("Coins:" + Coins);
        plusLetter.setVisibility(View.VISIBLE);
        undoLetter.setVisibility(View.VISIBLE);
        seeWrong.setVisibility(View.VISIBLE);
        NewGame.setVisibility(View.GONE);
        startTimer();
        updateUI(gameState);
    }

    // זוהי פונקציה האחראית לעידכון ויזואלי בעת שימוש בכפתור עזרה: Letter (הוספת אות נכונה)
    //  הוא לוקח את האות שהוחזרה מתוך הפונקציה gameManager.addCorrectLetter ומעלים אותה מהמקלדת
    //  כדי שהמשתמש לא יוכל יותר להשתמש בה כי נעשה בה כבר שימוש
    private void addCorrectLetter() {
        char letter = gameManager.addCorrectLetter();
        String letterStr = String.valueOf(letter);

        for (int i = 0; i < LettersParent.getChildCount(); i++) {
            View childLayout = LettersParent.getChildAt(i);

            if (childLayout instanceof LinearLayout) {
                LinearLayout lettersLayout = (LinearLayout) childLayout;

                for (int j = 0; j < lettersLayout.getChildCount(); j++) {
                    View child = lettersLayout.getChildAt(j);

                    if (child instanceof TextView) {
                        TextView letterView = (TextView) child;

                        if (letterView.getText().toString().equals(letterStr)) {
                            letterView.setVisibility(View.GONE);
                        }
                    }
                }
            }
        }
        updateUI(gameManager.getGameState());
    }
    // SeeWrong :זוהי פונקציה האחראית לעידכון ויזואלי בעת שימוש בכפתור עזרה
    // הוא לוקח את האות שהוחזרה מתוך הפונקציה gameManager.SeeWrong ומעלים אותה מהמקלדת
    // כדי שהמשתמש לא יוכל יותר להשתמש בה כי נעשה בה כבר שימוש
    public void SeeWrong(){
        char letter = gameManager.SeeWrong();
        String letterStr = String.valueOf(letter);
        for (int i = 0; i < LettersParent.getChildCount(); i++) {
            View childLayout = LettersParent.getChildAt(i);

            if (childLayout instanceof LinearLayout) {
                LinearLayout lettersLayout = (LinearLayout) childLayout;

                for (int j = 0; j < lettersLayout.getChildCount(); j++) {
                    View child = lettersLayout.getChildAt(j);

                    if (child instanceof TextView) {
                        TextView letterView = (TextView) child;

                        if (letterView.getText().toString().equals(letterStr)) {
                            letterView.setVisibility(View.GONE);
                        }
                    }
                }
            }
        }
        updateUI(gameManager.getGameState());
    }
    // UndoLetter :זוהי פונקציה האחראית לעידכון ויזואלי בעת שימוש בכפתור עזרה
    // מפעיל את הפונקציה gameManager.UndoLetter
    //  ומעדכן את השינויים הויזואלים שהתרחשו לפי המצב של המשחק
    public void UndoLetter(){
        gameManager.UndoLetter();
        updateUI(gameManager.getGameState());
    }

    // זוהי פונקציה המעדכנת את הניקוד של המשתמש הנתון בניקוד חדש
    private void updateUserCoinsInFirebase(String uid, int newCoins) {
        DatabaseReference databaseReference = firebaseDatabase.getReference("users").child(uid);
        databaseReference.child("coins").setValue(newCoins);
    }

    // זוהי פונקציה השולפת את הנתונים של המשתמש הנתון ובזכות פונקציה זו ניתן לעדכן את הנתונים של המשתמש
    public void getUserFromFirebase(String uid, UserCallback callback) {
        DatabaseReference userRef = FirebaseDatabase.getInstance().getReference("users").child(uid);

        userRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // Check if dataSnapshot exists before retrieving User
                    User user = dataSnapshot.getValue(User.class);
                    Log.d("HangmanActivity", "User retrieved from Firebase: " + user);
                    callback.onUserCallback(user);
                } else {
                    Log.e("HangmanActivity", "DataSnapshot does not exist");
                    callback.onUserCallback(null);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // Handle error
                Log.e("HangmanActivity", "DatabaseError: " + databaseError.getMessage());
                callback.onUserCallback(null);
            }
        });
    }


    // פונקציה שמפעילה את כל הכפתורים
    //  כפתור cancel: מעביר את המשתמש חזרה למסך הקטגוריות
    // כפתור plusLetter:
    //  אם למשתמש יש יותר מ5 מטבעות הוא מעדכן את הניקוד של המשתמש בעת שימוש בכפתור(מוריד 5 מטבעות)
    // ומפעיל את הפונקציה  addCorrectLetter האחראית למכניזם של הכפתור, ומעדכנת את האלמנטים הויזואלים
    // אם למשתמש אין מספיק נקודות מופעלת הפונקציה CreateDialog1
    //  כפתור undoLetter:
    // בודק את מספר הטעיות שעשה המשתמש לפי תמונת המצב של האיש תלוי, אם המצב של איש תלוי התחלתי אז הוא לא מפעיל את הפונקציה
    // אם המצב הוא לא התחלתי אז הוא בודק אם למשתמש יש יותר מ5 מטבעות  אם כן, הוא מעדכן את הניקוד של המשתמש בעת שימוש בכפתור(מוריד 5 מטבעות)
    // ומפעיל את הפונקציה  UndoLetter האחראית למכניזם של הכפתור, ומעדכנת את האלמנטים הויזואלים
    // אם למשתמש אין מספיק נקודות מופעלת הפונקציה CreateDialog1
    // כפתור seeWrong:
    // אם למשתמש יש יותר מ5 מטבעות הוא מעדכן את הניקוד של המשתמש בעת שימוש בכפתור(מוריד 5 מטבעות)
    // ומפעיל את הפונקציה  SeeWrong האחראית למכניזם של הכפתור, ומעדכנת את האלמנטים הויזואלים
    //אם למשתמש אין מספיק נקודות מופעלת הפונקציה CreateDialog1
    // כפתור NewGame:
    //  מפעיל את הפונקציה startNewGame עם אותה הקטגוריה של המילים
    // אם מספר הפעמים שהמשתמש שיחק ברצף באותה הקטגוריה שווה ל 3 מופעלת הפונקציה CreateDialog
    @Override
    public void onClick(View v) {
        if (v == cancel) {
            Intent intent = new Intent(this, CategoryActivity.class);
            startActivity(intent);

        }
        else if (v == plusLetter) {
            if (Coins != 0 && Coins>=5) {
                String currentUserUid = firebaseAuth.getCurrentUser().getUid();

                getUserFromFirebase(currentUserUid, new UserCallback() {
                    @Override
                    public void onUserCallback(User currentUser) {
                        if (currentUser != null) {
                            int newCoins = currentUser.getCoins() - 5;
                            updateUserCoinsInFirebase(currentUserUid, newCoins);
                            Coins = newCoins;
                            coins.setText("Coins:" + Coins);
                        } else {
                        }
                    }
                });
                addCorrectLetter();
                GameState gameState = gameManager.getGameState();
                updateUI(gameState);
            }
            else{
                    CreateDialog1();

            }
        }
        else if (v == undoLetter) {
            Drawable drawable = ContextCompat.getDrawable(this, R.drawable.f1);
            if (image1.getDrawable().getConstantState().equals(drawable.getConstantState())) {
                // image1 currently displays the drawable represented by R.drawable.f1
            }
            else {
                if (Coins != 0 && Coins >= 5) {
                    String currentUserUid = firebaseAuth.getCurrentUser().getUid();

                    getUserFromFirebase(currentUserUid, new UserCallback() {
                        @Override
                        public void onUserCallback(User currentUser) {
                            if (currentUser != null) {
                                int newCoins = currentUser.getCoins() - 5;
                                updateUserCoinsInFirebase(currentUserUid, newCoins);
                                Coins = newCoins;
                                coins.setText("Coins:" + Coins);
                            } else {
                            }
                        }
                    });
                    UndoLetter();
                    GameState gameState = gameManager.getGameState();
                    updateUI(gameState);
                } else {
                    CreateDialog1();

                }
            }

        }
        else if(v==seeWrong){
            if (Coins != 0 && Coins>=5) {
                String currentUserUid = firebaseAuth.getCurrentUser().getUid();

                getUserFromFirebase(currentUserUid, new UserCallback() {
                    @Override
                    public void onUserCallback(User currentUser) {
                        if (currentUser != null) {
                            int newCoins = currentUser.getCoins() - 5;
                            updateUserCoinsInFirebase(currentUserUid, newCoins);
                            Coins = newCoins;
                            coins.setText("Coins:" + Coins);
                        } else {

                        }
                    }
                });
                SeeWrong();
                GameState gameState = gameManager.getGameState();
                updateUI(gameState);
            }
            else{
                CreateDialog1();

            }
        }
        else if (v == NewGame) {
            String selectedCategory = getIntent().getStringExtra("SELECTED_CATEGORY");
            startNewGame(selectedCategory);
            Counts++;
            if (Counts == 3) {
                Counts = 0;

                CreateDialog();

            }
        }
    }
}