package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class r7 implements vf {
    private int[] A;
    private int[] B;
    private int[] C;
    public int G;
    public String H;
    public String I;
    public Set<Integer> J;
    private yb K;
    private IronSourceSegment L;
    private rs M;
    private ISErrorListener N;
    private boolean l;
    private ca p;
    private com.ironsource.e q;
    private ArrayList<wb> r;
    private int t;
    private bi u;
    private Context v;
    private int[] z;
    public final int a = 1;
    public final int b = 100;
    public final int c = 5000;
    public final int d = 90000;
    public final int e = jk.a;
    public final int f = 5;
    public final String g = "supersonic_sdk.db";
    public final String h = "provider";
    public final String i = "placement";
    private final String j = je.N0;
    private final String k = je.Y0;
    private boolean m = false;
    private boolean n = false;
    private int o = -1;
    private boolean s = true;
    private int w = 100;
    private int x = 5000;
    private int y = 1;
    private Map<String, String> D = new HashMap();
    private Map<String, String> E = new HashMap();
    private String F = VersionInfo.MAVEN_GROUP;
    private final Object O = new Object();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r7.this.a();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ wb a;
        public final /* synthetic */ IronSource.AD_UNIT b;

        public b(wb wbVar, IronSource.AD_UNIT ad_unit) {
            this.a = wbVar;
            this.b = ad_unit;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a("eventSessionId", r7.this.u.b());
            this.a.a("essn", Integer.valueOf(r7.this.u.c()));
            String connectionType = IronSourceUtils.getConnectionType(r7.this.v);
            if (r7.this.g(this.a)) {
                this.a.a(og.G, connectionType);
            }
            if (r7.this.a(connectionType, this.a)) {
                wb wbVar = this.a;
                wbVar.a(r7.this.b(wbVar));
            }
            String strD = x8.d(r7.this.v);
            if (strD != null) {
                this.a.a("rawConnectionType", strD);
            }
            int iA = r7.this.a(this.a.c(), this.b);
            if (iA != e.NOT_SUPPORTED.a()) {
                this.a.a(com.ironsource.mediationsdk.d.w, Integer.valueOf(iA));
            }
            r7.this.a(this.a, com.ironsource.sdk.controller.f.b.f);
            r7.this.a(this.a, "ext1");
            if (!r7.this.E.isEmpty()) {
                for (Map.Entry entry : r7.this.E.entrySet()) {
                    if (!this.a.b().has((String) entry.getKey()) && entry.getKey() != "eventId" && entry.getKey() != "timestamp") {
                        this.a.a((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (r7.this.i(this.a)) {
                if (r7.this.h(this.a) && !r7.this.e(this.a)) {
                    this.a.a("sessionDepth", Integer.valueOf(r7.this.c(this.a)));
                }
                if (r7.this.j(this.a)) {
                    r7.this.f(this.a);
                }
                long jA = r7.this.u.a();
                if (jA > 0) {
                    this.a.a(js.a.c, Long.valueOf(jA));
                }
                IronLog.EVENT.verbose(this.a.toString());
                r7.this.r.add(this.a);
                r7.d(r7.this);
            }
            r7 r7Var = r7.this;
            boolean zA = r7Var.a(r7Var.B) ? r7.this.a(this.a.c(), r7.this.B) : r7.this.d(this.a);
            if (!r7.this.m && zA) {
                r7.this.m = true;
            }
            if (r7.this.p != null) {
                if (r7.this.g()) {
                    r7.this.f();
                    return;
                }
                r7 r7Var2 = r7.this;
                if (r7Var2.b((ArrayList<wb>) r7Var2.r) || zA) {
                    r7.this.a();
                }
            }
        }
    }

    public class c implements wf {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(wf.a aVar) {
            try {
                if (aVar.c()) {
                    ArrayList arrayListA = r7.this.p.a(r7.this.I);
                    r7.this.t = arrayListA.size() + r7.this.r.size();
                } else {
                    IronLog.INTERNAL.error("Failed to send events. Saving them back to storage.");
                    r7.this.a(r7.this.a(aVar.b(), aVar.a()));
                }
            } catch (Exception e) {
                n9.d().a(e);
                if (r7.this.N != null) {
                    r7.this.N.onError(new IllegalStateException("Error on sending data ", e));
                }
            }
            a(aVar.b());
        }

        @Override // com.ironsource.wf
        public synchronized void a(wf.a aVar) {
            r7.this.K.a(new d10(this, aVar));
        }

        public void a(ArrayList<wb> arrayList) {
            if (arrayList != null) {
                try {
                    arrayList.clear();
                } catch (Exception e) {
                    n9.d().a(e);
                    IronLog.INTERNAL.error("clearData exception: " + e.getMessage());
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r7.this.f();
        }
    }

    public enum e {
        NOT_SUPPORTED(-1),
        INTERSTITIAL(2),
        REWARDED_VIDEO(3),
        NATIVE_AD(4),
        BANNER(8);

        private int a;

        e(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i, IronSource.AD_UNIT ad_unit) {
        e eVar;
        int iA = e.NOT_SUPPORTED.a();
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO || ((i >= 1000 && i < 2000) || (i >= 91000 && i < 92000))) {
            eVar = e.REWARDED_VIDEO;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL || ((i >= 2000 && i < 3000) || (i >= 92000 && i < 93000))) {
            eVar = e.INTERSTITIAL;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER || ((i >= 3000 && i < 4000) || (i >= 93000 && i < 94000))) {
            eVar = e.BANNER;
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD && ((i < 4000 || i >= 5000) && (i < 94000 || i >= 95000))) {
                return iA;
            }
            eVar = e.NATIVE_AD;
        }
        return eVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<wb> a(ArrayList<wb> arrayList, String str) {
        String strA = a(str, jk.a);
        Iterator<wb> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(strA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        synchronized (this.O) {
            this.p.a(this.r, this.I);
            this.r.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(wb wbVar, String str) {
        a(wbVar, str, jk.a);
    }

    private void a(wb wbVar, String str, int i) {
        JSONObject jSONObjectB = wbVar.b();
        if (jSONObjectB == null || !jSONObjectB.has(str)) {
            return;
        }
        try {
            wbVar.a(str, a(jSONObjectB.optString(str, null), i));
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    private void a(JSONObject jSONObject) {
        try {
            IronSourceSegment ironSourceSegment = this.L;
            if (ironSourceSegment != null) {
                if (ironSourceSegment.getAge() > 0) {
                    jSONObject.put("age", this.L.getAge());
                }
                if (!TextUtils.isEmpty(this.L.getGender())) {
                    jSONObject.put("gen", this.L.getGender());
                }
                if (this.L.getLevel() > 0) {
                    jSONObject.put("lvl", this.L.getLevel());
                }
                if (this.L.getIsPaying() != null) {
                    jSONObject.put("pay", this.L.getIsPaying().get());
                }
                if (this.L.getIapt() > 0.0d) {
                    jSONObject.put("iapt", this.L.getIapt());
                }
                if (this.L.getUcd() > 0) {
                    jSONObject.put("ucd", this.L.getUcd());
                }
            }
            rs rsVar = this.M;
            if (rsVar != null) {
                String strB = rsVar.b();
                if (!TextUtils.isEmpty(strB)) {
                    jSONObject.put("segmentId", strB);
                }
                JSONObject jSONObjectA = this.M.a();
                Iterator<String> itKeys = jSONObjectA.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectA.get(next));
                }
            }
        } catch (JSONException e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i, int[] iArr) {
        if (!a(iArr)) {
            return false;
        }
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(String str, wb wbVar) {
        if (str.equalsIgnoreCase("none")) {
            return a(this.C) ? a(wbVar.c(), this.C) : this.J.contains(Integer.valueOf(wbVar.c()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized int b(wb wbVar) {
        return wbVar.c() + 90000;
    }

    private void b(String str) {
        com.ironsource.e eVar = this.q;
        if (eVar == null || !eVar.c().equals(str)) {
            this.q = dc.a(str, this.G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(ArrayList<wb> arrayList) {
        return arrayList != null && arrayList.size() >= this.y;
    }

    public static /* synthetic */ int d(r7 r7Var) {
        int i = r7Var.t;
        r7Var.t = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(wb wbVar) {
        JSONObject jSONObjectB = wbVar.b();
        if (jSONObjectB == null) {
            return false;
        }
        return jSONObjectB.has("sessionDepth");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        ArrayList arrayListA;
        try {
            this.m = false;
            ArrayList arrayList = new ArrayList();
            try {
                synchronized (this.O) {
                    arrayListA = this.p.a(this.I);
                    this.p.b(this.I);
                }
                ac.c cVar = new ac.c(new ac.a(arrayListA, this.r), this.x);
                this.p.a(cVar.a(), this.I);
                arrayList.addAll(cVar.b());
            } catch (Throwable th) {
                n9.d().a(th);
                IronLog.INTERNAL.error("CombinedEventList exception: " + th.getMessage());
                ISErrorListener iSErrorListener = this.N;
                if (iSErrorListener != null) {
                    iSErrorListener.onError(new IllegalStateException("Combined event exception: ", th));
                }
                arrayList.clear();
                arrayList.addAll(this.r);
            }
            if (arrayList.size() > 0) {
                this.r.clear();
                this.t = 0;
                JSONObject jSONObjectB = ge.a().b();
                try {
                    a(jSONObjectB);
                    String strB = b();
                    if (!TextUtils.isEmpty(strB)) {
                        jSONObjectB.put(je.N0, strB);
                    }
                    String strN = com.ironsource.mediationsdk.p.j().n();
                    if (!TextUtils.isEmpty(strN)) {
                        jSONObjectB.put(je.Y0, strN);
                    }
                    Map<String, String> mapC = c();
                    if (!mapC.isEmpty()) {
                        for (Map.Entry<String, String> entry : mapC.entrySet()) {
                            if (!jSONObjectB.has(entry.getKey())) {
                                jSONObjectB.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    JSONObject jSONObjectA = new fc().a();
                    Iterator<String> itKeys = jSONObjectA.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectB.put(next, jSONObjectA.get(next));
                    }
                } catch (Throwable th2) {
                    n9.d().a(th2);
                    IronLog.INTERNAL.error("Exception while building the event general properties: " + th2.getMessage());
                }
                String strA = this.q.a(arrayList, jSONObjectB);
                if (TextUtils.isEmpty(strA)) {
                    IronLog.INTERNAL.error("Failed to parse events.");
                    ISErrorListener iSErrorListener2 = this.N;
                    if (iSErrorListener2 != null) {
                        iSErrorListener2.onError(new IllegalStateException("Event parse failed"));
                        return;
                    }
                    return;
                }
                if (this.n) {
                    try {
                        strA = Base64.encodeToString(bk.a(strA, this.o), 0);
                    } catch (Exception e2) {
                        n9.d().a(e2);
                        ISErrorListener iSErrorListener3 = this.N;
                        if (iSErrorListener3 != null) {
                            iSErrorListener3.onError(new IllegalStateException("Error on compression: ", e2));
                        }
                    }
                }
                bu.a.a(new gc(new c(), strA, this.q.b(), arrayList));
            }
        } catch (Throwable th3) {
            n9.d().a(th3);
            IronLog.INTERNAL.error("Send event exception: " + th3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return (this.t >= this.w || this.m) && this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(wb wbVar) {
        if (wbVar == null) {
            return false;
        }
        if (a(this.z)) {
            return true ^ a(wbVar.c(), this.z);
        }
        if (a(this.A)) {
            return a(wbVar.c(), this.A);
        }
        return true;
    }

    public String a(String str, int i) {
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    @Override // com.ironsource.vf
    public void a(int i) {
        if (i > 0) {
            this.x = i;
        }
    }

    public synchronized void a(Context context, IronSourceSegment ironSourceSegment) {
        String defaultEventsFormatterType = IronSourceUtils.getDefaultEventsFormatterType(context, this.I, this.H);
        this.H = defaultEventsFormatterType;
        b(defaultEventsFormatterType);
        this.q.a(IronSourceUtils.getDefaultEventsURL(context, this.I, null));
        this.p = ca.a(context, "supersonic_sdk.db", 5);
        this.K.a(new a());
        this.z = IronSourceUtils.getDefaultOptOutEvents(context, this.I);
        this.A = IronSourceUtils.getDefaultOptInEvents(context, this.I);
        this.B = IronSourceUtils.getDefaultTriggerEvents(context, this.I);
        this.C = IronSourceUtils.getDefaultNonConnectivityEvents(context, this.I);
        this.L = ironSourceSegment;
        this.v = context;
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.L = ironSourceSegment;
    }

    public void a(ISErrorListener iSErrorListener) {
        this.N = iSErrorListener;
    }

    public synchronized void a(rs rsVar) {
        this.M = rsVar;
    }

    @Override // com.ironsource.vf
    public synchronized void a(wb wbVar) {
        a(wbVar, (IronSource.AD_UNIT) null);
    }

    public synchronized void a(wb wbVar, IronSource.AD_UNIT ad_unit) {
        if (wbVar != null) {
            if (this.s) {
                this.K.a(new b(wbVar, ad_unit));
            }
        }
    }

    public void a(Runnable runnable) {
        this.K.a(runnable);
    }

    public void a(String str) {
        this.F = str;
    }

    @Override // com.ironsource.vf
    public void a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.H = str;
        IronSourceUtils.saveDefaultEventsFormatterType(context, this.I, str);
        b(str);
    }

    public void a(ArrayList<wb> arrayList) {
        if (arrayList != null) {
            synchronized (this.O) {
                this.p.a(arrayList, this.I);
                this.t = this.p.a(this.I).size() + this.r.size();
            }
        }
    }

    public void a(Map<String, String> map) {
        this.D.putAll(map);
    }

    public void a(Map<String, Object> map, int i, String str) {
        map.put("auctionTrials", Integer.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        map.put("auctionFallback", str);
    }

    @Override // com.ironsource.vf
    public void a(boolean z) {
        this.n = z;
    }

    @Override // com.ironsource.vf
    public void a(int[] iArr, Context context) {
        this.A = iArr;
        IronSourceUtils.saveDefaultOptInEvents(context, this.I, iArr);
    }

    public String b() {
        return this.F;
    }

    @Override // com.ironsource.vf
    public void b(int i) {
        if (i > 0) {
            this.w = i;
        }
    }

    @Override // com.ironsource.vf
    public void b(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ironsource.e eVar = this.q;
        if (eVar != null) {
            eVar.a(str);
        }
        IronSourceUtils.saveDefaultEventsURL(context, this.I, str);
    }

    public void b(Map<String, String> map) {
        this.E.putAll(map);
    }

    @Override // com.ironsource.vf
    public void b(boolean z) {
        this.s = z;
    }

    @Override // com.ironsource.vf
    public void b(int[] iArr, Context context) {
        this.B = iArr;
        IronSourceUtils.saveDefaultTriggerEvents(context, this.I, iArr);
    }

    public abstract int c(wb wbVar);

    public Map<String, String> c() {
        return this.D;
    }

    @Override // com.ironsource.vf
    public void c(int i) {
        if (i > 0) {
            this.y = i;
        }
    }

    public void c(boolean z) {
        this.l = z;
    }

    @Override // com.ironsource.vf
    public void c(int[] iArr, Context context) {
        this.z = iArr;
        IronSourceUtils.saveDefaultOptOutEvents(context, this.I, iArr);
    }

    public abstract void d();

    @Override // com.ironsource.vf
    public void d(int i) {
        this.o = i;
    }

    @Override // com.ironsource.vf
    public void d(int[] iArr, Context context) {
        this.C = iArr;
        IronSourceUtils.saveDefaultNonConnectivityEvents(context, this.I, iArr);
    }

    public abstract boolean d(wb wbVar);

    public abstract String e(int i);

    public void e() {
        this.r = new ArrayList<>();
        this.t = 0;
        this.q = dc.a(this.H, this.G);
        yb ybVar = new yb(this.I + "EventThread");
        this.K = ybVar;
        ybVar.start();
        this.K.a();
        this.u = qm.S().h();
        this.J = new HashSet();
        d();
    }

    public int f(int i) {
        return a(i, (IronSource.AD_UNIT) null);
    }

    public abstract void f(wb wbVar);

    public boolean g(wb wbVar) {
        return (wbVar.c() == 40 || wbVar.c() == 41 || wbVar.c() == 50 || wbVar.c() == 51 || wbVar.c() == 52) ? false : true;
    }

    public void h() {
        this.K.a(new d());
    }

    public boolean h(wb wbVar) {
        return (wbVar.c() == 14 || wbVar.c() == 114 || wbVar.c() == 514 || wbVar.c() == 515 || wbVar.c() == 516 || wbVar.c() == 140 || wbVar.c() == 40 || wbVar.c() == 41 || wbVar.c() == 50 || wbVar.c() == 51 || wbVar.c() == 52) ? false : true;
    }

    public abstract boolean j(wb wbVar);
}
