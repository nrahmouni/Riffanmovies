package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p3 extends CustomTabsCallback {
    public final /* synthetic */ q3 a;

    public p3(q3 q3Var) {
        this.a = q3Var;
    }

    public final void onActivityLayout(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        c2 c2Var;
        wh.p.g(bundle, "extras");
        super.onActivityLayout(i, i2, i3, i4, i5, bundle);
        wh.p.f("q3", "access$getLOG_TAG$cp(...)");
        h2 h2Var = this.a.c;
        if (h2Var == null || (c2Var = h2Var.c) == null) {
            return;
        }
        c2Var.a(i, i2, i3, i4, i5);
    }

    public final void onNavigationEvent(int i, Bundle bundle) {
        c2 c2Var;
        super.onNavigationEvent(i, bundle);
        wh.p.f("q3", "access$getLOG_TAG$cp(...)");
        h2 h2Var = this.a.c;
        if (h2Var != null) {
            r3 r3Var = h2Var.i;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6 && r3Var.d == null) {
                            if (r3Var.e == 4) {
                                r3Var.d = Boolean.TRUE;
                            } else {
                                r3Var.d = Boolean.FALSE;
                            }
                            if (wh.p.b(r3Var.d, Boolean.TRUE)) {
                                c2 c2Var2 = r3Var.a;
                                if (c2Var2 != null) {
                                    c2Var2.a(h6.LPCompleteSuccess, r3Var.b, (Integer) 8003);
                                }
                                c2 c2Var3 = r3Var.a;
                                if (c2Var3 != null) {
                                    c2Var3.c();
                                }
                            } else {
                                c2 c2Var4 = r3Var.a;
                                if (c2Var4 != null) {
                                    c2Var4.a(h6.LPCompleteFailed, r3Var.b, (Integer) 8005);
                                }
                            }
                        }
                    } else if (r3Var.d == null) {
                        r3Var.d = Boolean.FALSE;
                        c2 c2Var5 = r3Var.a;
                        if (c2Var5 != null) {
                            c2Var5.a(h6.LPCompleteFailed, r3Var.b, (Integer) 8004);
                        }
                    }
                } else if (r3Var.d == null) {
                    r3Var.d = Boolean.TRUE;
                    c2 c2Var6 = r3Var.a;
                    if (c2Var6 != null) {
                        c2Var6.a(h6.LPCompleteSuccess, r3Var.b, (Integer) null);
                    }
                    c2 c2Var7 = r3Var.a;
                    if (c2Var7 != null) {
                        c2Var7.c();
                    }
                }
            } else if (!r3Var.c) {
                r3Var.c = true;
                c2 c2Var8 = r3Var.a;
                if (c2Var8 != null) {
                    c2Var8.a(h6.LPPageStart, r3Var.b, (Integer) null);
                }
            }
            r3Var.e = i;
            if (i != 5) {
                if (i == 6 && (c2Var = h2Var.c) != null) {
                    c2Var.a();
                    return;
                }
                return;
            }
            c2 c2Var9 = h2Var.c;
            if (c2Var9 != null) {
                c2Var9.b();
            }
        }
    }
}
