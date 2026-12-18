package kotlinx.coroutines.channels;

import ih.s;
import kotlin.jvm.internal.FunctionReferenceImpl;
import pi.h;
import vh.q;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public /* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements q<BufferedChannel<?>, h<?>, Object, s> {
    public static final BufferedChannel$onReceiveCatching$1 INSTANCE = new BufferedChannel$onReceiveCatching$1();

    public BufferedChannel$onReceiveCatching$1() {
        super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((BufferedChannel<?>) obj, (h<?>) obj2, obj3);
        return s.a;
    }

    public final void invoke(BufferedChannel<?> bufferedChannel, h<?> hVar, Object obj) {
        bufferedChannel.A0(hVar, obj);
    }
}
