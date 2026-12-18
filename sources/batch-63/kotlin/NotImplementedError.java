package kotlin;

import wh.i;
import wh.p;

/* JADX INFO: compiled from: Standard.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class NotImplementedError extends Error {
    public NotImplementedError() {
        this(null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotImplementedError(String str) {
        super(str);
        p.g(str, "message");
    }

    public /* synthetic */ NotImplementedError(String str, int i, i iVar) {
        this((i & 1) != 0 ? "An operation is not implemented." : str);
    }
}
