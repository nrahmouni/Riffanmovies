package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class xF {
    public static boolean IlO(Context context) {
        return EO(context) != 0;
    }

    public static boolean lEW(Context context) {
        if (context == null) {
            return false;
        }
        int iEO = EO(context);
        char c = 5;
        if (iEO == 2) {
            c = 2;
        } else if (iEO == 3) {
            c = 3;
        } else if (iEO == 4) {
            c = 1;
        } else if (iEO == 5) {
            c = 4;
        } else if (iEO != 6) {
            c = 0;
        }
        return c != 0;
    }

    public static boolean IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }

    public static String Bc(Context context) {
        int iEO = EO(context);
        if (iEO != 2) {
            if (iEO != 3) {
                if (iEO != 4) {
                    if (iEO != 5) {
                        if (iEO != 6) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return "wifi";
            }
            return "3g";
        }
        return "2g";
    }

    public static boolean Cc(Context context) {
        if (EO(context) == 5) {
            return true;
        }
        return false;
    }

    public static int EO(Context context) {
        return wPn.IlO(context, 60000L);
    }

    public static int MY(Context context) {
        int iEO = EO(context);
        if (iEO != 1) {
            if (iEO == 4) {
                return 1;
            }
            if (iEO == 5) {
                return 4;
            }
            if (iEO == 6) {
                return 6;
            }
            return iEO;
        }
        return 0;
    }

    public static boolean tV(Context context) {
        if (EO(context) == 4) {
            return true;
        }
        return false;
    }

    public static boolean vCE(Context context) {
        if (EO(context) == 6) {
            return true;
        }
        return false;
    }
}
