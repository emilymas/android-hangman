package com.example.gameaplication;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

public class MyService extends Service implements MediaPlayer.OnPreparedListener {

    private MediaPlayer mediaPlayer;// מוזיקת הרקע
    private MyThread myThread;// פוצח את קובץ המוזיקה

    // פונקציה שנקראת עם יצירת הסרויס
    public MyService() {
    }


    // Service פונקציה שמימושה הוא חובה על ידי ממש של
    //אך בפועל אין בה שימוש
    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }


    // פונקציה שנקראת עם התחלת הסרויס
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        mediaPlayer = new MediaPlayer();
        if (myThread == null) {
            myThread = new MyThread();
            myThread.start();
        }

        return START_STICKY;
    }

    /**
     * Called when the media file is ready for playback.
     *
     * @param mediaPlayer the MediaPlayer that is ready for playback
     */

    // פונקציה שמתחילה את המוזיקה ברגע שהנגן מוכן
    @Override
    public void onPrepared(MediaPlayer mediaPlayer) {
        if (!mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }


    // בודק אם המוזיקה לא פועלת
    // אם היא לא פועלת הוא מפעיל אותה ועושה כך שכשהמוזיקה תגמר היא תתחיל לנגן שוב
    private class MyThread extends Thread {
        @Override
        public void run() {
            super.run();
            try {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer = mediaPlayer.create(MyService.this, R.raw.p1);
                    mediaPlayer.setOnPreparedListener(MyService.this);
                    mediaPlayer.setLooping(true); // Set looping to true for continuous playback
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

   // פונקציה שעוצרת את המוזיקה
    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        if (myThread != null) {
            myThread.interrupt();
            myThread = null;
        }
    }
}