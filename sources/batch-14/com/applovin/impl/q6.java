package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class q6 extends d3 {
    private com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f141c;
    private k2 d;
    private List e;
    private List f;
    private ListView g;

    public class a extends k2 {
        public a(Context context) {
            super(context);
        }

        public j2 a() {
            return new j2.b(j2.c.c).d("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        public int b() {
            return c.COUNT.ordinal();
        }

        public List c(int i) {
            return i == c.BIDDERS.ordinal() ? q6.this.e : q6.this.f;
        }

        public int d(int i) {
            return i == c.BIDDERS.ordinal() ? q6.this.e.size() : q6.this.f.size();
        }

        public j2 e(int i) {
            return i == c.BIDDERS.ordinal() ? new j4("BIDDERS") : new j4("WATERFALL");
        }
    }

    public class b extends o3 {
        public final /* synthetic */ m2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(v2 v2Var, Context context, m2 m2Var) {
            super(v2Var, context);
            this.p = m2Var;
        }

        public int d() {
            if (q6.this.a.s0().b() == null || !q6.this.a.s0().b().equals(this.p.b())) {
                return 0;
            }
            return R.drawable.applovin_ic_check_mark_borderless;
        }

        public int e() {
            if (q6.this.a.s0().b() == null || !q6.this.a.s0().b().equals(this.p.b())) {
                return super.e();
            }
            return -16776961;
        }

        public SpannedString k() {
            int i;
            if (o()) {
                i = -16777216;
            } else {
                i = -7829368;
            }
            return StringUtils.createSpannedString(this.p.a(), i, 18, 1);
        }
    }

    public enum c {
        BIDDERS,
        WATERFALL,
        COUNT
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Live Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.g = listView;
        listView.setAdapter((ListAdapter) this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.k kVar, d2 d2Var, j2 j2Var) {
        List listB = a(d2Var).b();
        if (listB.equals(kVar.s0().b())) {
            kVar.s0().a((List) null);
        } else {
            kVar.s0().a(listB);
        }
        this.d.notifyDataSetChanged();
    }

    public com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<m2> list, List<m2> list2, final com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.f140b = list;
        this.f141c = list2;
        this.e = a(list);
        this.f = a(list2);
        a aVar = new a(this);
        this.d = aVar;
        aVar.a(new k2.a() { // from class: com.applovin.impl.pc
            public final void a(d2 d2Var, j2 j2Var) {
                this.a.a(kVar, d2Var, j2Var);
            }
        });
        this.d.notifyDataSetChanged();
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.e = a(this.f140b);
        this.f = a(this.f141c);
        this.d.c();
    }

    public q6() {
        ((d3) this).communicatorTopics.add("network_sdk_version_updated");
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m2 m2Var = (m2) it.next();
            arrayList.add(new b(m2Var.d(), this, m2Var));
        }
        return arrayList;
    }

    private m2 a(d2 d2Var) {
        if (d2Var.b() == c.BIDDERS.ordinal()) {
            return (m2) this.f140b.get(d2Var.a());
        }
        return (m2) this.f141c.get(d2Var.a());
    }
}
