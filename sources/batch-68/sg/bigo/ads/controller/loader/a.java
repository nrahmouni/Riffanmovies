package sg.bigo.ads.controller.loader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.b.g;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a {
    public static int a(c[] cVarArr) {
        c cVar = (c) k.b(cVarArr);
        if (cVar != null) {
            return cVar.w();
        }
        return 0;
    }

    public static void a(@NonNull Ad ad, String str) {
        c[] cVarArrA = a(ad);
        if (k.a(cVarArrA)) {
            return;
        }
        for (c cVar : cVarArrA) {
            cVar.a(str);
        }
    }

    public static void a(c[] cVarArr, int i) {
        if (k.a(cVarArr)) {
            return;
        }
        for (c cVar : cVarArr) {
            if (cVar != null) {
                cVar.b(i);
            }
        }
    }

    public static void a(c[] cVarArr, int i, int i3, boolean z) {
        if (k.a(cVarArr)) {
            return;
        }
        for (c cVar : cVarArr) {
            if (cVar != null) {
                cVar.a(i, i3, z);
            }
        }
    }

    @Nullable
    public static c[] a(@NonNull Ad ad) {
        if (ad instanceof g) {
            return ((g) ad).a();
        }
        if (ad instanceof sg.bigo.ads.ad.c) {
            return new c[]{((sg.bigo.ads.ad.c) ad).f()};
        }
        return null;
    }

    @Nullable
    public static c[] a(@NonNull sg.bigo.ads.api.core.g... gVarArr) {
        if (k.a(gVarArr)) {
            return null;
        }
        c[] cVarArr = new c[gVarArr.length];
        for (int i = 0; i < gVarArr.length; i++) {
            cVarArr[i] = gVarArr[i].a;
        }
        return cVarArr;
    }
}
