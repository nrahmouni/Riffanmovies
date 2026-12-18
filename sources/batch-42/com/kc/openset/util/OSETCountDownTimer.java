package com.kc.openset.util;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public abstract class OSETCountDownTimer {
    private static final int MSG = 1;
    private final long mCountdownInterval;
    private final long mMillisInFuture;
    private long mStopTimeInFuture;
    private String TAG = OSETSDKProtected.getString2(643);
    private boolean mCancelled = false;
    private Handler mHandler = new a();

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (OSETCountDownTimer.this) {
                if (OSETCountDownTimer.access$000(OSETCountDownTimer.this)) {
                    return;
                }
                long jAccess$100 = OSETCountDownTimer.access$100(OSETCountDownTimer.this) - SystemClock.elapsedRealtime();
                if (jAccess$100 <= 0) {
                    OSETCountDownTimer.this.onFinish();
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    OSETCountDownTimer.this.onTick(jAccess$100);
                    if (jAccess$100 < OSETCountDownTimer.access$200(OSETCountDownTimer.this)) {
                        sendMessageDelayed(obtainMessage(1), jAccess$100);
                    } else {
                        long jAccess$200 = (jElapsedRealtime + OSETCountDownTimer.access$200(OSETCountDownTimer.this)) - SystemClock.elapsedRealtime();
                        while (jAccess$200 < 0) {
                            jAccess$200 += OSETCountDownTimer.access$200(OSETCountDownTimer.this);
                        }
                        sendMessageDelayed(obtainMessage(1), jAccess$200);
                    }
                }
            }
        }
    }

    static {
        OSETSDKProtected.interface11(302);
    }

    public OSETCountDownTimer(long j, long j2) {
        this.mMillisInFuture = j;
        this.mCountdownInterval = j2;
    }

    public static native /* synthetic */ boolean access$000(OSETCountDownTimer oSETCountDownTimer);

    public static native /* synthetic */ long access$100(OSETCountDownTimer oSETCountDownTimer);

    public static native /* synthetic */ long access$200(OSETCountDownTimer oSETCountDownTimer);

    public final native void cancel();

    public abstract void onFinish();

    public abstract void onTick(long j);

    public final native OSETCountDownTimer start();
}
