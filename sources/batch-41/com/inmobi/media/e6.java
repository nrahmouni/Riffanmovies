package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e6 {
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public final SharedPreferences a;

    public static final e6 a(Context context, String str) {
        return d6.a(context, str);
    }

    public final boolean a(String str) {
        wh.p.g(str, "key");
        wh.p.g(str, "key");
        if (!this.a.contains(str)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(str);
        editorEdit.apply();
        return true;
    }

    public final void b() {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public e6(Context context, String str) {
        this.a = context.getSharedPreferences(str, 0);
    }

    public static void a(e6 e6Var, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        e6Var.getClass();
        wh.p.g(str, "key");
        SharedPreferences.Editor editorEdit = e6Var.a.edit();
        editorEdit.putString(str, str2);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void a(e6 e6Var, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        e6Var.a(str, i, z);
    }

    public final void a(String str, int i, boolean z) {
        wh.p.g(str, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putInt(str, i);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void a(e6 e6Var, String str, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        e6Var.a(str, j, z);
    }

    public final void a(String str, long j, boolean z) {
        wh.p.g(str, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putLong(str, j);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static void a(e6 e6Var, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        e6Var.getClass();
        wh.p.g(str, "key");
        SharedPreferences.Editor editorEdit = e6Var.a.edit();
        editorEdit.putBoolean(str, z);
        if (z2) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
