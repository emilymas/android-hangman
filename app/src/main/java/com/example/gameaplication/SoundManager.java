package com.example.gameaplication;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;

public class SoundManager {
    private static SoundManager instance;// SoundManager מופעל של

    private SoundManager() {
        // Private constructor to prevent instantiation
    }

    public static synchronized SoundManager getInstance() {
        if (instance == null) {
            instance = new SoundManager();
        }
        return instance;
    }

    // פונקציה שמפעילה את הסרויס ובכך המוזיקה מתחילה לנגן
    public void startSoundService(Context context) {
        Intent intent = new Intent(context, MyService.class);
        context.startService(intent);
    }
    // הפונקציה עוצרת את הסרויס ובכך המוזיקה מפסיקה לפעול
    public void stopSoundService(Context context) {
        Intent intent = new Intent(context, MyService.class);
        context.stopService(intent);
    }
    // הפונקציה בודקת האם הסרויס פועל אם כן מחזירה אמת אחרת שקר
    public boolean isSoundServiceRunning(Context context) {
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (MyService.class.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }
}