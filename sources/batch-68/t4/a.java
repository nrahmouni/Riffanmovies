package t4;

import e5.r;
import java.util.List;
import r4.e;

/* JADX INFO: compiled from: DvbDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a extends r4.c {
    public final b o;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        r rVar = new r(list.get(0));
        this.o = new b(rVar.E(), rVar.E());
    }

    public e v(byte[] bArr, int i, boolean z) {
        if (z) {
            this.o.r();
        }
        return new c(this.o.b(bArr, i));
    }
}
