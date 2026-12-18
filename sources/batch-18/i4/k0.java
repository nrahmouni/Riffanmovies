package i4;

/* JADX INFO: compiled from: ShuffleOrder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface k0 {
    k0 cloneAndClear();

    k0 cloneAndInsert(int i, int i2);

    k0 cloneAndRemove(int i, int i2);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i);

    int getPreviousIndex(int i);
}
