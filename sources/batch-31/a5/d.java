package a5;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import i4.r;
import j3.p0;
import j3.u0;

/* JADX INFO: compiled from: TrackSelector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class d {

    @Nullable
    public a a;

    @Nullable
    public c5.c b;

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface a {
        void onTrackSelectionsInvalidated();
    }

    public abstract void d(Object obj);

    public abstract e e(p0[] p0VarArr, TrackGroupArray trackGroupArray, r.a aVar, u0 u0Var) throws ExoPlaybackException;

    public final c5.c a() {
        return (c5.c) e5.a.e(this.b);
    }

    public final void b(a aVar, c5.c cVar) {
        this.a = aVar;
        this.b = cVar;
    }

    public final void c() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.onTrackSelectionsInvalidated();
        }
    }
}
