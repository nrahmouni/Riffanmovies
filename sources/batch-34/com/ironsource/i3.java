package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i3 implements j3 {
    private final String a;
    private final String b;
    private final IronSource.AD_UNIT c;
    private final boolean d;
    private final boolean e;
    private final boolean f;

    public static final class a {
        public static final a a = new a();
        public static final int b = 1;
        public static final int c = 1;
        public static final int d = 1;

        private a() {
        }
    }

    public i3(String str, String str2, IronSource.AD_UNIT ad_unit, boolean z, boolean z2, boolean z3) {
        wh.p.g(str, "version");
        wh.p.g(str2, a9.q);
        wh.p.g(ad_unit, "adFormat");
        this.a = str;
        this.b = str2;
        this.c = ad_unit;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public /* synthetic */ i3(String str, String str2, IronSource.AD_UNIT ad_unit, boolean z, boolean z2, boolean z3, int i, wh.i iVar) {
        this(str, str2, ad_unit, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? true : z3);
    }

    public ArrayList<l3> a() {
        ArrayList<l3> arrayList = new ArrayList<>();
        arrayList.add(new k3.v(this.a));
        arrayList.add(new k3.x(this.b));
        arrayList.add(new k3.a(this.c));
        if (this.d) {
            arrayList.add(new k3.p(1));
        }
        if (this.e) {
            arrayList.add(new k3.e(1));
        }
        if (this.f) {
            arrayList.add(new k3.o(1));
        }
        return arrayList;
    }
}
