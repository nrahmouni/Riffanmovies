package c5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import e5.h0;
import e5.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DefaultBandwidthMeter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class k implements c5.c, q {
    public static final Map<String, int[]> p = i();
    public static final long[] q = {5800000, 3500000, 1900000, 1000000, 520000};
    public static final long[] r = {204000, 154000, 139000, 122000, 102000};
    public static final long[] s = {2200000, 1150000, 810000, 640000, 450000};
    public static final long[] t = {4900000, 2300000, 1500000, 970000, 540000};

    @Nullable
    public static k u;

    @Nullable
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<Long> f26b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e5.f<c5.c.a> f27c;
    public final y d;
    public final e5.b e;
    public int f;
    public long g;
    public long h;
    public int i;
    public long j;
    public long k;
    public long l;
    public long m;
    public boolean n;
    public int o;

    /* JADX INFO: compiled from: DefaultBandwidthMeter.java */
    public static final class b {

        @Nullable
        public final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<Long> f28b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29c;
        public e5.b d;
        public boolean e;

        public static int[] b(String str) {
            int[] iArr = k.p.get(str);
            return iArr == null ? new int[]{2, 2, 2, 2} : iArr;
        }

        public k a() {
            return new k(this.a, this.f28b, this.f29c, this.d, this.e);
        }

        public b(Context context) {
            Context applicationContext;
            if (context == null) {
                applicationContext = null;
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.a = applicationContext;
            this.f28b = c(h0.F(context));
            this.f29c = 2000;
            this.d = e5.b.a;
            this.e = true;
        }

        public static SparseArray<Long> c(String str) {
            int[] iArrB = b(str);
            SparseArray<Long> sparseArray = new SparseArray<>(6);
            sparseArray.append(0, 1000000L);
            long[] jArr = k.q;
            sparseArray.append(2, Long.valueOf(jArr[iArrB[0]]));
            sparseArray.append(3, Long.valueOf(k.r[iArrB[1]]));
            sparseArray.append(4, Long.valueOf(k.s[iArrB[2]]));
            long[] jArr2 = k.t;
            sparseArray.append(5, Long.valueOf(jArr2[iArrB[3]]));
            sparseArray.append(7, Long.valueOf(jArr[iArrB[0]]));
            sparseArray.append(9, Long.valueOf(jArr2[iArrB[3]]));
            return sparseArray;
        }
    }

    /* JADX INFO: compiled from: DefaultBandwidthMeter.java */
    public static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static c f30c;
        public final Handler a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<WeakReference<k>> f31b = new ArrayList<>();

        public synchronized void d(k kVar) {
            e();
            this.f31b.add(new WeakReference<>(kVar));
            this.a.post(new l(this, kVar));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            e();
            for (int i = 0; i < this.f31b.size(); i++) {
                k kVar = this.f31b.get(i).get();
                if (kVar != null) {
                    c(kVar);
                }
            }
        }

        public static synchronized c b(Context context) {
            if (f30c == null) {
                f30c = new c();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(f30c, intentFilter);
            }
            return f30c;
        }

        public final void e() {
            for (int size = this.f31b.size() - 1; size >= 0; size--) {
                if (this.f31b.get(size).get() == null) {
                    this.f31b.remove(size);
                }
            }
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final void c(k kVar) {
            kVar.n();
        }
    }

    public static Map<String, int[]> i() {
        HashMap map = new HashMap();
        map.put("AD", new int[]{0, 2, 0, 0});
        map.put("AE", new int[]{2, 4, 4, 4});
        map.put("AF", new int[]{4, 4, 3, 3});
        map.put("AG", new int[]{4, 2, 2, 3});
        map.put("AI", new int[]{0, 3, 2, 4});
        map.put("AL", new int[]{1, 2, 0, 1});
        map.put("AM", new int[]{2, 2, 1, 2});
        map.put("AO", new int[]{3, 4, 3, 1});
        map.put("AQ", new int[]{4, 2, 2, 2});
        map.put("AR", new int[]{2, 3, 1, 2});
        map.put("AS", new int[]{2, 2, 4, 2});
        map.put("AT", new int[]{0, 3, 0, 0});
        map.put("AU", new int[]{0, 2, 0, 1});
        map.put("AW", new int[]{1, 1, 2, 4});
        map.put("AX", new int[]{0, 1, 0, 0});
        map.put("AZ", new int[]{3, 3, 3, 3});
        map.put("BA", new int[]{1, 1, 0, 1});
        map.put("BB", new int[]{0, 3, 0, 0});
        map.put("BD", new int[]{2, 0, 4, 3});
        map.put("BE", new int[]{0, 1, 2, 3});
        map.put("BF", new int[]{4, 4, 4, 1});
        map.put("BG", new int[]{0, 1, 0, 0});
        map.put("BH", new int[]{1, 0, 3, 4});
        map.put("BI", new int[]{4, 4, 4, 4});
        map.put("BJ", new int[]{4, 4, 3, 4});
        map.put("BL", new int[]{1, 0, 4, 3});
        map.put("BM", new int[]{0, 1, 0, 0});
        map.put("BN", new int[]{4, 0, 2, 4});
        map.put("BO", new int[]{1, 3, 3, 3});
        map.put("BQ", new int[]{1, 0, 1, 0});
        map.put("BR", new int[]{2, 4, 3, 1});
        map.put("BS", new int[]{3, 1, 1, 3});
        map.put("BT", new int[]{3, 0, 3, 1});
        map.put("BW", new int[]{3, 4, 3, 3});
        map.put("BY", new int[]{0, 1, 1, 1});
        map.put("BZ", new int[]{1, 3, 2, 1});
        map.put("CA", new int[]{0, 3, 2, 2});
        map.put("CD", new int[]{3, 4, 2, 2});
        map.put("CF", new int[]{4, 3, 2, 2});
        map.put("CG", new int[]{3, 4, 1, 1});
        map.put("CH", new int[]{0, 0, 0, 0});
        map.put("CI", new int[]{3, 4, 3, 3});
        map.put("CK", new int[]{2, 0, 1, 0});
        map.put("CL", new int[]{1, 2, 2, 3});
        map.put("CM", new int[]{3, 4, 3, 2});
        map.put("CN", new int[]{1, 0, 1, 1});
        map.put("CO", new int[]{2, 3, 3, 2});
        map.put("CR", new int[]{2, 2, 4, 4});
        map.put("CU", new int[]{4, 4, 2, 1});
        map.put("CV", new int[]{2, 3, 3, 2});
        map.put("CW", new int[]{1, 1, 0, 0});
        map.put("CY", new int[]{1, 1, 0, 0});
        map.put("CZ", new int[]{0, 1, 0, 0});
        map.put("DE", new int[]{0, 1, 2, 3});
        map.put("DJ", new int[]{4, 2, 4, 4});
        map.put("DK", new int[]{0, 0, 1, 0});
        map.put("DM", new int[]{1, 1, 0, 2});
        map.put("DO", new int[]{3, 3, 4, 4});
        map.put("DZ", new int[]{3, 3, 4, 4});
        map.put("EC", new int[]{2, 3, 4, 2});
        map.put("EE", new int[]{0, 0, 0, 0});
        map.put("EG", new int[]{3, 4, 2, 1});
        map.put("EH", new int[]{2, 0, 3, 1});
        map.put("ER", new int[]{4, 2, 4, 4});
        map.put("ES", new int[]{0, 1, 1, 1});
        map.put("ET", new int[]{4, 4, 4, 1});
        map.put("FI", new int[]{0, 0, 1, 0});
        map.put("FJ", new int[]{3, 0, 4, 4});
        map.put("FK", new int[]{2, 2, 2, 1});
        map.put("FM", new int[]{3, 2, 4, 1});
        map.put("FO", new int[]{1, 1, 0, 0});
        map.put("FR", new int[]{1, 1, 1, 1});
        map.put("GA", new int[]{3, 2, 2, 2});
        map.put("GB", new int[]{0, 1, 1, 1});
        map.put("GD", new int[]{1, 1, 3, 1});
        map.put("GE", new int[]{1, 0, 1, 4});
        map.put("GF", new int[]{2, 0, 1, 3});
        map.put("GG", new int[]{1, 0, 0, 0});
        map.put("GH", new int[]{3, 3, 3, 3});
        map.put("GI", new int[]{4, 4, 0, 0});
        map.put("GL", new int[]{2, 1, 1, 2});
        map.put("GM", new int[]{4, 3, 2, 4});
        map.put("GN", new int[]{3, 4, 4, 2});
        map.put("GP", new int[]{2, 1, 3, 4});
        map.put("GQ", new int[]{4, 4, 4, 0});
        map.put("GR", new int[]{1, 1, 0, 1});
        map.put("GT", new int[]{3, 2, 2, 2});
        map.put("GU", new int[]{1, 0, 2, 2});
        map.put("GW", new int[]{3, 4, 4, 3});
        map.put("GY", new int[]{3, 2, 1, 1});
        map.put("HK", new int[]{0, 2, 3, 4});
        map.put("HN", new int[]{3, 1, 3, 3});
        map.put("HR", new int[]{1, 1, 0, 1});
        map.put("HT", new int[]{4, 4, 4, 4});
        map.put("HU", new int[]{0, 1, 0, 0});
        map.put("ID", new int[]{2, 2, 2, 3});
        map.put("IE", new int[]{1, 0, 1, 1});
        map.put("IL", new int[]{1, 0, 2, 3});
        map.put("IM", new int[]{0, 0, 0, 1});
        map.put("IN", new int[]{2, 2, 4, 3});
        map.put("IO", new int[]{4, 4, 2, 3});
        map.put("IQ", new int[]{3, 3, 4, 2});
        map.put("IR", new int[]{3, 0, 2, 1});
        map.put("IS", new int[]{0, 1, 0, 0});
        map.put("IT", new int[]{1, 1, 1, 2});
        map.put("JE", new int[]{1, 0, 0, 1});
        map.put("JM", new int[]{3, 3, 3, 4});
        map.put("JO", new int[]{1, 2, 1, 1});
        map.put("JP", new int[]{0, 2, 0, 0});
        map.put("KE", new int[]{3, 4, 3, 3});
        map.put("KG", new int[]{2, 0, 2, 2});
        map.put("KH", new int[]{1, 0, 4, 3});
        map.put("KI", new int[]{4, 4, 4, 0});
        map.put("KM", new int[]{4, 3, 2, 4});
        map.put("KN", new int[]{1, 0, 2, 4});
        map.put("KP", new int[]{4, 2, 0, 2});
        map.put("KR", new int[]{0, 1, 0, 1});
        map.put("KW", new int[]{2, 3, 1, 2});
        map.put("KY", new int[]{3, 1, 2, 3});
        map.put("KZ", new int[]{1, 2, 2, 2});
        map.put("LA", new int[]{2, 2, 1, 1});
        map.put("LB", new int[]{3, 2, 0, 0});
        map.put("LC", new int[]{1, 1, 0, 0});
        map.put("LI", new int[]{0, 0, 1, 1});
        map.put("LK", new int[]{2, 0, 2, 3});
        map.put("LR", new int[]{3, 4, 4, 2});
        map.put("LS", new int[]{3, 3, 2, 2});
        map.put("LT", new int[]{0, 0, 0, 0});
        map.put("LU", new int[]{0, 0, 0, 0});
        map.put("LV", new int[]{0, 0, 0, 0});
        map.put("LY", new int[]{3, 3, 4, 3});
        map.put("MA", new int[]{3, 2, 3, 2});
        map.put("MC", new int[]{0, 4, 0, 0});
        map.put("MD", new int[]{1, 1, 0, 0});
        map.put("ME", new int[]{1, 3, 1, 2});
        map.put("MF", new int[]{2, 3, 1, 1});
        map.put("MG", new int[]{3, 4, 2, 3});
        map.put("MH", new int[]{4, 0, 2, 4});
        map.put("MK", new int[]{1, 0, 0, 0});
        map.put("ML", new int[]{4, 4, 2, 0});
        map.put("MM", new int[]{3, 3, 2, 2});
        map.put("MN", new int[]{2, 3, 1, 1});
        map.put("MO", new int[]{0, 0, 4, 4});
        map.put("MP", new int[]{0, 2, 1, 2});
        map.put("MQ", new int[]{2, 1, 1, 3});
        map.put("MR", new int[]{4, 2, 4, 4});
        map.put("MS", new int[]{1, 4, 3, 4});
        map.put("MT", new int[]{0, 0, 0, 0});
        map.put("MU", new int[]{2, 2, 4, 4});
        map.put("MV", new int[]{4, 3, 2, 4});
        map.put("MW", new int[]{3, 1, 1, 1});
        map.put("MX", new int[]{2, 4, 3, 3});
        map.put("MY", new int[]{2, 1, 3, 3});
        map.put("MZ", new int[]{3, 3, 3, 3});
        map.put("NA", new int[]{4, 3, 3, 3});
        map.put("NC", new int[]{2, 0, 4, 4});
        map.put("NE", new int[]{4, 4, 4, 4});
        map.put("NF", new int[]{1, 2, 2, 0});
        map.put("NG", new int[]{3, 3, 2, 2});
        map.put("NI", new int[]{3, 2, 4, 3});
        map.put("NL", new int[]{0, 2, 3, 2});
        map.put("NO", new int[]{0, 2, 1, 0});
        map.put("NP", new int[]{2, 2, 2, 2});
        map.put("NR", new int[]{4, 0, 3, 2});
        map.put("NZ", new int[]{0, 0, 1, 2});
        map.put("OM", new int[]{2, 3, 0, 2});
        map.put("PA", new int[]{1, 3, 3, 3});
        map.put("PE", new int[]{2, 4, 4, 4});
        map.put("PF", new int[]{2, 1, 1, 1});
        map.put("PG", new int[]{4, 3, 3, 2});
        map.put("PH", new int[]{3, 0, 3, 4});
        map.put("PK", new int[]{3, 2, 3, 2});
        map.put("PL", new int[]{1, 0, 1, 2});
        map.put("PM", new int[]{0, 2, 2, 0});
        map.put("PR", new int[]{2, 2, 2, 2});
        map.put("PS", new int[]{3, 3, 1, 4});
        map.put("PT", new int[]{1, 1, 0, 0});
        map.put("PW", new int[]{1, 1, 3, 0});
        map.put("PY", new int[]{2, 0, 3, 3});
        map.put("QA", new int[]{2, 3, 1, 1});
        map.put("RE", new int[]{1, 0, 2, 2});
        map.put("RO", new int[]{0, 1, 1, 2});
        map.put("RS", new int[]{1, 2, 0, 0});
        map.put("RU", new int[]{0, 1, 0, 1});
        map.put("RW", new int[]{4, 4, 4, 4});
        map.put("SA", new int[]{2, 2, 2, 1});
        map.put("SB", new int[]{4, 4, 4, 1});
        map.put("SC", new int[]{4, 2, 0, 1});
        map.put("SD", new int[]{4, 4, 4, 4});
        map.put("SE", new int[]{0, 1, 0, 0});
        map.put("SG", new int[]{1, 0, 3, 3});
        map.put("SH", new int[]{4, 2, 2, 2});
        map.put("SI", new int[]{0, 1, 0, 0});
        map.put("SJ", new int[]{2, 2, 2, 4});
        map.put("SK", new int[]{0, 1, 0, 0});
        map.put("SL", new int[]{4, 3, 3, 1});
        map.put("SM", new int[]{0, 0, 1, 2});
        map.put("SN", new int[]{4, 4, 4, 3});
        map.put("SO", new int[]{3, 4, 3, 4});
        map.put("SR", new int[]{2, 2, 2, 1});
        map.put("SS", new int[]{4, 4, 4, 4});
        map.put("ST", new int[]{2, 3, 1, 2});
        map.put("SV", new int[]{2, 2, 4, 4});
        map.put("SX", new int[]{2, 4, 1, 0});
        map.put("SY", new int[]{4, 3, 1, 1});
        map.put("SZ", new int[]{4, 4, 3, 4});
        map.put("TC", new int[]{1, 2, 1, 0});
        map.put("TD", new int[]{4, 4, 4, 3});
        map.put("TG", new int[]{3, 2, 1, 0});
        map.put("TH", new int[]{1, 3, 3, 3});
        map.put("TJ", new int[]{4, 4, 4, 4});
        map.put("TL", new int[]{4, 2, 4, 4});
        map.put("TM", new int[]{4, 2, 2, 2});
        map.put("TN", new int[]{2, 1, 1, 1});
        map.put("TO", new int[]{4, 3, 4, 4});
        map.put("TR", new int[]{1, 2, 1, 1});
        map.put("TT", new int[]{1, 3, 2, 4});
        map.put("TV", new int[]{4, 2, 3, 4});
        map.put("TW", new int[]{0, 0, 0, 0});
        map.put("TZ", new int[]{3, 4, 3, 3});
        map.put("UA", new int[]{0, 3, 1, 1});
        map.put("UG", new int[]{3, 2, 2, 3});
        map.put("US", new int[]{0, 1, 2, 2});
        map.put("UY", new int[]{2, 1, 2, 2});
        map.put("UZ", new int[]{2, 2, 3, 2});
        map.put("VA", new int[]{0, 2, 2, 2});
        map.put("VC", new int[]{2, 3, 0, 2});
        map.put("VE", new int[]{4, 4, 4, 4});
        map.put("VG", new int[]{3, 1, 2, 4});
        map.put("VI", new int[]{1, 4, 4, 3});
        map.put("VN", new int[]{0, 1, 3, 4});
        map.put("VU", new int[]{4, 0, 3, 3});
        map.put("WS", new int[]{3, 2, 4, 3});
        map.put("XK", new int[]{1, 2, 1, 0});
        map.put("YE", new int[]{4, 4, 4, 3});
        map.put("YT", new int[]{2, 2, 2, 3});
        map.put("ZA", new int[]{2, 3, 2, 2});
        map.put("ZM", new int[]{3, 2, 3, 3});
        map.put("ZW", new int[]{3, 3, 2, 3});
        return Collections.unmodifiableMap(map);
    }

    public void a(f fVar, h hVar, boolean z) {
    }

    public synchronized void b(f fVar, h hVar, boolean z) {
        if (z) {
            if (this.f == 0) {
                this.g = this.e.elapsedRealtime();
            }
            this.f++;
        }
    }

    public synchronized void d(f fVar, h hVar, boolean z, int i) {
        if (z) {
            this.h += (long) i;
        }
    }

    public synchronized void e(f fVar, h hVar, boolean z) {
        if (z) {
            e5.a.f(this.f > 0);
            long jElapsedRealtime = this.e.elapsedRealtime();
            int i = (int) (jElapsedRealtime - this.g);
            this.j += (long) i;
            long j = this.k;
            long j2 = this.h;
            this.k = j + j2;
            if (i > 0) {
                this.d.c((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                if (this.j >= 2000 || this.k >= 524288) {
                    this.l = (long) this.d.f(0.5f);
                }
                m(i, this.h, this.l);
                this.g = jElapsedRealtime;
                this.h = 0L;
            }
            this.f--;
        }
    }

    public synchronized long getBitrateEstimate() {
        return this.l;
    }

    @Nullable
    public q getTransferListener() {
        return this;
    }

    public final synchronized void n() {
        int iL;
        if (this.n) {
            iL = this.o;
        } else {
            Context context = this.a;
            iL = context == null ? 0 : h0.L(context);
        }
        if (this.i == iL) {
            return;
        }
        this.i = iL;
        if (iL != 1 && iL != 0 && iL != 8) {
            this.l = j(iL);
            long jElapsedRealtime = this.e.elapsedRealtime();
            m(this.f > 0 ? (int) (jElapsedRealtime - this.g) : 0, this.h, this.l);
            this.g = jElapsedRealtime;
            this.h = 0L;
            this.k = 0L;
            this.j = 0L;
            this.d.i();
        }
    }

    @Deprecated
    public k() {
        this(null, new SparseArray(), 2000, e5.b.a, false);
    }

    public static synchronized k k(Context context) {
        if (u == null) {
            u = new b(context).a();
        }
        return u;
    }

    public void c(c5.c.a aVar) {
        this.f27c.c(aVar);
    }

    public void f(Handler handler, c5.c.a aVar) {
        this.f27c.a(handler, aVar);
    }

    public final long j(int i) {
        Long l = this.f26b.get(i);
        if (l == null) {
            l = this.f26b.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final void m(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.m) {
            return;
        }
        this.m = j2;
        this.f27c.b(new j(i, j, j2));
    }

    public k(@Nullable Context context, SparseArray<Long> sparseArray, int i, e5.b bVar, boolean z) {
        this.a = context == null ? null : context.getApplicationContext();
        this.f26b = sparseArray;
        this.f27c = new e5.f<>();
        this.d = new y(i);
        this.e = bVar;
        int iL = context == null ? 0 : h0.L(context);
        this.i = iL;
        this.l = j(iL);
        if (context == null || !z) {
            return;
        }
        c.b(context).d(this);
    }
}
