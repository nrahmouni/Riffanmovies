package com.applovin.impl;

import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.mediation.MaxDebuggerUnifiedFlowActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class c3 extends d3 {
    private e3 a;
    private DataSetObserver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FrameLayout f98c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ListView f99d;
    private com.applovin.impl.a e;

    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            c3.this.a();
            c3 c3Var = c3.this;
            c3Var.b((Context) c3Var);
        }
    }

    public class b implements k2.a {
        public final /* synthetic */ com.applovin.impl.c a;

        public class a implements com.applovin.impl.d.b {
            public a() {
            }

            public void a(MaxDebuggerUnifiedFlowActivity maxDebuggerUnifiedFlowActivity) {
                maxDebuggerUnifiedFlowActivity.initialize(c3.this.a.t());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.c3$b$b, reason: collision with other inner class name */
        public class C0009b implements com.applovin.impl.d.b {
            public C0009b() {
            }

            public void a(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                maxDebuggerTcfInfoListActivity.initialize(c3.this.a.d(), c3.this.a.t());
            }
        }

        public class c implements com.applovin.impl.d.b {
            public c() {
            }

            public void a(MaxDebuggerTcfConsentStatusesListActivity maxDebuggerTcfConsentStatusesListActivity) {
                maxDebuggerTcfConsentStatusesListActivity.initialize(c3.this.a.d(), c3.this.a.t());
            }
        }

        public class d implements com.applovin.impl.d.b {
            public d() {
            }

            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(c3.this.a.f(), false, c3.this.a.t());
            }
        }

        public class e implements com.applovin.impl.d.b {
            public e() {
            }

            public void a(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                maxDebuggerTestLiveNetworkActivity.initialize(c3.this.a.k(), c3.this.a.w(), c3.this.a.t());
            }
        }

        public class f implements com.applovin.impl.d.b {
            public f() {
            }

            public void a(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                maxDebuggerTestModeNetworkActivity.initialize(c3.this.a.v(), c3.this.a.t());
            }
        }

        public class g implements com.applovin.impl.d.b {
            public g() {
            }

            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(c3.this.a.o(), true, c3.this.a.t());
            }
        }

        public class h implements com.applovin.impl.d.b {
            public final /* synthetic */ j2 a;

            public h(j2 j2Var) {
                this.a = j2Var;
            }

            public void a(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                maxDebuggerDetailActivity.initialize(((o3) this.a).r());
            }
        }

        public b(com.applovin.impl.c cVar) {
            this.a = cVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            int iB = d2Var.b();
            if (iB == e3.e.a.ordinal()) {
                a7.a(j2Var.c(), j2Var.b(), c3.this);
                return;
            }
            if (iB == e3.e.b.ordinal()) {
                if (c3.this.a.a(j2Var)) {
                    com.applovin.impl.d.a(c3.this, MaxDebuggerUnifiedFlowActivity.class, this.a, new a());
                    return;
                } else {
                    a7.a(j2Var.c(), j2Var.b(), c3.this);
                    return;
                }
            }
            if (iB == e3.e.c.ordinal()) {
                if (d2Var.a() != e3.d.a.ordinal()) {
                    if (d2Var.a() == e3.d.b.ordinal()) {
                        com.applovin.impl.d.a(c3.this, MaxDebuggerTcfConsentStatusesListActivity.class, this.a, new c());
                        return;
                    }
                    return;
                } else if (StringUtils.isValidString(c3.this.a.t().r0().j())) {
                    com.applovin.impl.d.a(c3.this, MaxDebuggerTcfInfoListActivity.class, this.a, new C0009b());
                    return;
                } else {
                    a7.a(j2Var.c(), j2Var.b(), c3.this);
                    return;
                }
            }
            if (iB != e3.e.d.ordinal()) {
                if ((iB == e3.e.f.ordinal() || iB == e3.e.e.ordinal() || iB == e3.e.g.ordinal()) && (j2Var instanceof o3)) {
                    com.applovin.impl.d.a(c3.this, MaxDebuggerDetailActivity.class, this.a, new h(j2Var));
                    return;
                }
                return;
            }
            if (d2Var.a() == e3.b.a.ordinal()) {
                if (c3.this.a.f().size() > 0) {
                    com.applovin.impl.d.a(c3.this, MaxDebuggerAdUnitsListActivity.class, this.a, new d());
                    return;
                } else {
                    a7.a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", c3.this);
                    return;
                }
            }
            if (d2Var.a() == e3.b.b.ordinal()) {
                if (c3.this.a.k().size() <= 0 && c3.this.a.w().size() <= 0) {
                    a7.a("Complete Integrations", "Please complete integrations in order to access this.", c3.this);
                    return;
                } else if (c3.this.a.t().s0().c()) {
                    a7.a("Restart Required", j2Var.b(), c3.this);
                    return;
                } else {
                    com.applovin.impl.d.a(c3.this, MaxDebuggerTestLiveNetworkActivity.class, this.a, new e());
                    return;
                }
            }
            if (d2Var.a() != e3.b.c.ordinal()) {
                if (d2Var.a() == e3.b.d.ordinal()) {
                    com.applovin.impl.d.a(c3.this, MaxDebuggerAdUnitsListActivity.class, this.a, new g());
                }
            } else if (!c3.this.a.t().s0().c()) {
                c3.this.getSdk().s0().a();
                a7.a("Restart Required", j2Var.b(), c3.this);
            } else if (c3.this.a.v().size() > 0) {
                com.applovin.impl.d.a(c3.this, MaxDebuggerTestModeNetworkActivity.class, this.a, new f());
            } else {
                a7.a("Complete Integrations", "Please complete integrations in order to access this.", c3.this);
            }
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.applovin");
        p0.startActivity(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Mediation Debugger");
        setContentView(R.layout.mediation_debugger_list_view);
        this.f98c = (FrameLayout) findViewById(android.R.id.content);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.f99d = listView;
        listView.setAdapter((ListAdapter) this.a);
    }

    private void b() {
        e3 e3Var = this.a;
        if (e3Var == null) {
            return;
        }
        String strP = e3Var.p();
        if (TextUtils.isEmpty(strP)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", strP);
        intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, Intent.createChooser(intent, null));
    }

    public com.applovin.impl.sdk.k getSdk() {
        e3 e3Var = this.a;
        if (e3Var != null) {
            return e3Var.t();
        }
        return null;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        b();
        return true;
    }

    public void setListAdapter(e3 e3Var, c cVar) {
        DataSetObserver dataSetObserver;
        e3 e3Var2 = this.a;
        if (e3Var2 != null && (dataSetObserver = this.b) != null) {
            e3Var2.unregisterDataSetObserver(dataSetObserver);
        }
        this.a = e3Var;
        this.b = new a();
        b((Context) this);
        this.a.registerDataSetObserver(this.b);
        this.a.a(new b(cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        com.applovin.impl.a aVar = this.e;
        if (aVar != null) {
            aVar.b();
            this.f98c.removeView(this.e);
            this.e = null;
        }
    }

    private void c() {
        a();
        com.applovin.impl.a aVar = new com.applovin.impl.a(this, 50, android.R.attr.progressBarStyleLarge);
        this.e = aVar;
        aVar.setColor(-3355444);
        this.f98c.addView(this.e, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f98c.bringChildToFront(this.e);
        this.e.a();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e3 e3Var = this.a;
        if (e3Var != null) {
            e3Var.unregisterDataSetObserver(this.b);
            this.a.a(null);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        e3 e3Var = this.a;
        if (e3Var != null && !e3Var.y()) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        a7.a(this.a.i(), this.a.h(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final Context context) {
        if (!StringUtils.isValidString(this.a.h()) || this.a.x()) {
            return;
        }
        this.a.b(true);
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.b9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(context);
            }
        });
    }
}
