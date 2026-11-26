package com.example.gameaplication;

import android.os.Handler;

public class  CountUpTimer {

    private Handler timerHandler = new Handler();
    private long time = 0;// שומר את הזמן שעבר
    private Runnable timerRunnable;

    private OnTickListener onTickListener;


    // אינטרפייס האחראי לריצת הטיימר
    public interface OnTickListener {
        void onTick(String formattedTime);
    }


    // פונקציה זו אחראית לריצה של הטיימר כלומר כל שנייה הפונקציה משיגה את הזמן הנתון
    // והופכת אותו לאיך שאנו רואים אותו כלומר כטיימר ומעדכנת אותו
    public CountUpTimer(OnTickListener onTickListener) {
        this.onTickListener = onTickListener;

        timerRunnable = new Runnable() {
            @Override
            public void run() {
                time++;
                String formattedTime = getFormattedTime();
                onTickListener.onTick(formattedTime);
                timerHandler.postDelayed(this, 1000);
            }
        };
    }

    //  פונקציה המאתחלת את הטיימר
    public void startTimer() {
        time = 0;
        timerHandler.post(timerRunnable);
    }

    // פונקציה העוצרת את הטיימר
    public void stopTimer() {
        timerHandler.removeCallbacks(timerRunnable);
    }

    // פונקציה שהופכת את הזמן שעבר לשניות דקות ושעות
    public String getFormattedTime() {
        int rounded = (int) Math.round(time);

        int seconds = ((rounded % 86400) % 3600) % 60;
        int minutes = ((rounded % 86400) % 3600) / 60;
        int hours = ((rounded % 86400) / 3600);

        return formatTime(seconds, minutes, hours);
    }

    // פונקציה ההופכת באמצעות הפונקציה הקדומה את הזמן למראה של טיימר
    private String formatTime(int seconds, int minutes, int hours) {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}

