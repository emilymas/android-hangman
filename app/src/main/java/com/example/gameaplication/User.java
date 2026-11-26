package com.example.gameaplication;

import java.util.Timer;

public class User {
    public String userName;// שם של המשתמש
    public String email;// אימייל של המשתמש
    public String uid;// למשתמש uid מיוחד לצורך זיהוי במאגר הנתונים
    public int coins;// מטבעות של המשתמש
    public String timer;// הזמן השיא של המשתמש

    // בנאי שבו משתמשים בכדי להוציא מידע ממאגר הנתונים על המשתמש עצמו
    // בבנאי יש שם המשתמש, אימייל, uid מיוחד למשתמש, מטבעות של המשתמש, הזמן השיא של המשתמש
    public User(String userName,String email,String uid,int coins,String timer) {
        this.userName=userName;
        this.email=email;
        this.uid=uid;
        this.coins=coins;
        this.timer=timer;

    }
    // בנאי ריק
    public User(){

    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }

    public String getTimer() {
        return timer;
    }

    public void setTimer(String timer) {
        this.timer = timer;
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", uid='" + uid + '\'' +
                '}';
    }
}
