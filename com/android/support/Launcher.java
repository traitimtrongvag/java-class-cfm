package com.android.support;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
public class Launcher extends Service {
    Menu menu;

    @Override
    public void onCreate() {
        super.onCreate();
        Menu menu = new Menu(this);
        this.menu = menu;
        menu.SetWindowManagerWindowService();
        this.menu.ShowMenu();
        final Handler handler = new Handler();
        handler.post(new Runnable(this) {
            private final Launcher this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void run() {
                this.this$0.Thread();
                handler.postDelayed(this, 1000);
            }
        });
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private boolean isNotInGame() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance != 100;
    }

    public void Thread() {
        if (isNotInGame()) {
            this.menu.setVisibility(4);
        } else {
            this.menu.setVisibility(0);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        this.menu.onDestroy();
    }

    @Override
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        stopSelf();
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }
}
