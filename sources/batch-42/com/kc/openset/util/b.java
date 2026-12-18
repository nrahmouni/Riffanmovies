package com.kc.openset.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.jiagu.sdk.OSETSDKProtected;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b {

    /* JADX INFO: renamed from: com.kc.openset.util.b$b, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class ServiceConnectionC0013b implements ServiceConnection {
        public boolean a;
        private final LinkedBlockingQueue<IBinder> b;

        static {
            OSETSDKProtected.interface11(313);
        }

        private ServiceConnectionC0013b() {
            this.a = false;
            this.b = new LinkedBlockingQueue<>(1);
        }

        public native IBinder a() throws InterruptedException;

        @Override // android.content.ServiceConnection
        public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class c implements IInterface {
        private IBinder a;

        static {
            OSETSDKProtected.interface11(314);
        }

        public c(IBinder iBinder) {
            this.a = iBinder;
        }

        public native String a() throws RemoteException;

        @Override // android.os.IInterface
        public native IBinder asBinder();
    }

    static {
        OSETSDKProtected.interface11(315);
    }

    public static native String a(Context context) throws Exception;
}
