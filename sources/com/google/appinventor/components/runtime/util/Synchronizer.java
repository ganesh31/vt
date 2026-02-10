package com.google.appinventor.components.runtime.util;

/* loaded from: classes.dex */
public class Synchronizer<T> {
    private T a;

    /* renamed from: a, reason: collision with other field name */
    private String f1961a;

    /* renamed from: a, reason: collision with other field name */
    private Throwable f1962a;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f1963a = false;

    public synchronized void waitfor() {
        while (!this.f1963a) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public synchronized void wakeup(T t) {
        this.f1963a = true;
        this.a = t;
        notifyAll();
    }

    public synchronized void error(String str) {
        this.f1963a = true;
        this.f1961a = str;
        notifyAll();
    }

    public synchronized void caught(Throwable th) {
        this.f1963a = true;
        this.f1962a = th;
        notifyAll();
    }

    public T getResult() {
        return this.a;
    }

    public String getError() {
        return this.f1961a;
    }

    public Throwable getThrowable() {
        return this.f1962a;
    }

    public String toString() {
        return "Synchronizer(" + this.a + ", " + this.f1962a + ", " + this.f1961a + ")";
    }
}
