package com.yk.e.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: CountDownTimer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class IL1Iii {
    public int IL1Iii;
    public ILil ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public RunnableC0016IL1Iii f1IL = new RunnableC0016IL1Iii();
    public Handler I1I = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.yk.e.util.IL1Iii$IL1Iii, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CountDownTimer.java */
    public class RunnableC0016IL1Iii implements Runnable {
        public RunnableC0016IL1Iii() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            IL1Iii iL1Iii = IL1Iii.this;
            if (iL1Iii.IL1Iii <= 0) {
                ILil iLil = iL1Iii.ILil;
                if (iLil != null) {
                    iLil.IL1Iii();
                    return;
                }
                return;
            }
            ILil iLil2 = iL1Iii.ILil;
            if (iLil2 != null) {
                iLil2.ILil();
            }
            IL1Iii iL1Iii2 = IL1Iii.this;
            iL1Iii2.IL1Iii--;
            iL1Iii2.I1I.postDelayed(this, 1000L);
        }
    }

    /* JADX INFO: compiled from: CountDownTimer.java */
    public interface ILil {
        void IL1Iii();

        void ILil();
    }

    public final void IL1Iii() {
        this.I1I.post(this.f1IL);
    }

    public IL1Iii(int i, ILil iLil) {
        this.IL1Iii = i;
        this.ILil = iLil;
    }
}
