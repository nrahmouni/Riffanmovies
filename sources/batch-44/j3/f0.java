package j3;

import com.google.android.exoplayer2.source.TrackGroupArray;

/* JADX INFO: compiled from: LoadControl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface f0 {
    void a(o0[] o0VarArr, TrackGroupArray trackGroupArray, a5.c cVar);

    c5.b getAllocator();

    long getBackBufferDurationUs();

    void onPrepared();

    void onReleased();

    void onStopped();

    boolean retainBackBufferFromKeyframe();

    boolean shouldContinueLoading(long j2, float f);

    boolean shouldStartPlayback(long j2, float f, boolean z);
}
