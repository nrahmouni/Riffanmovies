package pi;

import kotlinx.coroutines.selects.OnTimeout;
import vh.l;

/* JADX INFO: compiled from: OnTimeout.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <R> void a(b<? super R> bVar, long j2, l<? super mh.c<? super R>, ? extends Object> lVar) {
        bVar.c(new OnTimeout(j2).b(), lVar);
    }
}
