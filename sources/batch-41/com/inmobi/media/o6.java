package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import android.webkit.URLUtil;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o6 {
    public static final /* synthetic */ int i = 0;
    public final Context a;
    public final p6 b;
    public final c2 c;
    public final Ra d;
    public final V1 e;
    public final u6 f;
    public final f5 g;
    public int h;

    /* JADX WARN: Code duplicated, block: B:109:0x01cd */
    /* JADX WARN: Code duplicated, block: B:111:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:113:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:115:0x01e4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    public static m6 a(o6 o6Var, String str, String str2, String str3, t6 t6Var, boolean z, int i2) {
        f5 f5Var;
        f5 f5Var2;
        f5 f5Var3;
        if ((i2 & 8) != 0) {
            t6Var = null;
        }
        int iC = 0;
        if ((i2 & 16) != 0) {
            z = false;
        }
        o6Var.getClass();
        wh.p.g(str, "api");
        f5 f5Var4 = o6Var.g;
        if (f5Var4 != null) {
            ((g5) f5Var4).c("o6", k6.a("o6", "TAG", "processing URL - ", str3));
        }
        if (t6Var == null) {
            u6 u6Var = o6Var.f;
            if (u6Var == null || o6Var.b.a || z) {
                t6Var = null;
            } else {
                String strA = l6.a(str3);
                int i3 = o6Var.h + 1;
                o6Var.h = i3;
                t6Var = new t6(u6Var, strA, i3, 8);
            }
        }
        h6 h6Var = h6.LPClickStart;
        l6.a(h6Var, t6Var, (Integer) null, i6.a(h6Var, "funnelState", o6Var));
        if (str3 == null || str3.length() == 0) {
            f5 f5Var5 = o6Var.g;
            if (f5Var5 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var5).c("o6", "url is empty");
            }
            h6 h6Var2 = h6.LPStartFailed;
            l6.a(h6Var2, t6Var, (Integer) 2, (vh.p) i6.a(h6Var2, "funnelState", o6Var));
            o6Var.b(str, str2, str3);
            return new m6(3, 2);
        }
        Uri uri = Uri.parse(str3);
        String scheme = uri.getScheme();
        if (scheme == null || scheme.length() == 0) {
            f5 f5Var6 = o6Var.g;
            if (f5Var6 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var6).c("o6", "url scheme is empty");
            }
            h6 h6Var3 = h6.LPStartFailed;
            l6.a(h6Var3, t6Var, (Integer) 4, (vh.p) i6.a(h6Var3, "funnelState", o6Var));
            o6Var.b(str, str2, str3);
            return new m6(3, 4);
        }
        if (wh.p.b(uri.getScheme(), "inmobinativebrowser")) {
            f5 f5Var7 = o6Var.g;
            if (f5Var7 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var7).c("o6", "inmobi native browser scheme");
            }
            return o6Var.b(str, str2, str3, t6Var);
        }
        if (wh.p.b(uri.getScheme(), "inmobideeplink")) {
            f5 f5Var8 = o6Var.g;
            if (f5Var8 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var8).c("o6", "inmobi deeplink scheme");
            }
            return o6Var.a(str, str2, str3, t6Var);
        }
        if (j1.a(o6Var.a, str3, o6Var.e, str, o6Var.g)) {
            f5 f5Var9 = o6Var.g;
            if (f5Var9 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var9).c("o6", "appstore link");
            }
            o6Var.c(str, str2, str3);
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            h6 h6Var4 = h6.LPStartSuccess;
            l6.a(h6Var4, t6Var, (Integer) null, i6.a(h6Var4, "funnelState", o6Var));
            return new m6(1);
        }
        wh.p.d(uri);
        if (!w2.a(uri)) {
            int iA = x3.a(o6Var.a, str3, o6Var.e, str, o6Var.g);
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            if (iA == 0 || iA == 1) {
                h6 h6Var5 = h6.LPStartSuccess;
                l6.a(h6Var5, t6Var, (Integer) null, i6.a(h6Var5, "funnelState", o6Var));
                o6Var.c(str, str2, str3);
                f5 f5Var10 = o6Var.g;
                if (f5Var10 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var10).c("o6", "Deeplink url handled successfully");
                }
                return new m6(1);
            }
            f5 f5Var11 = o6Var.g;
            if (f5Var11 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var11).c("o6", "In processOpenRequest else");
            }
            o6Var.b(str, str2, str3);
            h6 h6Var6 = h6.LPBrowserOpenFailed;
            l6.a(h6Var6, t6Var, Integer.valueOf(iA), i6.a(h6Var6, "funnelState", o6Var));
            return new m6(2, Integer.valueOf(iA));
        }
        f5 f5Var12 = o6Var.g;
        if (f5Var12 != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var12).c("o6", "http link");
        }
        p6 p6Var = o6Var.b;
        if (p6Var.a) {
            return new m6(0);
        }
        String str4 = p6Var.b;
        int iHashCode = str4.hashCode();
        if (iHashCode != -2032180703) {
            if (iHashCode != -702637789) {
                if (iHashCode != 112775115) {
                    if (iHashCode == 409244785 && str4.equals("IN_NATIVE")) {
                        f5Var2 = o6Var.g;
                        if (f5Var2 != null) {
                            wh.p.f("o6", "TAG");
                            ((g5) f5Var2).c("o6", "default - internal native");
                        }
                        iC = o6Var.c(str, str2, str3, t6Var);
                    }
                } else if (str4.equals("IN_CUSTOM")) {
                    f5 f5Var13 = o6Var.g;
                    if (f5Var13 != null) {
                        wh.p.f("o6", "TAG");
                        ((g5) f5Var13).c("o6", "open internal custom");
                    }
                    f5 f5Var14 = o6Var.g;
                    if (f5Var14 != null) {
                        wh.p.f("o6", "TAG");
                        ((g5) f5Var14).a("o6", "In processOpenInternalCustomRequest");
                    }
                    iC = o6Var.a(str3, str, t6Var);
                    if ((iC == 0 || iC == 1) && (f5Var3 = o6Var.g) != null) {
                        wh.p.f("o6", "TAG");
                        ((g5) f5Var3).c("o6", "Internal Custom handled successfully");
                    }
                }
                f5Var = o6Var.g;
                if (f5Var != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var).c("o6", "invalid scheme - open internal native");
                }
                iC = o6Var.c(str, str2, str3, t6Var);
            } else if (str4.equals("EX_NATIVE")) {
                f5 f5Var15 = o6Var.g;
                if (f5Var15 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var15).c("o6", "open external native");
                }
                f5 f5Var16 = o6Var.g;
                if (f5Var16 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var16).a("o6", "In processOpenExternalNativeRequest");
                }
                int iA2 = x3.a(o6Var.a, str3, o6Var.e, str, o6Var.g);
                if (iA2 == 0 || iA2 == 1) {
                    if (t6Var != null) {
                        t6Var.g = "EX_NATIVE";
                    }
                    h6 h6Var7 = h6.LPStartSuccess;
                    l6.a(h6Var7, t6Var, (Integer) null, i6.a(h6Var7, "funnelState", o6Var));
                    o6Var.c(str, str2, str3);
                    f5 f5Var17 = o6Var.g;
                    if (f5Var17 != null) {
                        wh.p.f("o6", "TAG");
                        ((g5) f5Var17).c("o6", "External Native handled successfully");
                    }
                } else {
                    iC = o6Var.d(str, str2, str3, t6Var);
                }
            } else {
                f5Var = o6Var.g;
                if (f5Var != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var).c("o6", "invalid scheme - open internal native");
                }
                iC = o6Var.c(str, str2, str3, t6Var);
            }
        } else if (str4.equals("DEFAULT")) {
            f5Var2 = o6Var.g;
            if (f5Var2 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var2).c("o6", "default - internal native");
            }
            iC = o6Var.c(str, str2, str3, t6Var);
        } else {
            f5Var = o6Var.g;
            if (f5Var != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var).c("o6", "invalid scheme - open internal native");
            }
            iC = o6Var.c(str, str2, str3, t6Var);
        }
        if (iC == 0 || iC == 1) {
            return new m6(1);
        }
        if (t6Var != null) {
            t6Var.g = o6Var.b.b;
        }
        h6 h6Var8 = h6.LPBrowserOpenFailed;
        l6.a(h6Var8, t6Var, Integer.valueOf(iC), i6.a(h6Var8, "funnelState", o6Var));
        return new m6(2, Integer.valueOf(iC));
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    public final m6 b(String str, String str2, String str3, t6 t6Var) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var).c("o6", "In processInMobiNativeBrowserScheme");
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            Ra ra = this.d;
            if (ra != null) {
                wh.p.g("Invalid URL", "message");
                ra.a.a(str2, "Invalid URL", str);
            }
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var2).c("o6", "InMobiNativeBrowserScheme url is Empty or null");
            }
            h6 h6Var = h6.LPStartFailed;
            l6.a(h6Var, t6Var, (Integer) 8001, (vh.p) i6.a(h6Var, "funnelState", this));
            return new m6(3, 8001);
        }
        int iA = x3.a(this.a, queryParameter, this.e, str, this.g);
        if (t6Var != null) {
            t6Var.g = "EX_NATIVE";
        }
        if (iA == 0 || iA == 1) {
            h6 h6Var2 = h6.LPStartSuccess;
            l6.a(h6Var2, t6Var, (Integer) null, i6.a(h6Var2, "funnelState", this));
            c(str, str2, str3);
            f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var3).c("o6", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new m6(1);
        }
        Ra ra2 = this.d;
        if (ra2 != null) {
            wh.p.g("Invalid URL", "message");
            ra2.a.a(str2, "Invalid URL", str);
        }
        f5 f5Var4 = this.g;
        if (f5Var4 != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var4).c("o6", "InmobiNativeBrowser scheme url handling failed");
        }
        h6 h6Var3 = h6.LPBrowserOpenFailed;
        l6.a(h6Var3, t6Var, Integer.valueOf(iA), i6.a(h6Var3, "funnelState", this));
        return new m6(2, Integer.valueOf(iA));
    }

    public final int c(String str, String str2, String str3, t6 t6Var) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var).a("o6", "In processInternalNativeRequest");
        }
        try {
            return d(str, str2, str3, t6Var);
        } catch (Exception e) {
            Ra ra = this.d;
            if (ra != null) {
                wh.p.g("Unexpected error", "message");
                ra.a.a(str2, "Unexpected error", "open");
            }
            I6.a((byte) 1, "InMobi", "Failed to open URL SDK encountered unexpected error");
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("o6", Ed.a(e, j6.a("o6", "TAG", "SDK encountered unexpected error in handling open() request from creative ")));
            }
            return 9;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o6(Context context, p6 p6Var, c2 c2Var, Ra ra, Aa aa, u6 u6Var, f5 f5Var) {
        wh.p.g(context, "context");
        wh.p.g(p6Var, "landingPageState");
        wh.p.g(aa, "redirectionValidator");
        this.a = context;
        this.b = p6Var;
        this.c = c2Var;
        this.d = ra;
        this.e = (V1) aa;
        this.f = u6Var;
        this.g = f5Var;
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    public final int d(String str, String str2, String str3, t6 t6Var) {
        wh.p.g(str, "api");
        f5 f5Var = this.g;
        if (f5Var != null) {
            ((g5) f5Var).c("o6", k6.a("o6", "TAG", "processOpenCCTRequest - url - ", str3));
        }
        if (t6Var != null) {
            t6Var.g = "IN_NATIVE";
        }
        if (str3 == null || (fi.y.O(str3, "http", false, 2, null) && !URLUtil.isValidUrl(str3))) {
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var2).c("o6", str + " called with invalid url (" + str3 + ')');
            }
            Ra ra = this.d;
            if (ra != null) {
                wh.p.g("Invalid URL", "message");
                ra.a.a(str2, "Invalid URL", str);
            }
            h6 h6Var = h6.LPStartFailed;
            l6.a(h6Var, t6Var, (Integer) 3, (vh.p) i6.a(h6Var, "funnelState", this));
            return 3;
        }
        String strA = s3.a(this.a);
        try {
            boolean z = this.b.c;
            if (strA != null && z) {
                new h2(str3, null, this.a, this.c, this.e, t6Var, str).a();
                f5 f5Var3 = this.g;
                if (f5Var3 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var3).c("o6", "Default and Internal Native handled successfully");
                }
                return 0;
            }
            f5 f5Var4 = this.g;
            if (f5Var4 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var4).a("o6", "ChromeCustomTab fallback to Embedded");
            }
            return a(str3, str, t6Var);
        } catch (Exception unused) {
            try {
                int iA = w2.a(this.a, str3, this.e, str);
                if (iA != 0 && iA != 1) {
                    return iA;
                }
                Ra ra2 = this.d;
                if (ra2 != null) {
                    Ya.a(ra2.a, str, str2, str3);
                }
                Ra ra3 = this.d;
                if (ra3 != null) {
                    ra3.a.getListener().a();
                }
                if (t6Var != null) {
                    t6Var.g = "EX_NATIVE";
                }
                h6 h6Var2 = h6.LPStartSuccess;
                wh.p.g(h6Var2, "funnelState");
                l6.a(h6Var2, t6Var, (Integer) null, new n6(this));
                return iA;
            } catch (Exception e) {
                f5 f5Var5 = this.g;
                if (f5Var5 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var5).a("o6", "Exception occurred while opening External ", e);
                }
                return 9;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    public final void e(String str, String str2, String str3, t6 t6Var) {
        try {
            w2.a(this.a, str2, this.e, "openExternal");
            h6 h6Var = h6.LPStartSuccess;
            l6.a(h6Var, t6Var, (Integer) null, i6.a(h6Var, "funnelState", this));
            c("openExternal", str, str2);
        } catch (ActivityNotFoundException e) {
            a(this, str, str2, str3, t6Var, e);
        } catch (NullPointerException e2) {
            a(this, str, str2, str3, t6Var, e2);
        } catch (URISyntaxException e3) {
            a(this, str, str2, str3, t6Var, e3);
        } catch (Exception e4) {
            h6 h6Var2 = h6.LPBrowserOpenFailed;
            l6.a(h6Var2, t6Var, (Integer) 9, (vh.p) i6.a(h6Var2, "funnelState", this));
            Ra ra = this.d;
            if (ra != null) {
                wh.p.g("Unexpected error", "message");
                ra.a.a(str, "Unexpected error", "openExternal");
            }
            wh.p.f("o6", "TAG");
            I6.a((byte) 1, "o6", "Could not open URL SDK encountered an unexpected error");
            f5 f5Var = this.g;
            if (f5Var != null) {
                ((g5) f5Var).b("o6", Ed.a(e4, j6.a("o6", "TAG", "SDK encountered unexpected error in handling openExternal() request from creative ")));
            }
        }
    }

    public final void c(String str, String str2, String str3) {
        Ra ra = this.d;
        if (ra != null) {
            ra.a.getListener().a();
        }
        Ra ra2 = this.d;
        if (ra2 != null) {
            Ya.a(ra2.a, str, str2, str3);
        }
    }

    public final void b(String str, String str2, String str3) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var).c("o6", str + " called with invalid url (" + str3 + ')');
        }
        Ra ra = this.d;
        if (ra != null) {
            wh.p.g("Invalid URL", "message");
            ra.a.a(str2, "Invalid URL", str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x011c */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (a(r20, r21, r22, r23).a == 1) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.String r20, java.lang.String r21, java.lang.String r22, com.inmobi.media.t6 r23, com.inmobi.media.g2 r24) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.o6.a(java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.t6, com.inmobi.media.g2):int");
    }

    public final m6 a(String str, String str2, String str3, t6 t6Var) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var).a("o6", "In processInMobiDeepLinkScheme");
        }
        Uri uri = Uri.parse(str3);
        int iA = a(str, uri.getQueryParameter("primaryUrl"), uri.getQueryParameter("primaryTrackingUrl"));
        if (iA != 0 && iA != 1) {
            int iA2 = a(str, uri.getQueryParameter("fallbackUrl"), uri.getQueryParameter("fallbackTrackingUrl"));
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            if (iA2 != 0 && iA2 != 1) {
                Ra ra = this.d;
                if (ra != null) {
                    wh.p.g("Invalid URL", "message");
                    ra.a.a(str2, "Invalid URL", str);
                }
                f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var2).c("o6", "InMobiDeepLinkScheme Fallback Url handling failed");
                }
                h6 h6Var = h6.LPBrowserOpenFailed;
                l6.a(h6Var, t6Var, Integer.valueOf(iA2), i6.a(h6Var, "funnelState", this));
                return new m6(2, Integer.valueOf(iA2));
            }
            f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var3).c("o6", "InMobiDeepLinkScheme Fallback Url handled successfully");
            }
            h6 h6Var2 = h6.LPStartSuccess;
            l6.a(h6Var2, t6Var, (Integer) null, i6.a(h6Var2, "funnelState", this));
            c(str, str2, str3);
            return new m6(1);
        }
        f5 f5Var4 = this.g;
        if (f5Var4 != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var4).c("o6", "InMobiDeepLinkScheme Primary Url handled successfully");
        }
        if (t6Var != null) {
            t6Var.g = "EX_NATIVE";
        }
        h6 h6Var3 = h6.LPStartSuccess;
        l6.a(h6Var3, t6Var, (Integer) null, i6.a(h6Var3, "funnelState", this));
        c(str, str2, str3);
        return new m6(1);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    public final int a(String str, String str2, String str3) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var).c("o6", "inMobiDeepLinkSchemeUrlHandled - url - " + str2 + " trackingUrl " + str3);
        }
        if (str2 != null && str2.length() != 0) {
            int iA = x3.a(this.a, str2, this.e, str, this.g);
            if (iA != 0 && iA != 1) {
                f5 f5Var2 = this.g;
                if (f5Var2 == null) {
                    return iA;
                }
                wh.p.f("o6", "TAG");
                ((g5) f5Var2).c("o6", "InMobiDeepLinkScheme scheme applink/http url handling failed");
                return iA;
            }
            if (y2.a(str3)) {
                u2 u2Var = u2.a;
                wh.p.d(str3);
                u2Var.a(str3, true, this.g);
            } else {
                f5 f5Var3 = this.g;
                if (f5Var3 != null) {
                    wh.p.f("o6", "TAG");
                    ((g5) f5Var3).b("o6", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                }
            }
            f5 f5Var4 = this.g;
            if (f5Var4 != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var4).c("o6", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
            }
            return 0;
        }
        f5 f5Var5 = this.g;
        if (f5Var5 == null) {
            return 2;
        }
        wh.p.f("o6", "TAG");
        ((g5) f5Var5).b("o6", "InMobiDeepLinkScheme url is Empty or null");
        return 2;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.inmobi.media.Aa, com.inmobi.media.V1] */
    public final int a(String str, String str2, t6 t6Var) {
        t6 t6Var2;
        wh.p.g(str, "url");
        wh.p.g(str2, "api");
        if (t6Var != null) {
            t6Var.g = "IN_CUSTOM";
        }
        if (str.length() == 0) {
            f5 f5Var = this.g;
            if (f5Var != null) {
                wh.p.f("o6", "TAG");
                ((g5) f5Var).b("o6", "processOpenEmbeddedRequest failed due to empty URL");
            }
            h6 h6Var = h6.LPStartFailed;
            l6.a(h6Var, t6Var, (Integer) null, i6.a(h6Var, "funnelState", this));
            return 2;
        }
        if (j1.a(this.a, str, this.e, str2, this.g)) {
            return 0;
        }
        Uri uri = Uri.parse(str);
        wh.p.f(uri, "parse(...)");
        if (w2.a(uri)) {
            Intent intent = new Intent(this.a, (Class<?>) InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
            intent.putExtra("viewTouchTimestamp", this.e.getViewTouchTimestamp());
            if (t6Var != null) {
                u6 u6Var = t6Var.a;
                String str3 = t6Var.b;
                int i2 = t6Var.c;
                long j = t6Var.d;
                wh.p.g(u6Var, "landingPageTelemetryMetaData");
                wh.p.g(str3, "urlType");
                t6Var2 = new t6(u6Var, str3, i2, j);
                h6 h6Var2 = h6.LPClickStart;
                t6Var2.f = 2;
                ih.s sVar = ih.s.a;
            } else {
                t6Var2 = null;
            }
            intent.putExtra("lpTelemetryControlInfo", t6Var2);
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String string = UUID.randomUUID().toString();
                wh.p.f(string, "toString(...)");
                HashMap map = S4.a;
                String string2 = string.toString();
                wh.p.g(string2, "key");
                wh.p.g(f5Var2, "obj");
                S4.a.put(string2, new WeakReference(f5Var2));
                intent.putExtra("loggerCacheKey", string);
            }
            Ra ra = this.d;
            if (ra != null) {
                wh.p.g(intent, "intent");
                intent.putExtra("creativeId", ra.a.getCreativeId());
                intent.putExtra("impressionId", ra.a.getImpressionId());
                intent.putExtra("placementId", ra.a.getPlacementId());
                SparseArray sparseArray = InMobiAdActivity.k;
                Ya ya = ra.a;
                InMobiAdActivity.l = ya;
                Kb.a.a(ya.getContainerContext(), intent);
            }
            h6 h6Var3 = h6.LPStartSuccess;
            l6.a(h6Var3, t6Var, (Integer) null, i6.a(h6Var3, "funnelState", this));
            Ra ra2 = this.d;
            if (ra2 != null) {
                Ya.a(ra2.a, null, null, str);
            }
            return 1;
        }
        f5 f5Var3 = this.g;
        if (f5Var3 != null) {
            wh.p.f("o6", "TAG");
            ((g5) f5Var3).b("o6", "Embedded request unable to handle ".concat(str));
        }
        return 10;
    }

    public static final void a(o6 o6Var, String str, String str2, String str3, t6 t6Var, Exception exc) {
        f5 f5Var = o6Var.g;
        if (f5Var != null) {
            ((g5) f5Var).b("o6", Ed.a(exc, j6.a("o6", "TAG", "Error message in processing openExternal: ")));
        }
        Ra ra = o6Var.d;
        if (ra != null) {
            StringBuilder sb = new StringBuilder("Cannot resolve URI (");
            try {
                String strEncode = URLEncoder.encode(str2, "UTF-8");
                wh.p.d(strEncode);
                str2 = strEncode;
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(str2);
            sb.append(')');
            String string = sb.toString();
            wh.p.g(string, "message");
            ra.a.a(str, string, "openExternal");
        }
        if (str3 != null) {
            o6Var.e(str, str3, null, t6Var);
        }
    }
}
