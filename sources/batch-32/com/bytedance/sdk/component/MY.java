package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MY {

    @GuardedBy("sLock")
    private static volatile Handler MY;
    private static final Object IlO = new Object();

    @GuardedBy("sLock")
    private static final LinkedList<Runnable> EO = new LinkedList<>();
    private static Object tV = new Object();

    public static class IlO extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    MY.EO();
                } catch (OutOfMemoryError unused) {
                }
            }
        }

        public IlO(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void EO() {
        LinkedList linkedList;
        synchronized (tV) {
            synchronized (IlO) {
                LinkedList<Runnable> linkedList2 = EO;
                linkedList = (LinkedList) linkedList2.clone();
                linkedList2.clear();
                MY().removeMessages(1);
            }
            if (linkedList.size() > 0) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    }

    public static void IlO(Runnable runnable, boolean z) {
        try {
            Handler handlerMY = MY();
            synchronized (IlO) {
                EO.add(runnable);
                if (z) {
                    handlerMY.sendEmptyMessageDelayed(1, 100L);
                } else {
                    handlerMY.sendEmptyMessage(1);
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }

    private static Handler MY() {
        Handler handler;
        if (MY != null) {
            return MY;
        }
        synchronized (IlO) {
            if (MY == null) {
                com.bytedance.sdk.component.IlO.IlO ilO = com.bytedance.sdk.component.IlO.IlO;
                HandlerThread safeHandlerThread = ilO != null ? ilO.getSafeHandlerThread("queued-work-looper", -2) : null;
                if (safeHandlerThread == null) {
                    safeHandlerThread = new HandlerThread("queued-work-looper", -2);
                    safeHandlerThread.start();
                }
                MY = new IlO(safeHandlerThread.getLooper());
            }
            handler = MY;
        }
        return handler;
    }
}
