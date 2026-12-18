package k4;

import j3.s0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ChunkSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface h {
    long a(long j, s0 s0Var);

    void d(d dVar);

    boolean f(d dVar, boolean z, Exception exc, long j);

    void g(long j, long j2, List<? extends l> list, f fVar);

    int getPreferredQueueSize(long j, List<? extends l> list);

    void maybeThrowError() throws IOException;
}
