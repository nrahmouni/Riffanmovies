package com.facebook.ads.redexgen.exocustom;

import android.content.SharedPreferences;
import com.facebook.ads.redexgen.X.O7;
import com.facebook.ads.redexgen.X.O9;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0227gg implements O7 {
    public final SharedPreferences.Editor A00;

    public C0227gg(SharedPreferences.Editor editor) {
        this.A00 = editor;
    }

    public /* synthetic */ C0227gg(SharedPreferences.Editor editor, O9 o9) {
        this(editor);
    }

    public final C0227gg A00(String str, long j) {
        this.A00.putLong(str, j);
        return this;
    }

    public final C0227gg A01(String str, String str2) {
        this.A00.putString(str, str2);
        return this;
    }

    public final void A02() {
        this.A00.apply();
    }
}
