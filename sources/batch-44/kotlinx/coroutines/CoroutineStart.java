package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: CoroutineStart.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* JADX INFO: compiled from: CoroutineStart.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            try {
                iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CoroutineStart.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <T> void invoke(l<? super mh.c<? super T>, ? extends Object> lVar, mh.c<? super T> cVar) {
        int i = a.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            ni.a.c(lVar, cVar);
            return;
        }
        if (i == 2) {
            mh.d.a(lVar, cVar);
        } else if (i == 3) {
            ni.b.a(lVar, cVar);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    public final <R, T> void invoke(p<? super R, ? super mh.c<? super T>, ? extends Object> pVar, R r, mh.c<? super T> cVar) {
        int i = a.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            ni.a.e(pVar, r, cVar, null, 4, null);
            return;
        }
        if (i == 2) {
            mh.d.b(pVar, r, cVar);
        } else if (i == 3) {
            ni.b.b(pVar, r, cVar);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
