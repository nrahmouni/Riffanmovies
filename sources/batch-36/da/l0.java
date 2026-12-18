package da;

import android.util.Log;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: UserUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l0 {
    public static final l0 a = new l0();

    public static final void F0(int i) {
        Log.e("loginType", i + "");
        ak.k.h(ak.r.a()).j("KEY_PREF_LOGIN_TYPE", i);
    }

    public static final void q0(String str) {
        if (str == null || HttpUrl.Companion.parse(str) == null) {
            return;
        }
        ak.k.h(ak.r.a()).m("KEY_PREF_BASE_URL30000", str);
    }

    public static final int A() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_MAXVIEWNUM", 20);
    }

    public static final void A0(boolean z) {
        ak.k.h(ak.r.a()).i("KEY_PREF_FREE_AD", z);
    }

    public static final int B() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_MY_DOWNLOAD_NUM", 0);
    }

    public static final void B0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_HOME_CACHE_TIME", str);
    }

    public static final int C() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_MY_DOWNLOAD_NUM_FAIL", 0);
    }

    public static final void C0(boolean z) {
        ak.k.h(ak.r.a()).i("KEY_PREF_IS_LOAD_RANK_CACHE", z);
    }

    public static final String D() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_MYGAME_URL", "");
    }

    public static final void D0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_ISPROJECTION", i);
    }

    public static final String E() {
        return ak.k.h(ak.r.a()).g("KEY_PAYLIST_URL", "");
    }

    public static final void E0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_IS_UPDATE_USER", i);
    }

    public static final int F() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_PLAYVIEWNUM", 0);
    }

    public static final String G() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_PUBLICSYSCONF_STRING", "");
    }

    public static final void G0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_MAXVIEWNUM", i);
    }

    public static final String H() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_SHARE_DAY_TIME", "");
    }

    public static final void H0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_MY_DOWNLOAD_NUM", i);
    }

    public static final int I() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_SHARE_STATE", 0);
    }

    public static final void I0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_MY_DOWNLOAD_NUM_FAIL", i);
    }

    public static final int J() {
        return ak.k.h(ak.r.a()).c("KEY_SHOW_18", 0);
    }

    public static final void J0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_MYGAME_URL", str);
    }

    public static final int K() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_SHOW_SHARE_ONCE", 0);
    }

    public static final void K0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PAYLIST_URL", str);
    }

    public static final int L() {
        return ak.k.h(ak.r.a()).c("KEY_SHOW_LANGUAGE", 0);
    }

    public static final void L0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_PLAYVIEWNUM", i);
    }

    public static final String M() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_SPIEL_URL", "");
    }

    public static final void M0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_PUBLICSYSCONF_STRING", str);
    }

    public static final int N() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_TODAY_VIEW_AD", 1);
    }

    public static final void N0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_SAVE_SHARE_CONTENT", str);
    }

    public static final String O() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_USER_TOKEN", "");
    }

    public static final void O0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_IS_USER_SEX", str);
    }

    public static final String P() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_USER_HEAD_URL", "");
    }

    public static final void P0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_SHARE_STATE", i);
    }

    public static final int Q() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_USER_ID", 0);
    }

    public static final void Q0(int i) {
        ak.k.h(ak.r.a()).j("KEY_SHOW_18", i);
    }

    public static final int R() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_USER_IS_SVIP", 0);
    }

    public static final void R0(int i) {
        ak.k.h(ak.r.a()).j("KEY_SHOW_LANGUAGE", i);
    }

    public static final String S() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_USER_NICK_NAME", "");
    }

    public static final void S0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_SPIEL_URL", str);
    }

    public static final long T() {
        return ak.k.h(ak.r.a()).e("KEY_PREF_USER_VIP", 0L);
    }

    public static final void T0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_TODAY_VIEW_AD", i);
    }

    public static final long U() {
        return ak.k.h(ak.r.a()).e("KEY_PREF_AD_LOOK_TIME", 0L);
    }

    public static final void U0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_USER_TOKEN", str);
    }

    public static final String V() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_VOD_FEEDBACK_TAGS", "");
    }

    public static final void V0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_IS_UPDATE_USER", i);
    }

    public static final String W() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_WEBSITE", "");
    }

    public static final void W0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_USER_HEAD_URL", str);
    }

    public static final int X() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_BACKGROUND_AD_TIME", 0);
    }

    public static final void X0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_USER_ID", i);
    }

    public static final String Y() {
        String strG = ak.k.h(ak.r.a()).g("KEY_PREF_PRIVACY_URL", "https://7pyp.e97z.com/privacy.html");
        wh.p.f(strG, "getString(...)");
        return strG;
    }

    public static final void Y0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_USER_IS_SVIP", i);
    }

    public static final boolean Z() {
        return ak.k.h(ak.r.a()).a("KEY_PREF_IS_LOAD_RANK_CACHE", true);
    }

    public static final void Z0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_USER_NAME", str);
    }

    public static final String a() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_AD_APP2_KEY", "");
    }

    public static final void a0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_AD_APP2_KEY", str);
    }

    public static final void a1(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_USER_NICK_NAME", str);
    }

    public static final String b() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_AD_APPID1", "");
    }

    public static final void b0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_AD_APPID1", str);
    }

    public static final void b1(long j2) {
        ak.k.h(ak.r.a()).k("KEY_PREF_USER_VIP", j2);
    }

    public static final String c() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_AD_APPID2", "");
    }

    public static final void c0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_AD_APPID2", str);
    }

    public static final void c1(long j2) {
        ak.k.h(ak.r.a()).k("KEY_PREF_AD_LOOK_TIME", j2);
    }

    public static final long d() {
        return ak.k.h(ak.r.a()).e("KEY_PREF_AD_VIEW_TIME_CENTER", 0L);
    }

    public static final void d0(long j2) {
        ak.k.h(ak.r.a()).k("KEY_PREF_AD_VIEW_TIME_CENTER", j2);
    }

    public static final void d1(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_VOD_FEEDBACK_TAGS", str);
    }

    public static final int e() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_DOWNLOAD_NUM", 0);
    }

    public static final void e0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_DOWNLOAD_NUM", i);
    }

    public static final void e1(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_WEBSITE", str);
    }

    public static final int f() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_DOWNLOAD_SECOND_VIEW", 0);
    }

    public static final void f0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_DOWNLOAD_SECOND_VIEW", i);
    }

    public static final void f1(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_BACKGROUND_AD_TIME", i);
    }

    public static final int g() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_PERMISSION", 0);
    }

    public static final void g0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_ERROR_CODE", i);
    }

    public static final void g1(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_PRIVACY_URL", str);
    }

    public static final int h() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_REWARD", 0);
    }

    public static final void h0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_PERMISSION", i);
    }

    public static final int i() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_AD_TOP", 0);
    }

    public static final void i0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_REWARD", i);
    }

    public static final long j() {
        return ak.k.h(ak.r.a()).e("KEY_PREF_AD_VIEW_TIME", 0L);
    }

    public static final void j0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_AD_TOP", i);
    }

    public static final int k() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_ALL_URL_SET", 0);
    }

    public static final void k0(long j2) {
        ak.k.h(ak.r.a()).k("KEY_PREF_AD_VIEW_TIME", j2);
    }

    public static final String l() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_APP_LANGUAGE", "es");
    }

    public static final void l0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_IS_USER_AGE", str);
    }

    public static final int m() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_APP_NOTICE", 0);
    }

    public static final void m0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_ALL_URL_SET", i);
    }

    public static final int n() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_APP_NOTICE_ID", 0);
    }

    public static final void n0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_APP_LANGUAGE", str);
    }

    public static final String o() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_BASE_URL30000", "");
    }

    public static final void o0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_APP_NOTICE", i);
    }

    public static final String p() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_CACHE_TIME", "");
    }

    public static final void p0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_APP_NOTICE_ID", i);
    }

    public static final String q() {
        return ak.k.h(ak.r.a()).g("KEY_CALLSERVICE", "");
    }

    public static final String r() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_CREATE_TIME", "");
    }

    public static final void r0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_CACHE_TIME", str);
    }

    public static final long s() {
        return ak.k.h(ak.r.a()).e("KEY_PREF_DAY_NO_LOGIN", 0L);
    }

    public static final void s0(String str) {
        ak.k.h(ak.r.a()).m("KEY_CALLSERVICE", str);
    }

    public static final String t() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_DAY_TIME", "");
    }

    public static final void t0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_COPY_CODE", i);
    }

    public static final String u() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_FEEDBACK_TAGS", "");
    }

    public static final void u0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_CREATE_TIME", str);
    }

    public static final int v() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_FIRST_ENNER_DAY", 0);
    }

    public static final void v0(long j2) {
        ak.k.h(ak.r.a()).k("KEY_PREF_DAY_NO_LOGIN", j2);
    }

    public static final int w() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_FIRST_SPLASH_ENNER", 0);
    }

    public static final void w0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_DAY_TIME", str);
    }

    public static final boolean x() {
        return ak.k.h(ak.r.a()).a("KEY_PREF_FREE_AD", false);
    }

    public static final void x0(String str) {
        ak.k.h(ak.r.a()).m("KEY_PREF_FEEDBACK_TAGS", str);
    }

    public static final String y() {
        return ak.k.h(ak.r.a()).g("KEY_PREF_HOME_CACHE_TIME", "");
    }

    public static final void y0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_FIRST_ENNER_DAY", i);
    }

    public static final int z() {
        return ak.k.h(ak.r.a()).c("KEY_PREF_LOGIN_TYPE", 0);
    }

    public static final void z0(int i) {
        ak.k.h(ak.r.a()).j("KEY_PREF_FIRST_SPLASH_ENNER", i);
    }
}
