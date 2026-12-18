package com.bytedance.sdk.openadsdk.multipro.EO;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.vCE.IlO.vCE;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.multipro.tV;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements com.bytedance.sdk.openadsdk.multipro.IlO {
    public static boolean IlO(String str) {
        if (cl.IlO() == null) {
            return false;
        }
        try {
            vCE vceTV = tV();
            if (vceTV != null) {
                return InneractiveMediationDefs.SHOW_HOUSE_AD_YES.equals(vceTV.IlO(Uri.parse(Cc() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public int IlO(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    public int IlO(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    public Cursor IlO(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    public Uri IlO(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @NonNull
    public String IlO() {
        return "t_frequent";
    }

    private static String Cc() {
        return tV.MY + "/t_frequent/";
    }

    public static String EO() {
        if (cl.IlO() == null) {
            return null;
        }
        try {
            vCE vceTV = tV();
            if (vceTV != null) {
                return vceTV.IlO(Uri.parse(Cc() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean MY() {
        if (cl.IlO() == null) {
            return false;
        }
        try {
            vCE vceTV = tV();
            if (vceTV != null) {
                return InneractiveMediationDefs.SHOW_HOUSE_AD_YES.equals(vceTV.IlO(Uri.parse(Cc() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static vCE tV() {
        try {
            if (cl.IlO() != null) {
                return com.bytedance.sdk.openadsdk.multipro.IlO.IlO.IlO(cl.IlO());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String IlO(@NonNull Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Bc.IlO.IlO().IlO(uri.getQueryParameter("rit")) ? InneractiveMediationDefs.SHOW_HOUSE_AD_YES : "false";
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Bc.IlO.IlO().MY() ? InneractiveMediationDefs.SHOW_HOUSE_AD_YES : "false";
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Bc.IlO.IlO().EO();
        }
        return null;
    }
}
