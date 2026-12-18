package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Y implements Parcelable {
    public static final Parcelable.Creator<Y> CREATOR = new X();
    public final long a;
    public final String b;
    public Map c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;

    public Y(long j, String str, String str2, String str3, wh.i iVar) {
        this.h = RootConfig.DEFAULT_URL;
        this.i = "activity";
        this.a = j;
        this.b = str;
        this.e = str2;
        this.b = str == null ? RootConfig.DEFAULT_URL : str;
        this.f = str3;
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void n() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y = (Y) obj;
        return this.a == y.a && wh.p.b(this.i, y.i) && wh.p.b(this.b, y.b) && wh.p.b(this.e, y.e);
    }

    public final String h() {
        return "im";
    }

    public final String b() {
        return this.e;
    }

    public final String d() {
        String str = this.g;
        wh.p.d(str);
        return str;
    }

    public final String e() {
        return this.k;
    }

    public final Map<String, String> f() {
        return this.c;
    }

    public final long g() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.e;
        return this.i.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 30);
    }

    public final String i() {
        return this.d;
    }

    public final String j() {
        return this.i;
    }

    public final long l() {
        return this.a;
    }

    public final String m() {
        return this.f;
    }

    public final String o() {
        return this.b;
    }

    public final boolean p() {
        return this.j;
    }

    public String toString() {
        return String.valueOf(this.a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "dest");
        parcel.writeLong(this.a);
        parcel.writeString(this.i);
        parcel.writeString(this.e);
    }

    public final void a(Map<String, String> map) {
        this.c = map;
    }

    public final void b(String str) {
        wh.p.g(str, "<set-?>");
        this.i = str;
    }

    public final String a() {
        return this.h;
    }

    public final void a(String str) {
        wh.p.g(str, "<set-?>");
        this.h = str;
    }

    public Y(Parcel parcel, wh.i iVar) {
        this.h = RootConfig.DEFAULT_URL;
        String str = "activity";
        this.i = "activity";
        this.a = parcel.readLong();
        String string = parcel.readString();
        if (string != null && !wh.p.b(string, "activity") && wh.p.b(string, "others")) {
            str = "others";
        }
        this.i = str;
        this.e = parcel.readString();
    }
}
