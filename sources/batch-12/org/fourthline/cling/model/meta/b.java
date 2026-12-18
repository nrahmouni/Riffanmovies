package org.fourthline.cling.model.meta;

import il.k;
import java.util.Collections;
import java.util.List;
import ql.l;

/* JADX INFO: compiled from: QueryStateVariableAction.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b<S extends l> extends a<S> {
    public b() {
        this(null);
    }

    @Override // org.fourthline.cling.model.meta.a
    public String d() {
        return "QueryStateVariable";
    }

    public b(S s) {
        super("QueryStateVariable", new ActionArgument[]{new ActionArgument("varName", "VirtualQueryActionInput", ActionArgument.Direction.IN), new ActionArgument("return", "VirtualQueryActionOutput", ActionArgument.Direction.OUT)});
        j(s);
    }

    @Override // org.fourthline.cling.model.meta.a
    public List<k> k() {
        return Collections.EMPTY_LIST;
    }
}
