package ik;

import java.util.Locale;

/* JADX INFO: compiled from: BufferDateCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class f extends tk.i {
    public d p;
    public String q;

    public synchronized d g(long j2) {
        String strA = super.a(j2);
        if (strA == this.q) {
            return this.p;
        }
        this.q = strA;
        h hVar = new h(strA);
        this.p = hVar;
        return hVar;
    }

    public f(String str, Locale locale) {
        super(str, locale);
    }
}
