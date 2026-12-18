package t3;

import o3.s;

/* JADX INFO: compiled from: Seeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface f extends s {
    long getDataEndPosition();

    long getTimeUs(long j);

    /* JADX INFO: compiled from: Seeker.java */
    public static class a extends s.b implements f {
        @Override // t3.f
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // t3.f
        public long getTimeUs(long j) {
            return 0L;
        }

        public a() {
            super(-9223372036854775807L);
        }
    }
}
