package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class OC extends QT {
    public static String[] A01 = {"LeWmJ2AEMrGR8tgfwsG9m8UwM76zwmUz", "6Bm", "ck2sw", "Oj1Ntvfg6dck0NxJmQASjzaKZXVqT4Sf", "CtYf7ZmPdO", "plI1JnuA", "RZR4g54lk6KTwqItkRA6ECctcTUw", "cGd5igXf7vOVCpmuGQi5cRxrBgQCM2pW"};
    public final /* synthetic */ 0h A00;

    public OC(0h r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.QT
    public final void A0L(6g r6, int i) {
        int iA25;
        Xu xu;
        super.A0L(r6, i);
        gI linearLayoutManager = this.A00.getLayoutManager();
        if (linearLayoutManager != null && (iA25 = linearLayoutManager.A25()) >= 0) {
            0h r4 = this.A00;
            int scrollPosition = A01[3].charAt(13);
            if (scrollPosition == 48) {
                throw new RuntimeException();
            }
            A01[5] = "JmqJ93Os7fwoNBdh";
            if (r4.getAdapter() == null || iA25 >= this.A00.getAdapter().A0B() || (xu = (Xu) r6.A1F(iA25)) == null) {
                return;
            }
            xu.AIV();
        }
    }
}
