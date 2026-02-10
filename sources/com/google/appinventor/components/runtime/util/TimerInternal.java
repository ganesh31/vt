package com.google.appinventor.components.runtime.util;

import android.os.Handler;
import com.google.appinventor.components.runtime.AlarmHandler;

/* loaded from: classes.dex */
public final class TimerInternal implements Runnable {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1971a;

    /* renamed from: a, reason: collision with other field name */
    private AlarmHandler f1972a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1973a;

    public TimerInternal(AlarmHandler alarmHandler, boolean z, int i) {
        this(alarmHandler, z, i, new Handler());
    }

    public TimerInternal(AlarmHandler alarmHandler, boolean z, int i, Handler handler) {
        this.f1971a = handler;
        this.f1972a = alarmHandler;
        this.f1973a = z;
        this.a = i;
        if (z) {
            handler.postDelayed(this, i);
        }
    }

    public int Interval() {
        return this.a;
    }

    public void Interval(int i) {
        this.a = i;
        if (this.f1973a) {
            this.f1971a.removeCallbacks(this);
            this.f1971a.postDelayed(this, i);
        }
    }

    public boolean Enabled() {
        return this.f1973a;
    }

    public void Enabled(boolean z) {
        if (this.f1973a) {
            this.f1971a.removeCallbacks(this);
        }
        this.f1973a = z;
        if (z) {
            this.f1971a.postDelayed(this, this.a);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1973a) {
            this.f1972a.alarm();
            if (this.f1973a) {
                this.f1971a.postDelayed(this, this.a);
            }
        }
    }
}
