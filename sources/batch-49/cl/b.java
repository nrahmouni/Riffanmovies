package cl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import il.f;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.transport.RouterException;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: compiled from: AndroidRouter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends im.b {
    public static final Logger s = Logger.getLogger(im.a.class.getName());
    public final Context m;
    public final WifiManager n;
    public WifiManager.MulticastLock o;
    public WifiManager.WifiLock p;
    public NetworkInfo q;
    public BroadcastReceiver r;

    /* JADX INFO: compiled from: AndroidRouter.java */
    public class a extends BroadcastReceiver {
        public boolean b(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
            if (networkInfo == null && networkInfo2 == null) {
                return true;
            }
            return (networkInfo == null || networkInfo2 == null || networkInfo.getType() != networkInfo2.getType()) ? false : true;
        }

        public a() {
        }

        public void a(Intent intent) {
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            String stringExtra = intent.getStringExtra("reason");
            boolean booleanExtra2 = intent.getBooleanExtra("isFailover", false);
            Object obj = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            Object obj2 = (NetworkInfo) intent.getParcelableExtra("otherNetwork");
            b.s.info("Connectivity change detected...");
            b.s.info("EXTRA_NO_CONNECTIVITY: " + booleanExtra);
            b.s.info("EXTRA_REASON: " + stringExtra);
            b.s.info("EXTRA_IS_FAILOVER: " + booleanExtra2);
            Logger logger = b.s;
            StringBuilder sb = new StringBuilder();
            sb.append("EXTRA_NETWORK_INFO: ");
            if (obj == null) {
                obj = "none";
            }
            sb.append(obj);
            logger.info(sb.toString());
            Logger logger2 = b.s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("EXTRA_OTHER_NETWORK_INFO: ");
            if (obj2 == null) {
                obj2 = "none";
            }
            sb2.append(obj2);
            logger2.info(sb2.toString());
            b.s.info("EXTRA_EXTRA_INFO: " + intent.getStringExtra("extraInfo"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            a(intent);
            NetworkInfo networkInfoA = e.a(context);
            if (b.this.q != null && networkInfoA == null) {
                for (int i = 1; i <= 3; i++) {
                    try {
                        Thread.sleep(1000L);
                        b.s.warning(String.format("%s => NONE network transition, waiting for new network... retry #%d", b.this.q.getTypeName(), Integer.valueOf(i)));
                        networkInfoA = e.a(context);
                        if (networkInfoA != null) {
                            break;
                        }
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
            }
            if (b(b.this.q, networkInfoA)) {
                b.s.info("No actual network change... ignoring event!");
                return;
            }
            try {
                b bVar = b.this;
                bVar.s(bVar.q, networkInfoA);
            } catch (RouterException e) {
                b.this.q(e);
            }
        }
    }

    public int h() {
        return 15000;
    }

    public boolean enable() throws RouterException {
        j(((im.b) this).f);
        try {
            boolean zEnable = super.enable();
            if (zEnable && r()) {
                t(true);
                u(true);
            }
            return zEnable;
        } finally {
            n(((im.b) this).f);
        }
    }

    public boolean g() throws RouterException {
        j(((im.b) this).f);
        try {
            if (r()) {
                t(false);
                u(false);
            }
            return super.g();
        } finally {
            n(((im.b) this).f);
        }
    }

    public BroadcastReceiver p() {
        return new a();
    }

    public boolean r() {
        return e.c(this.q);
    }

    public void s(NetworkInfo networkInfo, NetworkInfo networkInfo2) throws RouterException {
        Logger logger = s;
        Object[] objArr = new Object[2];
        objArr[0] = networkInfo == null ? "" : networkInfo.getTypeName();
        objArr[1] = networkInfo2 == null ? "NONE" : networkInfo2.getTypeName();
        logger.info(String.format("Network type changed %s => %s", objArr));
        if (g()) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = networkInfo == null ? "NONE" : networkInfo.getTypeName();
            logger.info(String.format("Disabled router on network type change (old network: %s)", objArr2));
        }
        this.q = networkInfo2;
        if (enable()) {
            Object[] objArr3 = new Object[1];
            objArr3[0] = networkInfo2 != null ? networkInfo2.getTypeName() : "NONE";
            logger.info(String.format("Enabled router on network type change (new network: %s)", objArr3));
        }
    }

    public void t(boolean z) {
        if (this.o == null) {
            this.o = this.n.createMulticastLock(getClass().getSimpleName());
        }
        if (z) {
            if (this.o.isHeld()) {
                s.warning("WiFi multicast lock already acquired");
                return;
            } else {
                s.info("WiFi multicast lock acquired");
                this.o.acquire();
                return;
            }
        }
        if (!this.o.isHeld()) {
            s.warning("WiFi multicast lock already released");
        } else {
            s.info("WiFi multicast lock released");
            this.o.release();
        }
    }

    public void u(boolean z) {
        if (this.p == null) {
            this.p = this.n.createWifiLock(3, getClass().getSimpleName());
        }
        if (z) {
            if (this.p.isHeld()) {
                s.warning("WiFi lock already acquired");
                return;
            } else {
                s.info("WiFi lock acquired");
                this.p.acquire();
                return;
            }
        }
        if (!this.p.isHeld()) {
            s.warning("WiFi lock already released");
        } else {
            s.info("WiFi lock released");
            this.p.release();
        }
    }

    public void v() {
        BroadcastReceiver broadcastReceiver = this.r;
        if (broadcastReceiver != null) {
            this.m.unregisterReceiver(broadcastReceiver);
            this.r = null;
        }
    }

    public b(bl.c cVar, vl.a aVar, Context context) throws InitializationException {
        super(cVar, aVar);
        this.m = context;
        this.n = (WifiManager) context.getSystemService("wifi");
        this.q = e.a(context);
        if (!f.b) {
            BroadcastReceiver broadcastReceiverP = p();
            this.r = broadcastReceiverP;
            context.registerReceiver(broadcastReceiverP, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    public void q(RouterException routerException) {
        Throwable thA = om.a.a(routerException);
        if (thA instanceof InterruptedException) {
            s.log(Level.INFO, "Router was interrupted: " + routerException, thA);
            return;
        }
        s.log(Level.WARNING, "Router error on network change: " + routerException, (Throwable) routerException);
    }

    public void shutdown() throws RouterException {
        super.shutdown();
        v();
    }
}
