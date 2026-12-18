package h4;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.scheduler.Requirements;
import e5.h0;

/* JADX INFO: compiled from: RequirementsWatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public final Context a;
    public final c b;
    public final Requirements c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f121d = new Handler(h0.I());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public b f122e;
    public int f;

    @Nullable
    public d g;

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    public interface c {
        void a(a aVar, int i);
    }

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    @RequiresApi(24)
    public final class d extends ConnectivityManager.NetworkCallback {
        public boolean a;
        public boolean b;

        public d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            if (a.this.g != null) {
                a.this.e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (a.this.g != null) {
                a.this.g();
            }
        }

        public final void e() {
            a.this.f121d.post(new Runnable() { // from class: h4.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            });
        }

        public final void f() {
            a.this.f121d.post(new Runnable() { // from class: h4.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            if (z) {
                return;
            }
            f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.a && this.b == zHasCapability) {
                if (zHasCapability) {
                    f();
                }
            } else {
                this.a = true;
                this.b = zHasCapability;
                e();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            e();
        }
    }

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                a.this.e();
            }
        }
    }

    public final void e() {
        int iC = this.c.c(this.a);
        if (this.f != iC) {
            this.f = iC;
            this.b.a(this, iC);
        }
    }

    public Requirements f() {
        return this.c;
    }

    public final void g() {
        if ((this.f & 3) == 0) {
            return;
        }
        e();
    }

    @TargetApi(24)
    public final void h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) e5.a.e((ConnectivityManager) this.a.getSystemService("connectivity"));
        d dVar = new d();
        this.g = dVar;
        connectivityManager.registerDefaultNetworkCallback(dVar);
    }

    public int i() {
        this.f = this.c.c(this.a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.c.i()) {
            if (h0.a >= 24) {
                h();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.c.d()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.c.g()) {
            if (h0.a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        b bVar = new b();
        this.f122e = bVar;
        this.a.registerReceiver(bVar, intentFilter, null, this.f121d);
        return this.f;
    }

    public void j() {
        this.a.unregisterReceiver((BroadcastReceiver) e5.a.e(this.f122e));
        this.f122e = null;
        if (h0.a < 24 || this.g == null) {
            return;
        }
        k();
    }

    @TargetApi(24)
    public final void k() {
        ((ConnectivityManager) this.a.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) e5.a.e(this.g));
        this.g = null;
    }

    public a(Context context, c cVar, Requirements requirements) {
        this.a = context.getApplicationContext();
        this.b = cVar;
        this.c = requirements;
    }
}
