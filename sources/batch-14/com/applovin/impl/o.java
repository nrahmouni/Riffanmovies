package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallSegmentsActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class o extends d3 {
    private m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.applovin.impl.sdk.k f94b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2 f95c;

    public class a extends k2 {
        public final /* synthetic */ m e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, m mVar) {
            super(context);
            this.e = mVar;
        }

        public int b() {
            return this.e.g().size();
        }

        public List c(int i) {
            ArrayList arrayList = new ArrayList();
            n nVar = (n) this.e.g().get(i);
            arrayList.add(o.this.c(nVar.c()));
            if (nVar.b() != null) {
                arrayList.add(o.this.a("AB Test Experiment Name", nVar.b()));
            }
            x7 x7VarD = nVar.d();
            o oVar = o.this;
            arrayList.add(oVar.a("Device ID Targeting", oVar.a(x7VarD.a())));
            o oVar2 = o.this;
            arrayList.add(oVar2.a("Device Type Targeting", oVar2.b(x7VarD.b())));
            if (x7VarD.c() != null) {
                arrayList.add(o.this.a(x7VarD.c()));
            }
            return arrayList;
        }

        public int d(int i) {
            n nVar = (n) this.e.g().get(i);
            return (nVar.b() != null ? 1 : 0) + 3 + (nVar.d().c() == null ? 0 : 1);
        }

        public j2 e(int i) {
            if (i == b.TARGETED_WATERFALL.ordinal()) {
                return new j4("TARGETED WATERFALL FOR CURRENT DEVICE");
            }
            return i == b.OTHER_WATERFALLS.ordinal() ? new j4("OTHER WATERFALLS") : new j4("");
        }
    }

    public enum b {
        TARGETED_WATERFALL,
        OTHER_WATERFALLS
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
        setTitle(this.a.d());
        ListView listView = (ListView) findViewById(R.id.listView);
        listView.setAdapter((ListAdapter) this.f95c);
        listView.setDividerHeight(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        if (str.equals("phone")) {
            return "Phones";
        }
        return str.equals("tablet") ? "Tablets" : "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 c(String str) {
        return j2.a(j2.c.f).b(StringUtils.createSpannedString(str, -16777216, 18, 1)).a(this).a(true).a();
    }

    public com.applovin.impl.sdk.k getSdk() {
        return this.f94b;
    }

    public void initialize(final m mVar, final com.applovin.impl.sdk.k kVar) {
        this.a = mVar;
        this.f94b = kVar;
        a aVar = new a(this, mVar);
        this.f95c = aVar;
        aVar.a(new k2.a() { // from class: com.applovin.impl.sb
            public final void a(d2 d2Var, j2 j2Var) {
                this.a.a(kVar, mVar, d2Var, j2Var);
            }
        });
        this.f95c.notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k2 k2Var = this.f95c;
        if (k2Var != null) {
            k2Var.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.k kVar, m mVar, d2 d2Var, j2 j2Var) {
        if (d2Var.a() == 0) {
            d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new tb(mVar, d2Var, kVar));
        } else {
            d.a(this, MaxDebuggerWaterfallSegmentsActivity.class, kVar.e(), new ub(mVar, d2Var, kVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(m mVar, d2 d2Var, com.applovin.impl.sdk.k kVar, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(mVar, (n) mVar.g().get(d2Var.b()), null, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(m mVar, d2 d2Var, com.applovin.impl.sdk.k kVar, MaxDebuggerWaterfallSegmentsActivity maxDebuggerWaterfallSegmentsActivity) {
        n nVar = (n) mVar.g().get(d2Var.b());
        maxDebuggerWaterfallSegmentsActivity.initialize(nVar.c(), nVar.d().c(), kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 a(String str, String str2) {
        return j2.a(j2.c.f).d(str).c(str2).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 a(List list) {
        return j2.a(j2.c.e).d("Segment Targeting").a(StringUtils.createSpannedString(list.size() + " segment group(s)", -7829368, 14)).a(this).a(true).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if (str.equals("idfa")) {
            return "IDFA Only";
        }
        return str.equals("dnt") ? "No IDFA Only" : "All";
    }
}
