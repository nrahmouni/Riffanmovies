package com.kc.openset.bean;

import com.ironsource.qs;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.constant.LogUploadType;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class OSETLogUploadBean {
    private String A;
    private String B;
    private List<a> C;
    private int D;
    private String E;
    private String F;
    private String G;
    private int H;
    private String I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private boolean V;
    private boolean W;
    private String X;
    private String Y;
    private String Z;
    private LogUploadType a;
    private int a0;
    private String b;
    private String b0;
    private String c;
    private String c0;
    private String d;
    private String d0;
    private String e;
    private String e0;
    private String f;
    private String f0;
    private String g;
    private String g0;
    private String h;
    private String h0;
    private int i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private int q;
    private int r;
    private int s;
    private int t;
    private String u;
    private String v;
    private String w;
    private int x;
    private String y;
    private String z;

    @com.qihoo.SdkProtected.OSETSDK.a
    public enum Category {
        BIDDING("bidding"),
        DATA("data"),
        FP("fp");

        private final String name;

        Category(String str) {
            this.name = str;
        }
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public enum ResultType {
        NOAD("noad"),
        TIMEOUT(qs.x1),
        NORMAL("normal"),
        WEEDOUT("weedout"),
        TIMEOUT_NORMAL("timeout_normal"),
        TIMEOUT_NOAD("timeout_noad"),
        TOTAL_TIMEOUT("total_timeout");

        private final String name;

        ResultType(String str) {
            this.name = str;
        }
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;

        static {
            OSETSDKProtected.interface11(230);
        }

        public native String a();

        public native void a(String str);

        public native String b();

        public native void b(String str);

        public native String c();

        public native void c(String str);

        public native String d();

        public native void d(String str);

        public native String toString();
    }

    static {
        OSETSDKProtected.interface11(231);
    }

    public native String A();

    public native void A(String str);

    public native String B();

    public native void B(String str);

    public native LogUploadType C();

    public native void C(String str);

    public native String D();

    public native void D(String str);

    public native String E();

    public native void E(String str);

    public native String F();

    public native void F(String str);

    public native String G();

    public native void G(String str);

    public native String H();

    public native void H(String str);

    public native String I();

    public native void I(String str);

    public native String J();

    public native void J(String str);

    public native String K();

    public native void K(String str);

    public native String L();

    public native void L(String str);

    public native String M();

    public native void M(String str);

    public native String N();

    public native void N(String str);

    public native String O();

    public native void O(String str);

    public native String P();

    public native void P(String str);

    public native String Q();

    public native void Q(String str);

    public native String R();

    public native int S();

    public native String T();

    public native String U();

    public native boolean V();

    public native String a();

    public native void a(int i);

    public native void a(LogUploadType logUploadType);

    public native void a(String str);

    public native void a(List<a> list);

    public native void a(boolean z);

    public native String b();

    public native void b(int i);

    public native void b(String str);

    public native void b(boolean z);

    public native int c();

    public native void c(int i);

    public native void c(String str);

    public native String d();

    public native void d(int i);

    public native void d(String str);

    public native String e();

    public native void e(int i);

    public native void e(String str);

    public native String f();

    public native void f(int i);

    public native void f(String str);

    public native String g();

    public native void g(int i);

    public native void g(String str);

    public native String h();

    public native void h(int i);

    public native void h(String str);

    public native String i();

    public native void i(int i);

    public native void i(String str);

    public native String j();

    public native void j(int i);

    public native void j(String str);

    public native String k();

    public native void k(String str);

    public native String l();

    public native void l(String str);

    public native String m();

    public native void m(String str);

    public native int n();

    public native void n(String str);

    public native String o();

    public native void o(String str);

    public native String p();

    public native void p(String str);

    public native String q();

    public native void q(String str);

    public native String r();

    public native void r(String str);

    public native String s();

    public native void s(String str);

    public native String t();

    public native void t(String str);

    public native String toString();

    public native String u();

    public native void u(String str);

    public native String v();

    public native void v(String str);

    public native String w();

    public native void w(String str);

    public native String x();

    public native void x(String str);

    public native String y();

    public native void y(String str);

    public native String z();

    public native void z(String str);
}
