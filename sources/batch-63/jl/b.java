package jl;

import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;
import ql.l;

/* JADX INFO: compiled from: ActionArgumentValue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b<S extends l> extends il.l {
    public final ActionArgument<S> d;

    public ActionArgument<S> d() {
        return this.d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(ActionArgument<S> actionArgument, Object obj) throws InvalidValueException {
        Datatype datatypeC = actionArgument.c();
        if (obj != null && obj.getClass().isEnum()) {
            obj = obj.toString();
        }
        super(datatypeC, obj);
        this.d = actionArgument;
    }
}
