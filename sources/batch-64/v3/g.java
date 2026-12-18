package v3;

import java.io.IOException;
import o3.s;

/* JADX INFO: compiled from: OggSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface g {
    long a(o3.h hVar) throws InterruptedException, IOException;

    s createSeekMap();

    void startSeek(long j);
}
