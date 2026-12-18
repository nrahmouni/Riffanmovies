package com.luck.picture.lib.entity;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import h8.b;
import java.io.File;
import l8.j;
import l8.k;
import x7.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class LocalMedia implements Parcelable {
    public static final Parcelable.Creator<LocalMedia> CREATOR = new a();
    public static b<LocalMedia> J;
    public String A;
    public String B;
    public long C;
    public long D;
    public String E;
    public boolean F;
    public boolean G;
    public boolean H;
    public LocalMedia I;
    public long a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public long j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public String o;
    public int p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public long y;
    public boolean z;

    public class a implements Parcelable.Creator<LocalMedia> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public LocalMedia createFromParcel(Parcel parcel) {
            return new LocalMedia(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public LocalMedia[] newArray(int i) {
            return new LocalMedia[i];
        }
    }

    public LocalMedia() {
        this.C = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalMedia)) {
            return false;
        }
        LocalMedia localMedia = (LocalMedia) obj;
        if (!TextUtils.equals(u(), localMedia.u()) && !TextUtils.equals(w(), localMedia.w()) && p() != localMedia.p()) {
            z = false;
        }
        if (!z) {
            localMedia = null;
        }
        this.I = localMedia;
        return z;
    }

    public static LocalMedia L() {
        if (J == null) {
            J = new b<>();
        }
        LocalMedia localMedia = (LocalMedia) J.a();
        return localMedia == null ? a() : localMedia;
    }

    public static LocalMedia a() {
        return new LocalMedia();
    }

    public static void b() {
        b<LocalMedia> bVar = J;
        if (bVar != null) {
            bVar.b();
            J = null;
        }
    }

    public String A() {
        return this.g;
    }

    public int B() {
        return this.r;
    }

    public boolean C() {
        return this.k;
    }

    public boolean D() {
        return this.q && !TextUtils.isEmpty(g());
    }

    public boolean E() {
        return this.l && !TextUtils.isEmpty(k());
    }

    public boolean F() {
        return this.H && !TextUtils.isEmpty(k());
    }

    public boolean G() {
        return this.G;
    }

    public boolean H() {
        return this.F;
    }

    public boolean I() {
        return this.z && !TextUtils.isEmpty(s());
    }

    public void M() {
        b<LocalMedia> bVar = J;
        if (bVar != null) {
            bVar.d(this);
        }
    }

    public void N(long j) {
        this.C = j;
    }

    public void O(boolean z) {
        this.k = z;
    }

    public void P(int i) {
        this.p = i;
    }

    public void Q(String str) {
        this.e = str;
    }

    public void R(boolean z) {
        this.q = z;
    }

    public void S(int i) {
        this.u = i;
    }

    public void T(int i) {
        this.t = i;
    }

    public void U(int i) {
        this.v = i;
    }

    public void V(int i) {
        this.w = i;
    }

    public void W(float f) {
        this.x = f;
    }

    public void X(String str) {
        this.E = str;
    }

    public void Y(boolean z) {
        this.l = z;
    }

    public void Z(String str) {
        this.f = str;
    }

    public void a0(long j) {
        this.D = j;
    }

    public void b0(long j) {
        this.j = j;
    }

    public void c0(boolean z) {
        this.H = z;
    }

    public void d0(String str) {
        this.A = str;
    }

    public long e() {
        return this.C;
    }

    public void e0(boolean z) {
        this.G = z;
    }

    public LocalMedia f() {
        return this.I;
    }

    public void f0(int i) {
        this.s = i;
    }

    public String g() {
        return this.e;
    }

    public void g0(long j) {
        this.a = j;
    }

    public int h() {
        return this.u;
    }

    public void h0(boolean z) {
        this.F = z;
    }

    public int i() {
        return this.t;
    }

    public void i0(String str) {
        this.o = str;
    }

    public String j() {
        return this.E;
    }

    public void j0(int i) {
        this.n = i;
    }

    public String k() {
        return this.f;
    }

    public void k0(boolean z) {
        this.z = z;
    }

    public long l() {
        return this.D;
    }

    public void l0(String str) {
        this.d = str;
    }

    public long m() {
        return this.j;
    }

    public void m0(String str) {
        this.B = str;
    }

    public String n() {
        return this.A;
    }

    public void n0(String str) {
        this.b = str;
    }

    public int o() {
        return this.s;
    }

    public void o0(int i) {
        this.m = i;
    }

    public long p() {
        return this.a;
    }

    public void p0(String str) {
        this.c = str;
    }

    public String q() {
        return this.o;
    }

    public void q0(String str) {
        this.i = str;
    }

    public int r() {
        return this.n;
    }

    public void r0(long j) {
        this.y = j;
    }

    public String s() {
        return this.d;
    }

    public void s0(String str) {
        this.h = str;
    }

    public String t() {
        return this.B;
    }

    public void t0(String str) {
        this.g = str;
    }

    public String u() {
        return this.b;
    }

    public void u0(int i) {
        this.r = i;
    }

    public int v() {
        return this.m;
    }

    public String w() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeLong(this.j);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeString(this.o);
        parcel.writeInt(this.p);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.r);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeFloat(this.x);
        parcel.writeLong(this.y);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeLong(this.C);
        parcel.writeLong(this.D);
        parcel.writeString(this.E);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.H ? (byte) 1 : (byte) 0);
    }

    public String x() {
        return this.i;
    }

    public long y() {
        return this.y;
    }

    public String z() {
        return this.h;
    }

    public LocalMedia(Parcel parcel) {
        this.C = -1L;
        this.a = parcel.readLong();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readLong();
        this.k = parcel.readByte() != 0;
        this.l = parcel.readByte() != 0;
        this.m = parcel.readInt();
        this.n = parcel.readInt();
        this.o = parcel.readString();
        this.p = parcel.readInt();
        this.q = parcel.readByte() != 0;
        this.r = parcel.readInt();
        this.s = parcel.readInt();
        this.t = parcel.readInt();
        this.u = parcel.readInt();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readFloat();
        this.y = parcel.readLong();
        this.z = parcel.readByte() != 0;
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readLong();
        this.D = parcel.readLong();
        this.E = parcel.readString();
        this.F = parcel.readByte() != 0;
        this.G = parcel.readByte() != 0;
        this.H = parcel.readByte() != 0;
    }

    public static LocalMedia c(Context context, String str) {
        File file;
        long jLongValue;
        LocalMedia localMediaA = a();
        if (d.c(str)) {
            file = new File(k.h(context, Uri.parse(str)));
        } else {
            file = new File(str);
        }
        localMediaA.n0(str);
        localMediaA.p0(file.getAbsolutePath());
        localMediaA.d0(file.getName());
        localMediaA.m0(j.c(file.getAbsolutePath()));
        localMediaA.i0(j.i(file.getAbsolutePath()));
        localMediaA.r0(file.length());
        localMediaA.a0(file.lastModified() / 1000);
        String absolutePath = file.getAbsolutePath();
        long jHashCode = 0;
        if (!absolutePath.contains("Android/data/") && !absolutePath.contains("data/user/")) {
            Long[] lArrJ = j.j(context, localMediaA.w());
            if (lArrJ[0].longValue() == 0) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = lArrJ[0].longValue();
            }
            localMediaA.g0(jLongValue);
            localMediaA.N(lArrJ[1].longValue());
        } else {
            localMediaA.g0(System.currentTimeMillis());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                jHashCode = parentFile.getName().hashCode();
            }
            localMediaA.N(jHashCode);
        }
        if (d.i(localMediaA.q())) {
            a8.b bVarL = j.l(context, str);
            localMediaA.u0(bVarL.c());
            localMediaA.f0(bVarL.b());
            localMediaA.b0(bVarL.a());
        } else if (d.d(localMediaA.q())) {
            localMediaA.b0(j.d(context, str).a());
        } else {
            a8.b bVarF = j.f(context, str);
            localMediaA.u0(bVarF.c());
            localMediaA.f0(bVarF.b());
        }
        return localMediaA;
    }

    public boolean J() {
        return !TextUtils.isEmpty(x());
    }

    public boolean K() {
        return !TextUtils.isEmpty(A());
    }

    public String d() {
        String strU = u();
        if (E()) {
            strU = k();
        }
        if (D()) {
            strU = g();
        }
        if (J()) {
            strU = x();
        }
        if (I()) {
            strU = s();
        }
        if (K()) {
            return A();
        }
        return strU;
    }
}
