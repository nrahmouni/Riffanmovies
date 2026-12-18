package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bb {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map<String, ba> f150 = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$1, reason: invalid class name */
    public class AnonymousClass1 extends it {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ String f152;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private /* synthetic */ ba.c f153;

        public AnonymousClass1(String str, ba.c cVar) {
            this.f152 = str;
            this.f153 = cVar;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m140() {
            ba baVarM135 = bb.m135(bb.this, this.f152);
            if (baVarM135 != null) {
                baVarM135.m125(this.f153);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$2, reason: invalid class name */
    public class AnonymousClass2 extends it {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private /* synthetic */ boolean f154;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ cn f155;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private /* synthetic */ String f157;

        public AnonymousClass2(String str, cn cnVar, boolean z) {
            this.f157 = str;
            this.f155 = cnVar;
            this.f154 = z;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m141() {
            ba baVarM135 = bb.m135(bb.this, this.f157);
            if (baVarM135 != null) {
                baVarM135.m127(this.f155);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$3, reason: invalid class name */
    public class AnonymousClass3 extends it {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private /* synthetic */ String f159;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ ba.b f160;

        public AnonymousClass3(String str, ba.b bVar) {
            this.f159 = str;
            this.f160 = bVar;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m142() {
            ba baVarM135 = bb.m135(bb.this, this.f159);
            if (baVarM135 != null) {
                baVarM135.m126(this.f160);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$4, reason: invalid class name */
    public class AnonymousClass4 extends it {
        public AnonymousClass4() {
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m143() {
            bb.this.f150.clear();
            bb.this.f150 = null;
        }
    }

    public interface e extends p {
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized boolean m138() {
        Iterator it = new ArrayList(this.f150.values()).iterator();
        while (it.hasNext()) {
            if (((ba) it.next()).m128()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ ba m135(bb bbVar, String str) {
        Map<String, ba> map = bbVar.f150;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m137(String str) {
        Map<String, ba> map = this.f150;
        ba baVar = map != null ? map.get(str) : null;
        if (baVar != null) {
            return baVar.m129();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m139(String str) {
        this.f150.put(str, new ba(str));
    }

    public bb() {
        new Handler(Looper.getMainLooper());
    }
}
