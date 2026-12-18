package vm;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class c implements d {
    public abstract InputStream a() throws IOException;

    @Override // vm.d
    public void close() {
        wm.b.d().a();
    }

    @Override // vm.d
    public InputStream open() throws IOException {
        return a();
    }
}
