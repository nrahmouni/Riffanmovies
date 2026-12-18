package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class Hv {
    public final int A00;
    public final long A01;
    public final long A02;

    public Hv(int i, long j, long j2) {
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
    }

    public /* synthetic */ Hv(int i, long j, long j2, Hu hu) {
        this(i, j, j2);
    }

    public static Hv A00(Parcel parcel) {
        return new Hv(parcel.readInt(), parcel.readLong(), parcel.readLong());
    }

    public final void A01(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
