package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SelectMainStyle implements Parcelable {
    public static final Parcelable.Creator<SelectMainStyle> CREATOR = new a();
    public int A;
    public int B;
    public int C;
    public int[] D;
    public int E;
    public int F;
    public int G;
    public int[] H;
    public int I;
    public int J;
    public int K;
    public String L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int[] R;
    public int S;
    public int[] T;
    public int U;
    public int V;
    public int W;
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public String i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public int p;
    public String q;
    public int r;
    public int s;
    public int t;
    public String u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    public class a implements Parcelable.Creator<SelectMainStyle> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public SelectMainStyle createFromParcel(Parcel parcel) {
            return new SelectMainStyle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public SelectMainStyle[] newArray(int i) {
            return new SelectMainStyle[i];
        }
    }

    public SelectMainStyle() {
        this.c = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int A() {
        return this.h;
    }

    public int B() {
        return this.m;
    }

    public int C() {
        return this.g;
    }

    public String D() {
        return this.i;
    }

    public int E() {
        return this.k;
    }

    public int F() {
        return this.j;
    }

    public int G() {
        return this.l;
    }

    public int H() {
        return this.x;
    }

    public int I() {
        return this.t;
    }

    public String J() {
        return this.q;
    }

    public int K() {
        return this.s;
    }

    public int L() {
        return this.r;
    }

    public String M() {
        return this.u;
    }

    public int N() {
        return this.w;
    }

    public int O() {
        return this.v;
    }

    public int P() {
        return this.a;
    }

    public boolean Q() {
        return this.z;
    }

    public boolean R() {
        return this.d;
    }

    public boolean S() {
        return this.c;
    }

    public boolean T() {
        return this.f;
    }

    public boolean U() {
        return this.o;
    }

    public boolean V() {
        return this.e;
    }

    public boolean W() {
        return this.n;
    }

    public void X(boolean z) {
        this.c = z;
    }

    public void Y(int i) {
        this.p = i;
    }

    public void Z(int i) {
        this.m = i;
    }

    public int a() {
        return this.J;
    }

    public void a0(int i) {
        this.l = i;
    }

    public int b() {
        return this.K;
    }

    public void b0(int i) {
        this.s = i;
    }

    public String c() {
        return this.L;
    }

    public void c0(String str) {
        this.u = str;
    }

    public int d() {
        return this.M;
    }

    public void d0(int i) {
        this.w = i;
    }

    public int e() {
        return this.N;
    }

    public void e0(int i) {
        this.a = i;
    }

    public int f() {
        return this.I;
    }

    public int g() {
        return this.E;
    }

    public int[] h() {
        return this.H;
    }

    public int i() {
        return this.G;
    }

    public int j() {
        return this.F;
    }

    public int[] k() {
        return this.T;
    }

    public int l() {
        return this.S;
    }

    public int m() {
        return this.y;
    }

    public int n() {
        return this.V;
    }

    public int o() {
        return this.U;
    }

    public int p() {
        return this.W;
    }

    public int q() {
        return this.B;
    }

    public int[] r() {
        return this.D;
    }

    public int s() {
        return this.C;
    }

    public int t() {
        return this.A;
    }

    public int u() {
        return this.O;
    }

    public int[] v() {
        return this.R;
    }

    public int w() {
        return this.Q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.p);
        parcel.writeString(this.q);
        parcel.writeInt(this.r);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeString(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeIntArray(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeIntArray(this.H);
        parcel.writeInt(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeString(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.O);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
        parcel.writeIntArray(this.R);
        parcel.writeInt(this.S);
        parcel.writeIntArray(this.T);
        parcel.writeInt(this.U);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
    }

    public int x() {
        return this.P;
    }

    public int y() {
        return this.p;
    }

    public int z() {
        return this.b;
    }

    public SelectMainStyle(Parcel parcel) {
        this.c = false;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readByte() != 0;
        this.d = parcel.readByte() != 0;
        this.e = parcel.readByte() != 0;
        this.f = parcel.readByte() != 0;
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readString();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readByte() != 0;
        this.o = parcel.readByte() != 0;
        this.p = parcel.readInt();
        this.q = parcel.readString();
        this.r = parcel.readInt();
        this.s = parcel.readInt();
        this.t = parcel.readInt();
        this.u = parcel.readString();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readByte() != 0;
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.createIntArray();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.G = parcel.readInt();
        this.H = parcel.createIntArray();
        this.I = parcel.readInt();
        this.J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readString();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.O = parcel.readInt();
        this.P = parcel.readInt();
        this.Q = parcel.readInt();
        this.R = parcel.createIntArray();
        this.S = parcel.readInt();
        this.T = parcel.createIntArray();
        this.U = parcel.readInt();
        this.V = parcel.readInt();
        this.W = parcel.readInt();
    }
}
