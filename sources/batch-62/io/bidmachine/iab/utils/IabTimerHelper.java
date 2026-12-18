package io.bidmachine.iab.utils;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IabTimerHelper {
    private final View a;
    private final TimerHelperCallback b;
    private boolean c = false;
    private float d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f94e = 0L;
    private long f = 0L;
    private final ViewTreeObserver.OnGlobalLayoutListener g;
    private final Runnable h;

    public interface TimerHelperCallback {
        void onTimerFinish();

        void onTimerTick(float f, long j, long j2);
    }

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            IabTimerHelper.this.a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long jMin = IabTimerHelper.this.f;
            if (IabTimerHelper.this.a.isShown()) {
                jMin = Math.min(IabTimerHelper.this.f94e, jMin + 16);
                IabTimerHelper.this.a(jMin);
                IabTimerHelper.this.b.onTimerTick((IabTimerHelper.this.f * 100.0f) / IabTimerHelper.this.f94e, IabTimerHelper.this.f, IabTimerHelper.this.f94e);
            }
            if (jMin >= IabTimerHelper.this.f94e) {
                IabTimerHelper.this.b.onTimerFinish();
            } else {
                IabTimerHelper.this.a.postDelayed(this, 16L);
            }
        }
    }

    public IabTimerHelper(@NonNull View view, @NonNull TimerHelperCallback timerHelperCallback) {
        a aVar = new a();
        this.g = aVar;
        this.h = new b();
        this.a = view;
        this.b = timerHelperCallback;
        view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        a();
    }

    public void detach() {
        stop();
        this.a.getViewTreeObserver().removeGlobalOnLayoutListener(this.g);
    }

    public boolean isTicking() {
        long j = this.f94e;
        return j != 0 && this.f < j;
    }

    public void setTime(float f) {
        if (this.d == f) {
            return;
        }
        this.d = f;
        this.f94e = (long) (f * 1000.0f);
        start();
    }

    public void start() {
        if (!this.a.isShown() || this.f94e == 0) {
            return;
        }
        this.a.postDelayed(this.h, 16L);
    }

    public void stop() {
        this.a.removeCallbacks(this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        this.f = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        boolean zIsShown = this.a.isShown();
        if (this.c == zIsShown) {
            return;
        }
        this.c = zIsShown;
        if (!zIsShown) {
            stop();
        } else if (isTicking()) {
            start();
        }
    }
}
