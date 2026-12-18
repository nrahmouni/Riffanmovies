package com.bytedance.sdk.openadsdk.multipro.aidl.IlO;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.DmF;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class vCE extends com.bytedance.sdk.component.vCE.IlO.vCE.IlO {
    private static volatile vCE IlO;

    public Map IlO(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!DmF.IlO()) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.IlO.IlO.IlO(com.bytedance.sdk.openadsdk.multipro.Cc.IlO(cl.IlO()).IlO(uri, strArr, str, strArr2, str2));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static vCE MY() {
        if (IlO == null) {
            synchronized (vCE.class) {
                if (IlO == null) {
                    IlO = new vCE();
                }
            }
        }
        return IlO;
    }

    public String IlO(Uri uri) {
        if (DmF.IlO()) {
            return com.bytedance.sdk.openadsdk.multipro.Cc.IlO(cl.IlO()).IlO(uri);
        }
        return null;
    }

    public String IlO(Uri uri, ContentValues contentValues) {
        Uri uriIlO;
        if (DmF.IlO() && (uriIlO = com.bytedance.sdk.openadsdk.multipro.Cc.IlO(cl.IlO()).IlO(uri, contentValues)) != null) {
            return uriIlO.toString();
        }
        return null;
    }

    public int IlO(Uri uri, String str, String[] strArr) {
        if (DmF.IlO()) {
            return com.bytedance.sdk.openadsdk.multipro.Cc.IlO(cl.IlO()).IlO(uri, str, strArr);
        }
        return 0;
    }

    public int IlO(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (DmF.IlO()) {
            return com.bytedance.sdk.openadsdk.multipro.Cc.IlO(cl.IlO()).IlO(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
