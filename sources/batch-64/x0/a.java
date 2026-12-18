package x0;

import w0.c;

/* JADX INFO: compiled from: DefaultFlattener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a implements b {
    @Override // x0.b
    public CharSequence flatten(long j, int i, String str, String str2) {
        return Long.toString(j) + '|' + c.a(i) + '|' + str + '|' + str2;
    }
}
