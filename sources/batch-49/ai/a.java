package ai;

import kotlin.random.Random;
import wh.p;

/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a extends Random {
    public abstract java.util.Random a();

    public int nextInt() {
        return a().nextInt();
    }

    public byte[] nextBytes(byte[] bArr) {
        p.g(bArr, "array");
        a().nextBytes(bArr);
        return bArr;
    }

    public int nextInt(int i) {
        return a().nextInt(i);
    }

    public int nextBits(int i) {
        return d.g(a().nextInt(), i);
    }

    public boolean nextBoolean() {
        return a().nextBoolean();
    }

    public double nextDouble() {
        return a().nextDouble();
    }

    public float nextFloat() {
        return a().nextFloat();
    }

    public long nextLong() {
        return a().nextLong();
    }
}
