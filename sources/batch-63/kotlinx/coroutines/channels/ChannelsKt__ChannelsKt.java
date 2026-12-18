package kotlinx.coroutines.channels;

import hi.h;
import ih.s;
import ji.m;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class ChannelsKt__ChannelsKt {
    public static final <E> Object a(m<? super E> mVar, E e) {
        Object objO = mVar.o(e);
        if (!(objO instanceof a.c)) {
            return a.b.c(s.a);
        }
        return ((a) h.f(null, new ChannelsKt__ChannelsKt$trySendBlocking$2(mVar, e, null), 1, null)).k();
    }
}
