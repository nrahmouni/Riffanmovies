package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: SharedPreferences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SharedPreferencesKt {
    @SuppressLint({"ApplySharedPref"})
    public static final void edit(SharedPreferences sharedPreferences, boolean z, vh.l<? super SharedPreferences.Editor, ih.s> lVar) {
        wh.p.g(sharedPreferences, "<this>");
        wh.p.g(lVar, "action");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        wh.p.f(editorEdit, "editor");
        lVar.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void edit$default(SharedPreferences sharedPreferences, boolean z, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        wh.p.g(sharedPreferences, "<this>");
        wh.p.g(lVar, "action");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        wh.p.f(editorEdit, "editor");
        lVar.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
