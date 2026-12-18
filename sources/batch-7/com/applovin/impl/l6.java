package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerCmpNetworksListActivity;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class l6 extends d3 {
    private com.applovin.impl.sdk.k a;
    private k2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f54c = new ArrayList();
    private final List d = new ArrayList();
    private final List e = new ArrayList();
    private final List f = new ArrayList();
    private final List g = new ArrayList();

    public class a extends k2 {
        public a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.k2
        public List c(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? l6.this.c() : l6.this.a();
        }

        @Override // com.applovin.impl.k2
        public int d(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? d.values().length : c.values().length;
        }

        @Override // com.applovin.impl.k2
        public j2 e(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? new j4("IAB TCF Parameters") : new j4("CMP CONFIGURATION");
        }

        @Override // com.applovin.impl.k2
        public int b() {
            return e.values().length;
        }
    }

    public class b implements k2.a {
        public final /* synthetic */ m6 a;
        public final /* synthetic */ com.applovin.impl.sdk.k b;

        public class a implements com.applovin.impl.d.b {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public a(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            public void a(MaxDebuggerTcfStringActivity maxDebuggerTcfStringActivity) {
                maxDebuggerTcfStringActivity.initialize(this.a, this.b, b.this.b);
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.l6$b$b, reason: collision with other inner class name */
        public class C0007b implements com.applovin.impl.d.b {
            public C0007b() {
            }

            public void a(MaxDebuggerCmpNetworksListActivity maxDebuggerCmpNetworksListActivity) {
                maxDebuggerCmpNetworksListActivity.initialize(l6.this.e, l6.this.f, l6.this.f54c, l6.this.d, l6.this.g, b.this.b);
            }
        }

        public b(m6 m6Var, com.applovin.impl.sdk.k kVar) {
            this.a = m6Var;
            this.b = kVar;
        }

        @Override // com.applovin.impl.k2.a
        public void a(d2 d2Var, j2 j2Var) {
            String strA;
            String strC;
            if (d2Var.b() == e.IAB_TCF_PARAMETERS.ordinal()) {
                if (d2Var.a() == d.TC_STRING.ordinal()) {
                    strA = n4.v.a();
                    strC = this.a.j();
                } else {
                    strA = n4.w.a();
                    strC = this.a.c();
                }
                com.applovin.impl.d.a(l6.this, MaxDebuggerTcfStringActivity.class, this.b.e(), new a(strA, strC));
                return;
            }
            if (d2Var.a() == c.CONFIGURED_NETWORKS.ordinal()) {
                com.applovin.impl.d.a(l6.this, MaxDebuggerCmpNetworksListActivity.class, this.b.e(), new C0007b());
            } else {
                a7.a(j2Var.c(), j2Var.b(), l6.this);
            }
        }
    }

    public enum c {
        CMP_SDK_ID,
        CMP_SDK_VERSION,
        INSTRUCTIONS,
        CONFIGURED_NETWORKS
    }

    public enum d {
        GDPR_APPLIES,
        TC_STRING,
        AC_STRING
    }

    public enum e {
        IAB_TCF_PARAMETERS,
        CMP_CONFIGURATION
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("CMP (Consent Management Platform)");
        ((ListView) findViewById(R.id.listView)).setAdapter((ListAdapter) this.b);
    }

    private void a(List list) {
        boolean zB = this.a.r0().b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.f() == n6.a.a) {
                if (Boolean.TRUE.equals(n6Var.a())) {
                    a(n6Var, this.f54c);
                } else {
                    a(n6Var, this.e);
                }
            } else if (n6Var.f() != n6.a.b) {
                this.g.add(n6Var);
            } else if (!zB) {
                this.g.add(n6Var);
            } else if (Boolean.TRUE.equals(n6Var.a())) {
                a(n6Var, this.d);
            } else {
                a(n6Var, this.f);
            }
        }
    }

    private j2 b() {
        j2.b bVarA;
        String strA = n4.s.a();
        Integer numE = this.a.r0().e();
        if (StringUtils.isValidString(this.a.r0().d())) {
            bVarA = j2.a(j2.c.RIGHT_DETAIL);
        } else {
            j2.b bVarB = j2.a(j2.c.DETAIL).b("Unknown CMP SDK ID");
            bVarA = bVarB.a("Your integrated CMP might not be Google-certified. " + ("SharedPreferences value for key " + strA + " is " + numE + ".") + "\n\nIf you use Google AdMob or Google Ad Manager, make sure that the integrated CMP is included in the list of Google-certified CMPs at: https://support.google.com/admob/answer/13554116").a(R.drawable.applovin_ic_warning).b(i0.a(R.color.applovin_sdk_warningColor, this)).a(true);
        }
        bVarA.d(strA);
        bVarA.c(numE != null ? numE.toString() : "No value set");
        bVarA.c(numE != null ? -16777216 : -65536);
        return bVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List c() {
        ArrayList arrayList = new ArrayList(d.values().length);
        Integer numG = this.a.r0().g();
        String strJ = this.a.r0().j();
        String strC = this.a.r0().c();
        arrayList.add(a(n4.u.a(), numG));
        arrayList.add(a(n4.v.a(), strJ, !p6.b(strJ)));
        arrayList.add(a(n4.w.a(), strC, false));
        return arrayList;
    }

    public com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<n6> list, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        m6 m6VarR0 = kVar.r0();
        a(list);
        a aVar = new a(this);
        this.b = aVar;
        aVar.a(new b(m6VarR0, kVar));
        this.b.notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k2 k2Var = this.b;
        if (k2Var != null) {
            k2Var.a((k2.a) null);
        }
    }

    private void a(n6 n6Var, List list) {
        if (n6Var.d() != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (n6Var.d().equals(((n6) it.next()).d())) {
                    return;
                }
            }
        }
        list.add(n6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List a() {
        String str;
        ArrayList arrayList = new ArrayList(c.values().length);
        int size = this.e.size() + this.f.size();
        arrayList.add(b());
        arrayList.add(a(n4.t.a(), this.a.r0().f()));
        arrayList.add(j2.a(j2.c.DETAIL).d("To check which networks are missing from your CMP, first make sure that you have granted consent to all networks through your CMP flow. Then add the following networks to your CMP network list.").a());
        j2.b bVarD = j2.a(j2.c.RIGHT_DETAIL).d("Configured CMP Networks");
        if (size > 0) {
            str = "Missing " + size + " network(s)";
        } else {
            str = "";
        }
        arrayList.add(bVarD.c(str).c(size > 0 ? -65536 : -16777216).a(this).a(true).a());
        return arrayList;
    }

    private j2 a(String str, Integer num) {
        return j2.a(j2.c.RIGHT_DETAIL).d(str).c(num != null ? num.toString() : "No value set").c(num != null ? -16777216 : -65536).a();
    }

    private j2 a(String str, String str2, boolean z) {
        boolean zIsValidString = StringUtils.isValidString(str2);
        if (zIsValidString && str2.length() > 35) {
            str2 = str2.substring(0, 35) + "...";
        }
        j2.b bVarD = j2.a(j2.c.DETAIL).d(str);
        if (!zIsValidString) {
            str2 = "No value set";
        }
        j2.b bVarA = bVarD.c(str2).c(z ? -65536 : -16777216).a(zIsValidString);
        if (zIsValidString) {
            bVarA.a(this);
        }
        return bVarA.a();
    }
}
