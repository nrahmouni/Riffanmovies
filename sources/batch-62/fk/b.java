package fk;

import ek.i;
import ik.h;
import java.io.IOException;

/* JADX INFO: compiled from: BasicAuthentication.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b implements a {
    public ik.d a;

    @Override // fk.a
    public void a(i iVar) throws IOException {
        iVar.S(hk.i.C, this.a);
    }

    public b(d dVar) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        sb.append(tk.d.d(dVar.a() + ":" + dVar.getCredentials(), "ISO-8859-1"));
        this.a = new h(sb.toString());
    }
}
