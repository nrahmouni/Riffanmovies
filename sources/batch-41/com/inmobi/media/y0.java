package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y0 implements s1 {
    public final /* synthetic */ A0 a;

    @Override // com.inmobi.media.s1
    public final void a(k kVar, byte b) {
        wh.p.g(kVar, "assetBatch");
        A0 a0 = this.a;
        f5 f5Var = a0.f;
        if (f5Var != null) {
            String str = a0.d;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5Var).b(str, "onAssetsFetchFailure of batch " + kVar);
        }
    }

    public y0(A0 a0) {
        this.a = a0;
    }

    @Override // com.inmobi.media.s1
    public final void a(k kVar) {
        String str;
        wh.p.g(kVar, "assetBatch");
        A0 a0 = this.a;
        f5 f5Var = a0.f;
        if (f5Var != null) {
            String str2 = a0.d;
            wh.p.f(str2, "access$getTAG$p(...)");
            ((g5) f5Var).a(str2, "onAssetsFetchSuccess of batch " + kVar);
        }
        Set set = kVar.h;
        for (j jVar : kVar.g) {
            if (!jVar.i) {
                this.a.getClass();
                Iterator it = set.iterator();
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    za zaVar = (za) it.next();
                    if (wh.p.b(zaVar.b, jVar.b)) {
                        byte b = zaVar.a;
                        if (b != 2) {
                            if (b != 1) {
                                if (b != 0) {
                                    break;
                                }
                                str = "video";
                                break;
                            }
                            str = "gif";
                            break;
                        }
                        str = "image";
                        break;
                    }
                }
                Pair pairA = ih.i.a("latency", Long.valueOf(jVar.k));
                long length = 0;
                try {
                    String path = Uri.parse(jVar.c).getPath();
                    if (path != null) {
                        File file = new File(path);
                        if (file.exists()) {
                            length = file.length();
                        }
                    }
                } catch (Exception unused) {
                    wh.p.f("s4", "TAG");
                }
                Map mapM = kotlin.collections.a.m(new Pair[]{pairA, ih.i.a("size", Float.valueOf((length * 1.0f) / 1024)), ih.i.a("assetType", str), ih.i.a("networkType", E3.q())});
                String strB = this.a.c.b();
                if (strB != null) {
                    mapM.put("adType", strB);
                }
                this.a.b.b("AssetDownloaded", mapM);
            }
        }
        A0 a1 = this.a;
        f5 f5Var2 = a1.f;
        if (f5Var2 != null) {
            String str3 = a1.d;
            StringBuilder sbA = j6.a(str3, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            sbA.append(this.a.c);
            sbA.append(')');
            ((g5) f5Var2).a(str3, sbA.toString());
        }
    }
}
