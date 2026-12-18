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
public abstract class r6 extends d3 {
    private com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2 f160c;
    private List d;
    private ListView e;

    public class a extends k2 {
        public final /* synthetic */ List e;

        public int b() {
            return 1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.e = list;
        }

        public j2 a() {
            return new j2.b(j2.c.c).d("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        public List c(int i) {
            return r6.this.d;
        }

        public int d(int i) {
            return this.e.size();
        }

        public j2 e(int i) {
            return new j4("TEST MODE NETWORKS");
        }
    }

    public class b implements k2.a {
        public final /* synthetic */ List a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.applovin.impl.sdk.k f161b;

        public b(List list, com.applovin.impl.sdk.k kVar) {
            this.a = list;
            this.f161b = kVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            List listU = ((v2) this.a.get(d2Var.a())).u();
            if (listU.equals(this.f161b.s0().b())) {
                this.f161b.s0().a((List) null);
            } else {
                this.f161b.s0().a(listU);
            }
            r6.this.f160c.notifyDataSetChanged();
        }
    }

    public class c extends o3 {
        public final /* synthetic */ v2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(v2 v2Var, Context context, v2 v2Var2) {
            super(v2Var, context);
            this.p = v2Var2;
        }

        public int d() {
            if (this.p.u().equals(r6.this.a.s0().b())) {
                return R.drawable.applovin_ic_check_mark_borderless;
            }
            return 0;
        }

        public int e() {
            if (this.p.u().equals(r6.this.a.s0().b())) {
                return -16776961;
            }
            return super.e();
        }

        public SpannedString k() {
            int i;
            if (o()) {
                i = -16777216;
            } else {
                i = -7829368;
            }
            return StringUtils.createSpannedString(this.p.g(), i, 18, 1);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Test Mode Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.e = listView;
        listView.setAdapter((ListAdapter) this.f160c);
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v2 v2Var = (v2) it.next();
            arrayList.add(new c(v2Var, this, v2Var));
        }
        return arrayList;
    }

    public com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<v2> list, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.f159b = list;
        this.d = a(list);
        a aVar = new a(this, list);
        this.f160c = aVar;
        aVar.a(new b(list, kVar));
        this.f160c.notifyDataSetChanged();
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.d = a(this.f159b);
        this.f160c.notifyDataSetChanged();
    }

    public r6() {
        ((d3) this).communicatorTopics.add("network_sdk_version_updated");
    }
}
