package j3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: BasePlayer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class d implements m0 {
    public final u0.c a = new u0.c();

    /* JADX INFO: compiled from: BasePlayer.java */
    public static final class a {
        public final m0.b a;
        public boolean b;

        public void b() {
            this.b = true;
        }

        public void a(b bVar) {
            if (this.b) {
                return;
            }
            bVar.a(this.a);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            return this.a.equals(((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public a(m0.b bVar) {
            this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: BasePlayer.java */
    public interface b {
        void a(m0.b bVar);
    }

    public final void l() {
        stop(false);
    }

    public final long g() {
        u0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -9223372036854775807L;
        }
        return currentTimeline.n(getCurrentWindowIndex(), this.a).c();
    }

    public final int getNextWindowIndex() {
        u0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -1;
        }
        return currentTimeline.e(getCurrentWindowIndex(), h(), getShuffleModeEnabled());
    }

    public final int getPreviousWindowIndex() {
        u0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -1;
        }
        return currentTimeline.l(getCurrentWindowIndex(), h(), getShuffleModeEnabled());
    }

    public final int h() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    public final boolean i() {
        if (getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0) {
            return true;
        }
        return false;
    }

    public final void j(long j2) {
        seekTo(getCurrentWindowIndex(), j2);
    }

    public final void next() {
        int nextWindowIndex = getNextWindowIndex();
        if (nextWindowIndex != -1) {
            k(nextWindowIndex);
        }
    }

    public final void previous() {
        int previousWindowIndex = getPreviousWindowIndex();
        if (previousWindowIndex != -1) {
            k(previousWindowIndex);
        }
    }

    public final void k(int i) {
        seekTo(i, -9223372036854775807L);
    }
}
