package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class h0 extends d3 {
    private com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k2 f68b;

    public class a extends k2 {
        public final /* synthetic */ List e;
        public final /* synthetic */ List f;
        public final /* synthetic */ List g;
        public final /* synthetic */ List h;
        public final /* synthetic */ List i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list, List list2, List list3, List list4, List list5) {
            super(context);
            this.e = list;
            this.f = list2;
            this.g = list3;
            this.h = list4;
            this.i = list5;
        }

        public List c(int i) {
            List list;
            boolean z = true;
            if (i == c.MISSING_TC_NETWORKS.ordinal()) {
                list = this.e;
            } else if (i == c.MISSING_AC_NETWORKS.ordinal()) {
                list = this.f;
            } else {
                if (i == c.LISTED_TC_NETWORKS.ordinal()) {
                    list = this.g;
                } else {
                    list = i == c.LISTED_AC_NETWORKS.ordinal() ? this.h : this.i;
                }
                z = false;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(h0.this.a((n6) it.next(), z));
            }
            return arrayList;
        }

        public int d(int i) {
            if (i == c.MISSING_TC_NETWORKS.ordinal()) {
                return this.e.size();
            }
            if (i == c.MISSING_AC_NETWORKS.ordinal()) {
                return this.f.size();
            }
            if (i == c.LISTED_TC_NETWORKS.ordinal()) {
                return this.g.size();
            }
            return i == c.LISTED_AC_NETWORKS.ordinal() ? this.h.size() : this.i.size();
        }

        public j2 e(int i) {
            if (i == c.MISSING_TC_NETWORKS.ordinal()) {
                return new j4("MISSING TCF VENDORS (TC STRING)");
            }
            if (i == c.MISSING_AC_NETWORKS.ordinal()) {
                return new j4("MISSING ATP NETWORKS (AC STRING)");
            }
            if (i == c.LISTED_TC_NETWORKS.ordinal()) {
                return new j4("LISTED TCF VENDORS (TC STRING)");
            }
            return i == c.LISTED_AC_NETWORKS.ordinal() ? new j4("LISTED ATP NETWORKS (AC STRING)") : new j4("NON-CONFIGURABLE NETWORKS");
        }

        public int b() {
            return c.values().length;
        }
    }

    public class b implements k2.a {
        public b() {
        }

        public void a(d2 d2Var, j2 j2Var) {
            a7.a(j2Var.c(), j2Var.b(), h0.this);
        }
    }

    public enum c {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    @Override // com.applovin.impl.d3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(R.id.listView)).setAdapter((ListAdapter) this.f68b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 a(n6 n6Var, boolean z) {
        j2.b bVarA = j2.a();
        boolean zB = this.a.r0().b();
        n6.a aVarF = n6Var.f();
        n6.a aVar = n6.a.a;
        if (aVarF == aVar || (n6Var.f() == n6.a.b && zB)) {
            String strC = n6Var.c();
            String str = n6Var.f() == aVar ? "IAB Vendor ID: " : "Google ATP ID: ";
            bVarA.d(strC).d(z ? -65536 : ViewCompat.MEASURED_STATE_MASK).b(strC).a(str + n6Var.d()).a(true);
        } else {
            bVarA.d(n6Var.b());
        }
        return bVarA.a();
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<n6> list, List<n6> list2, List<n6> list3, List<n6> list4, List<n6> list5, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        a aVar = new a(this, list, list2, list3, list4, list5);
        this.f68b = aVar;
        aVar.a(new b());
        this.f68b.notifyDataSetChanged();
    }
}
