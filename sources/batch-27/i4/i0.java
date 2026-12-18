package i4;

import java.io.IOException;

/* JADX INFO: compiled from: SampleStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface i0 {
    int b(j3.e0 e0Var, m3.e eVar, boolean z);

    boolean isReady();

    void maybeThrowError() throws IOException;

    int skipData(long j);
}
