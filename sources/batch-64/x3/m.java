package x3;

import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: ElementaryStreamReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface m {
    void a(e5.r rVar) throws ParserException;

    void b(o3.i iVar, h0.d dVar);

    void packetFinished();

    void packetStarted(long j, int i);

    void seek();
}
