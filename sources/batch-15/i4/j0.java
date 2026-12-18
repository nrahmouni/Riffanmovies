package i4;

/* JADX INFO: compiled from: SequenceableLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface j0 {

    /* JADX INFO: compiled from: SequenceableLoader.java */
    public interface a<T extends j0> {
        void c(T t);
    }

    boolean continueLoading(long j);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j);
}
