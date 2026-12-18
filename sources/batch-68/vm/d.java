package vm;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamProvider.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface d {
    void close();

    int getIndex();

    String getPath();

    InputStream open() throws IOException;
}
