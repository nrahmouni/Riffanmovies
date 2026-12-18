package com.inmobi.media;

import android.content.Context;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a7 {
    public final String a;
    public final int b;
    public final int c;
    public final long d;
    public final f5 e;
    public final String f = a7.class.getSimpleName();
    public l9 g;

    public final void a() {
        String str = this.a;
        if (str == null) {
            f5 f5Var = this.e;
            if (f5Var != null) {
                String str2 = this.f;
                wh.p.f(str2, "TAG");
                ((g5) f5Var).b(str2, "MRAID Js Url provided is invalid.");
                return;
            }
            return;
        }
        l9 l9Var = new l9(str, this.e);
        l9Var.t = false;
        l9Var.u = false;
        l9Var.x = false;
        this.g = l9Var;
        ((ScheduledThreadPoolExecutor) m4.b.getValue()).submit(new z6.i4(this));
    }

    public a7(String str, int i, int i2, long j, f5 f5Var) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = f5Var;
    }

    public static final void a(a7 a7Var) {
        byte[] bArr;
        wh.p.g(a7Var, "this$0");
        l9 l9Var = a7Var.g;
        Context contextD = Kb.d();
        if (contextD != null) {
            if ((System.currentTimeMillis() / ((long) 1000)) - new U9(contextD, "mraid_js_store").b() <= a7Var.d || l9Var == null) {
                return;
            }
            int i = 0;
            while (i <= a7Var.b) {
                f5 f5Var = a7Var.e;
                if (f5Var != null) {
                    String str = a7Var.f;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "Attempting to get MRAID Js.");
                }
                wh.p.g(l9Var, "mRequest");
                m9 m9VarB = l9Var.b();
                Context contextD2 = Kb.d();
                if (m9VarB.b()) {
                    f5 f5Var2 = a7Var.e;
                    if (f5Var2 != null) {
                        String str2 = a7Var.f;
                        wh.p.f(str2, "TAG");
                        ((g5) f5Var2).b(str2, "Getting MRAID Js from server failed.");
                    }
                    i++;
                    if (i > a7Var.b) {
                        return;
                    }
                    try {
                        Thread.sleep(a7Var.c * 1000);
                    } catch (InterruptedException e) {
                        f5 f5Var3 = a7Var.e;
                        if (f5Var3 != null) {
                            String str3 = a7Var.f;
                            wh.p.f(str3, "TAG");
                            ((g5) f5Var3).a(str3, "MRAID Js client interrupted while sleeping.", e);
                        }
                    }
                } else if (contextD2 != null) {
                    U9 u9 = new U9(contextD2, "mraid_js_store");
                    Map map = m9VarB.e;
                    String strA = null;
                    List list = map != null ? (List) map.get("Content-Encoding") : null;
                    if (wh.p.b(list != null ? (String) list.get(0) : null, "gzip")) {
                        f5 f5Var4 = a7Var.e;
                        if (f5Var4 != null) {
                            String str4 = a7Var.f;
                            wh.p.f(str4, "TAG");
                            ((g5) f5Var4).a(str4, "Response is GZIP-compressed, uncompressing it");
                        }
                        boolean z = p9.a;
                        byte[] bArr2 = m9VarB.b;
                        if (bArr2 == null || bArr2.length == 0) {
                            bArr = new byte[0];
                        } else {
                            wh.p.d(bArr2);
                            bArr = new byte[bArr2.length];
                            byte[] bArr3 = m9VarB.b;
                            wh.p.d(bArr3);
                            System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        }
                        byte[] bArrA = p9.a(bArr);
                        if (bArrA != null) {
                            try {
                                String str5 = new String(bArrA, fi.c.b);
                                f5 f5Var5 = a7Var.e;
                                if (f5Var5 != null) {
                                    String str6 = a7Var.f;
                                    wh.p.f(str6, "TAG");
                                    ((g5) f5Var5).a(str6, "Getting MRAID Js from server succeeded.");
                                }
                                strA = str5;
                            } catch (UnsupportedEncodingException e2) {
                                f5 f5Var6 = a7Var.e;
                                if (f5Var6 != null) {
                                    String str7 = a7Var.f;
                                    StringBuilder sbA = j6.a(str7, "TAG", "Failed to get MRAID JS \n");
                                    sbA.append(e2.getMessage());
                                    ((g5) f5Var6).b(str7, sbA.toString());
                                }
                            }
                        }
                    } else {
                        f5 f5Var7 = a7Var.e;
                        if (f5Var7 != null) {
                            String str8 = a7Var.f;
                            wh.p.f(str8, "TAG");
                            ((g5) f5Var7).a(str8, "Getting MRAID Js from server succeeded.");
                        }
                        strA = m9VarB.a();
                    }
                    if (strA != null) {
                        u9.b("mraid_js_string", strA);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
