package com.yk.e.adview;

import android.os.Handler;
import bn.t;
import com.yk.e.object.MainParams;
import com.yk.e.pl.BaseAdPlayer;

/* JADX INFO: compiled from: PauseInterstitialView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class IL1Iii implements BaseAdPlayer.IPlayerCallback {
    public final /* synthetic */ MainParams IL1Iii;
    public final /* synthetic */ PauseInterstitialView ILil;

    /* JADX INFO: renamed from: com.yk.e.adview.IL1Iii$IL1Iii, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PauseInterstitialView.java */
    public class RunnableC0015IL1Iii implements Runnable {
        public RunnableC0015IL1Iii() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PauseInterstitialView.IL1Iii(IL1Iii.this.ILil).setVisibility(0);
            PauseInterstitialView.ILil(IL1Iii.this.ILil).setVisibility(0);
            PauseInterstitialView.ILil(IL1Iii.this.ILil).setText(String.valueOf(IL1Iii.this.IL1Iii.countDownTime));
            IL1Iii iL1Iii = IL1Iii.this;
            PauseInterstitialView.IL1Iii(iL1Iii.ILil, iL1Iii.IL1Iii.countDownTime);
        }
    }

    public IL1Iii(PauseInterstitialView pauseInterstitialView, MainParams mainParams) {
        this.ILil = pauseInterstitialView;
        this.IL1Iii = mainParams;
    }

    public final void onPlayComplete() {
        PauseInterstitialView.ILil iLil = this.ILil.IL1Iii;
        if (iLil != null) {
            ((t) iLil).a.E.onAdVideoComplete();
        }
    }

    public final void onPlayFailed(String str) {
        PauseInterstitialView.ILil iLil = this.ILil.IL1Iii;
        if (iLil != null) {
            ((t) iLil).a.m(str);
        }
    }

    public final void onStartPlay() {
        new Handler().postDelayed(new RunnableC0015IL1Iii(), 300L);
        PauseInterstitialView.ILil iLil = this.ILil.IL1Iii;
        if (iLil != null) {
            ((t) iLil).b();
        }
    }
}
