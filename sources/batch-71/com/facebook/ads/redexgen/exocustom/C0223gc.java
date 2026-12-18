package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.OY;
import com.facebook.ads.redexgen.X.Ob;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0223gc<K, V> extends OY<K, V> {
    public final /* synthetic */ C0222gb A00;

    public C0223gc(C0222gb c0222gb) {
        this.A00 = c0222gb;
    }

    public final int A04() {
        return ((Ob) this.A00).A00;
    }

    public final int A05(Object obj) {
        return this.A00.A08(obj);
    }

    public final int A06(Object obj) {
        return this.A00.A07(obj);
    }

    public final Map<K, V> A07() {
        return this.A00;
    }

    public final Object A0B(int i, int i2) {
        return ((Ob) this.A00).A02[(i << 1) + i2];
    }

    public final V A0C(int i, V v) {
        return (V) this.A00.A0C(i, v);
    }

    public final void A0D() {
        this.A00.clear();
    }

    public final void A0E(int i) {
        this.A00.A0A(i);
    }

    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
