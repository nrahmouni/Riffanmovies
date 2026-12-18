package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t6 implements Parcelable {
    public static final r6 CREATOR = new r6();
    public final u6 a;
    public final String b;
    public final int c;
    public final long d;
    public final ih.h e;
    public int f;
    public String g;

    public t6(u6 u6Var, String str, int i, long j) {
        wh.p.g(u6Var, "landingPageTelemetryMetaData");
        wh.p.g(str, "urlType");
        this.a = u6Var;
        this.b = str;
        this.c = i;
        this.d = j;
        this.e = kotlin.b.b(s6.a);
        this.f = -1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6)) {
            return false;
        }
        t6 t6Var = (t6) obj;
        return wh.p.b(this.a, t6Var.a) && wh.p.b(this.b, t6Var.b) && this.c == t6Var.c && this.d == t6Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LandingPageTelemetryControlInfo(landingPageTelemetryMetaData=" + this.a + ", urlType=" + this.b + ", counter=" + this.c + ", startTime=" + this.d + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "parcel");
        parcel.writeLong(this.a.a);
        parcel.writeString(this.a.b);
        parcel.writeString(this.a.c);
        parcel.writeString(this.a.d);
        parcel.writeString(this.a.e);
        parcel.writeString(this.a.f);
        parcel.writeString(this.a.g);
        parcel.writeByte(this.a.h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.a.i);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.d);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
    }

    public /* synthetic */ t6(u6 u6Var, String str, int i, int i2) {
        this(u6Var, str, (i2 & 4) != 0 ? 0 : i, SystemClock.elapsedRealtime());
    }
}
