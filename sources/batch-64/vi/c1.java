package vi;

import kotlinx.serialization.internal.TaggedDecoder;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class c1 extends TaggedDecoder<String> {
    public abstract String Z(String str, String str2);

    public String a0(ti.f fVar, int i) {
        wh.p.g(fVar, "desc");
        return fVar.f(i);
    }

    /* JADX INFO: renamed from: b0, reason: from bridge method before code generation */
    public final String V(ti.f fVar, int i) {
        wh.p.g(fVar, "<this>");
        return c0(a0(fVar, i));
    }

    public final String c0(String str) {
        wh.p.g(str, "nestedName");
        String str2 = (String) U();
        if (str2 == null) {
            str2 = "";
        }
        return Z(str2, str);
    }
}
