package kotlinx.coroutines.selects;

import ih.s;
import kotlin.jvm.internal.FunctionReferenceImpl;
import pi.h;
import vh.q;

/* JADX INFO: compiled from: OnTimeout.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements q<OnTimeout, h<?>, Object, s> {
    public static final OnTimeout$selectClause$1 INSTANCE = new OnTimeout$selectClause$1();

    public OnTimeout$selectClause$1() {
        super(3, OnTimeout.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((OnTimeout) obj, (h<?>) obj2, obj3);
        return s.a;
    }

    public final void invoke(OnTimeout onTimeout, h<?> hVar, Object obj) {
        onTimeout.c(hVar, obj);
    }
}
