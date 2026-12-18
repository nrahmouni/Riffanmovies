package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.ResolveInfo;
import java.net.URISyntaxException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class x3 {
    public static int a(Context context, String str, Aa aa, String str2, f5 f5Var) {
        wh.p.g(context, "context");
        wh.p.g(str, "url");
        wh.p.g(aa, "redirectionValidator");
        wh.p.g(str2, "api");
        if (f5Var != null) {
            ((g5) f5Var).c("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
        }
        if (str.length() == 0) {
            if (f5Var == null) {
                return 2;
            }
            ((g5) f5Var).c("DeeplinkHandler", "AppLink url is Empty or null");
            return 2;
        }
        try {
            ArrayList arrayListB = w2.b(context, str);
            if (!arrayListB.isEmpty()) {
                if (f5Var != null) {
                    ((g5) f5Var).c("DeeplinkHandler", "Resolve Info " + ((ResolveInfo) arrayListB.get(0)).activityInfo.name);
                }
                return a(context, str, (ResolveInfo) arrayListB.get(0), aa, str2, f5Var);
            }
            if (f5Var != null) {
                ((g5) f5Var).c("DeeplinkHandler", " Resolve Info Empty");
            }
            try {
                return w2.a(context, str, aa, str2);
            } catch (ActivityNotFoundException unused) {
                return a(context, str, null, aa, str2, f5Var);
            } catch (NullPointerException unused2) {
                return a(context, str, null, aa, str2, f5Var);
            } catch (SecurityException unused3) {
                if (f5Var != null) {
                    ((g5) f5Var).b("DeeplinkHandler", "SecurityException");
                }
                return 12;
            } catch (URISyntaxException unused4) {
                if (f5Var == null) {
                    return 5;
                }
                ((g5) f5Var).b("DeeplinkHandler", "uriSyntaxException");
                return 5;
            } catch (Exception e) {
                if (f5Var != null) {
                    ((g5) f5Var).b("DeeplinkHandler", "Exception: " + e);
                }
                return 9;
            }
        } catch (URISyntaxException unused5) {
            if (f5Var != null) {
                ((g5) f5Var).b("DeeplinkHandler", "URISyntaxException for url: ".concat(str));
            }
            return 5;
        }
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, Aa aa, String str2, f5 f5Var) {
        try {
            return w2.a(context, str, resolveInfo, aa, str2);
        } catch (ActivityNotFoundException unused) {
            if (f5Var != null) {
                ((g5) f5Var).b("DeeplinkHandler", g0.a("ActivityNotFoundException for url: ", str));
            }
            return 6;
        } catch (NullPointerException unused2) {
            if (f5Var != null) {
                ((g5) f5Var).b("DeeplinkHandler", g0.a("NullPointerException for url: ", str));
            }
            return 13;
        } catch (SecurityException unused3) {
            if (f5Var != null) {
                ((g5) f5Var).b("DeeplinkHandler", g0.a("SecurityException for url: ", str));
            }
            return 12;
        } catch (URISyntaxException unused4) {
            if (f5Var != null) {
                ((g5) f5Var).b("DeeplinkHandler", g0.a("URISyntaxException for url: ", str));
            }
            return 5;
        } catch (Exception e) {
            if (f5Var != null) {
                ((g5) f5Var).b("DeeplinkHandler", "Exception: " + e);
            }
            return 9;
        }
    }
}
