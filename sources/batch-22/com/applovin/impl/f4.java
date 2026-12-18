package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class f4 extends j2 {
    private final l0.a n;
    private final Context o;
    private final boolean p;

    public boolean o() {
        return false;
    }

    public f4(l0.a aVar, boolean z, Context context) {
        super(j2.c.f);
        this.n = aVar;
        this.o = context;
        ((j2) this).c = new SpannedString(aVar.a());
        this.p = z;
    }

    public SpannedString f() {
        return new SpannedString(this.n.a(this.o));
    }

    public boolean p() {
        Boolean boolB = this.n.b(this.o);
        if (boolB != null) {
            return boolB.equals(Boolean.valueOf(this.p));
        }
        return false;
    }
}
