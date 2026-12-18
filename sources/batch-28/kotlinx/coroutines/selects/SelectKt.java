package kotlinx.coroutines.selects;

import hi.n;
import ih.s;
import mi.d0;
import vh.l;
import vh.q;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SelectKt {
    public static final q<Object, Object, Object, Object> a = new q() { // from class: kotlinx.coroutines.selects.SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    };
    public static final d0 b = new d0("STATE_REG");
    public static final d0 c = new d0("STATE_COMPLETED");
    public static final d0 d = new d0("STATE_CANCELLED");
    public static final d0 e = new d0("NO_RESULT");
    public static final d0 f = new d0("PARAM_CLAUSE_0");

    public static final TrySelectDetailedResult a(int i) {
        if (i == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (i == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (i == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (i == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i).toString());
    }

    public static final d0 i() {
        return f;
    }

    public static final boolean j(n<? super s> nVar, l<? super Throwable, s> lVar) {
        Object objR = nVar.r(s.a, null, lVar);
        if (objR == null) {
            return false;
        }
        nVar.B(objR);
        return true;
    }
}
