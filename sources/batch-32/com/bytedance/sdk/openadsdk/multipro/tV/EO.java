package com.bytedance.sdk.openadsdk.multipro.tV;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.cl;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EO implements com.bytedance.sdk.openadsdk.multipro.IlO {
    private Context IlO;

    public Cursor IlO(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Map mapEO;
        if (!uri.getPath().split("/")[2].equals("get_all") || (mapEO = MY.EO(MY(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : mapEO.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = mapEO.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = "boolean";
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = "long";
            } else if (obj instanceof Float) {
                objArr[1] = "float";
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @NonNull
    public String IlO() {
        return "t_sp";
    }

    private Context MY() {
        Context context = this.IlO;
        return context == null ? cl.IlO() : context;
    }

    public String IlO(@NonNull Uri uri) {
        String[] strArrSplit = uri.getPath().split("/");
        String str = strArrSplit[2];
        String str2 = strArrSplit[3];
        if (str.equals("contain")) {
            return String.valueOf(MY.IlO(cl.IlO(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return MY.IlO(MY(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    public Uri IlO(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split("/")[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            MY.IlO(MY(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    public int IlO(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit[2].equals("clean")) {
            MY.MY(MY(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = strArrSplit[3];
        if (MY.IlO(MY(), uri.getQueryParameter("sp_file_name"), str2)) {
            MY.MY(MY(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    public int IlO(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        IlO(uri, contentValues);
        return 0;
    }
}
