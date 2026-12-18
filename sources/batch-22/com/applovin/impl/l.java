package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class l extends k2 {
    private final m e;
    private final n f;
    private final v7 g;
    private final String h;
    private final List i;
    private final List j;
    private final List k;

    public enum a {
        INFO,
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public class b extends o3 {
        private final v7 p;

        public int g() {
            return -12303292;
        }

        public b(v7 v7Var, String str, boolean z) {
            super(v7Var.b().d(), ((k2) l.this).a);
            this.p = v7Var;
            ((j2) this).c = StringUtils.createSpannedString(v7Var.b().a(), ViewCompat.MEASURED_STATE_MASK, 18, 1);
            ((j2) this).d = !TextUtils.isEmpty(str) ? new SpannedString(str) : null;
            ((j2) this).b = z;
        }

        public boolean o() {
            return ((j2) this).b;
        }

        public v7 v() {
            return this.p;
        }
    }

    public int d(int i) {
        if (i == a.INFO.ordinal()) {
            return this.i.size();
        }
        return i == a.BIDDERS.ordinal() ? this.j.size() : this.k.size();
    }

    public j2 e(int i) {
        if (i == a.INFO.ordinal()) {
            return new j4("INFO");
        }
        return i == a.BIDDERS.ordinal() ? new j4("BIDDERS") : new j4("WATERFALL");
    }

    private List h() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(g());
        arrayList.add(d());
        if (this.f.b() != null) {
            arrayList.add(f());
        }
        if (this.g != null) {
            arrayList.add(i());
        }
        return arrayList;
    }

    private List l() {
        v7 v7Var = this.g;
        if (v7Var != null && v7Var.d()) {
            return new ArrayList();
        }
        List<v7> listE = this.f.e();
        ArrayList arrayList = new ArrayList(listE.size());
        for (v7 v7Var2 : listE) {
            v7 v7Var3 = this.g;
            if (v7Var3 == null || v7Var3.b().c().equals(v7Var2.b().c())) {
                arrayList.add(new b(v7Var2, null, this.g == null));
                for (p3 p3Var : v7Var2.c()) {
                    arrayList.add(j2.a().d(p3Var.a()).c(p3Var.b()).b(true).a());
                }
            }
        }
        return arrayList;
    }

    public int b() {
        return a.COUNT.ordinal();
    }

    public List c(int i) {
        if (i == a.INFO.ordinal()) {
            return this.i;
        }
        return i == a.BIDDERS.ordinal() ? this.j : this.k;
    }

    public n j() {
        return this.f;
    }

    public String k() {
        return this.h;
    }

    public l(m mVar, n nVar, v7 v7Var, Context context) {
        n nVarF;
        String strD;
        super(context);
        this.e = mVar;
        this.g = v7Var;
        if (nVar != null) {
            nVarF = nVar;
        } else {
            nVarF = mVar.f();
        }
        this.f = nVarF;
        if (nVar != null) {
            strD = nVar.c();
        } else {
            strD = mVar.d();
        }
        this.h = strD;
        this.i = h();
        this.j = e();
        this.k = l();
        notifyDataSetChanged();
    }

    private j2 f() {
        return j2.a().d("AB Test Experiment Name").c(j().b()).a();
    }

    private j2 g() {
        return j2.a().d("ID").c(this.e.c()).a();
    }

    private j2 i() {
        return j2.a().d("Selected Network").c(this.g.b().a()).a();
    }

    private j2 d() {
        return j2.a().d("Ad Format").c(this.e.b()).a();
    }

    private List e() {
        v7 v7Var = this.g;
        if (v7Var != null && !v7Var.d()) {
            return new ArrayList();
        }
        List<v7> listA = this.f.a();
        ArrayList arrayList = new ArrayList(listA.size());
        for (v7 v7Var2 : listA) {
            v7 v7Var3 = this.g;
            if (v7Var3 == null || v7Var3.b().c().equals(v7Var2.b().c())) {
                arrayList.add(new b(v7Var2, v7Var2.a() != null ? v7Var2.a().a() : "", this.g == null));
            }
        }
        return arrayList;
    }
}
