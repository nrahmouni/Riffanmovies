package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jA;
import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1X, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C1X extends AbstractC0256Am<Object> {
    public final transient int A00;
    public final transient int A01;
    public final transient Object[] A02;

    public C1X(Object[] alternatingKeysAndValues, int offset, int size) {
        this.A02 = alternatingKeysAndValues;
        this.A00 = offset;
        this.A01 = size;
    }

    public final boolean A0K() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int index) {
        jA.A00(index, this.A01);
        return Objects.requireNonNull(this.A02[(index * 2) + this.A00]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
