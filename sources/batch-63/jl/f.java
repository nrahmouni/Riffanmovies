package jl;

import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.types.ErrorCode;
import ql.m;

/* JADX INFO: compiled from: QueryStateVariableExecutor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f extends a {
    public void b(d<ql.f> dVar, Object obj) throws Exception {
        if (dVar.a() instanceof org.fourthline.cling.model.meta.b) {
            if (!((ql.f) dVar.a().g()).u()) {
                dVar.i(new ActionException(ErrorCode.INVALID_ACTION, "This service does not support querying state variables"));
                return;
            } else {
                f(dVar, obj);
                return;
            }
        }
        throw new IllegalStateException("This class can only execute QueryStateVariableAction's, not: " + dVar.a());
    }

    public void f(d<ql.f> dVar, Object obj) throws Exception {
        ql.f fVar = (ql.f) dVar.a().g();
        String string = dVar.d("varName").toString();
        m mVarH = fVar.h(string);
        if (mVarH != null) {
            tl.c cVarN = fVar.n(mVarH.b());
            if (cVarN != null) {
                try {
                    e(dVar, dVar.a().e("return"), cVarN.c(mVarH, obj).toString());
                    return;
                } catch (Exception e) {
                    throw new ActionException(ErrorCode.ACTION_FAILED, e.getMessage());
                }
            } else {
                throw new ActionException(ErrorCode.ARGUMENT_VALUE_INVALID, "No accessor for state variable, can't read state: " + string);
            }
        }
        throw new ActionException(ErrorCode.ARGUMENT_VALUE_INVALID, "No state variable found: " + string);
    }
}
