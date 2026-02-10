package com.sumit1334.websocket.repack;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class cs {
    public static final cs b = new ct();
    private boolean a;
    private long c;
    private long d;

    public cs a(long j) {
        this.a = true;
        this.c = j;
        return this;
    }

    public cs a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.d = timeUnit.toNanos(j);
        return this;
    }

    public long a_() {
        return this.d;
    }

    public boolean b_() {
        return this.a;
    }

    public long c_() {
        if (this.a) {
            return this.c;
        }
        throw new IllegalStateException("No deadline");
    }

    public cs d_() {
        this.d = 0L;
        return this;
    }

    public cs e_() {
        this.a = false;
        return this;
    }

    public void f_() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.a && this.c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
