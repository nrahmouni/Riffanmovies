package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: PlatformServiceClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class e0 implements ServiceConnection {
    public final Context a;
    public final Handler b;
    public b c;
    public boolean d;
    public Messenger e;
    public final int f;
    public final int g;
    public final String h;
    public final int i;
    public final String j;

    /* JADX INFO: compiled from: PlatformServiceClient.kt */
    public static final class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                if (g2.a.d(this)) {
                    return;
                }
                try {
                    wh.p.g(message, "message");
                    e0.this.n(message);
                } catch (Throwable th) {
                    g2.a.b(th, this);
                }
            } catch (Throwable th2) {
                g2.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: PlatformServiceClient.kt */
    public interface b {
        void a(Bundle bundle);
    }

    public final void m() {
        this.d = false;
    }

    public abstract void o(Bundle bundle);

    public final boolean r() {
        synchronized (this) {
            boolean z = false;
            if (this.d) {
                return false;
            }
            d0 d0Var = d0.a;
            if (d0.t(this.i) == -1) {
                return false;
            }
            Intent intentL = d0.l(getContext());
            if (intentL != null) {
                this.d = true;
                getContext().bindService(intentL, this, 1);
                z = true;
            }
            return z;
        }
    }

    public e0(Context context, int i, int i2, int i3, String str, String str2) {
        wh.p.g(context, "context");
        wh.p.g(str, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        this.f = i;
        this.g = i2;
        this.h = str;
        this.i = i3;
        this.j = str2;
        this.b = new a();
    }

    public final void a(Bundle bundle) {
        if (this.d) {
            this.d = false;
            b bVar = this.c;
            if (bVar == null) {
                return;
            }
            bVar.a(bundle);
        }
    }

    public final Context getContext() {
        return this.a;
    }

    public final void n(Message message) {
        wh.p.g(message, "message");
        if (message.what == this.g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        wh.p.g(componentName, "name");
        wh.p.g(iBinder, "service");
        this.e = new Messenger(iBinder);
        p();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        wh.p.g(componentName, "name");
        this.e = null;
        try {
            this.a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }

    public final void p() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.h);
        String str = this.j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        o(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f);
        messageObtain.arg1 = this.i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.b);
        try {
            Messenger messenger = this.e;
            if (messenger == null) {
                return;
            }
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    public final void q(b bVar) {
        this.c = bVar;
    }
}
