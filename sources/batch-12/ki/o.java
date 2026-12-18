package ki;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o<T> {
    public final b<T> a;
    public final int b;
    public final BufferOverflow c;
    public final kotlin.coroutines.d d;

    /* JADX WARN: Multi-variable type inference failed */
    public o(b<? extends T> bVar, int i, BufferOverflow bufferOverflow, kotlin.coroutines.d dVar) {
        this.a = bVar;
        this.b = i;
        this.c = bufferOverflow;
        this.d = dVar;
    }
}
