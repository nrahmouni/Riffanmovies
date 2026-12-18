package c5;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface f {

    /* JADX INFO: compiled from: DataSource.java */
    public interface a {
        f createDataSource();
    }

    void a(q qVar);

    long b(h hVar) throws IOException;

    void close() throws IOException;

    @Nullable
    Uri getUri();

    int read(byte[] bArr, int i, int i2) throws IOException;

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.emptyMap();
    }
}
