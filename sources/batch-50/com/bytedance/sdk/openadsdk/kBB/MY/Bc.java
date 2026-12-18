package com.bytedance.sdk.openadsdk.kBB.MY;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Bc {
    private static IlO IlO;
    private static HandlerThread MY;

    public static class IlO extends Handler {
        public void IlO(MY my) {
            if (my == null) {
                return;
            }
            int iIntValue = my.EV().intValue();
            if (hasMessages(iIntValue)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iIntValue;
            messageObtain.obj = my;
            sendMessageDelayed(messageObtain, my.vCE());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MY my = (MY) message.obj;
            if (my == null) {
                return;
            }
            int iMY = my.MY();
            if (iMY == 1) {
                my.Bc();
            } else {
                if (iMY != 2) {
                    Cc.MY(my.EV());
                    return;
                }
                my.lEW();
            }
            if (my.DmF()) {
                Cc.MY(my.EV());
            } else if (my.rp()) {
                IlO(my);
            }
        }

        public IlO(Looper looper) {
            super(looper);
        }
    }

    public static void IlO() {
    }

    public static void MY(MY my) {
        if (my == null || IlO == null) {
            return;
        }
        try {
            int iIntValue = my.EV().intValue();
            if (IlO.hasMessages(iIntValue)) {
                IlO.removeMessages(iIntValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void IlO(MY my) {
        if (my == null) {
            return;
        }
        MY();
        IlO ilO = IlO;
        if (ilO != null) {
            ilO.IlO(my);
        }
    }

    public static void MY() {
        if (IlO != null) {
            return;
        }
        try {
            HandlerThread handlerThread = MY;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (Bc.class) {
                HandlerThread handlerThread2 = MY;
                if (handlerThread2 == null || !handlerThread2.isAlive()) {
                    MY = com.bytedance.sdk.component.utils.lEW.IlO("csj_MRC");
                    IlO = new IlO(MY.getLooper());
                }
            }
        } catch (Throwable th) {
            oeT.EO("MRC", th.getMessage());
        }
    }
}
