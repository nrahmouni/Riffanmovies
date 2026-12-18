package org.fourthline.cling.model.meta;

import il.f;
import il.k;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import ql.l;

/* JADX INFO: compiled from: Action.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a<S extends l> {
    public static final Logger f = Logger.getLogger(a.class.getName());
    public final String a;
    public final ActionArgument[] b;
    public final ActionArgument[] c;
    public final ActionArgument[] d;
    public S e;

    public ActionArgument[] a() {
        return this.b;
    }

    public ActionArgument<S>[] c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public ActionArgument<S>[] f() {
        return this.d;
    }

    public S g() {
        return this.e;
    }

    public void j(S s) {
        if (this.e != null) {
            throw new IllegalStateException("Final value has been set already, model is immutable");
        }
        this.e = s;
    }

    public List<k> k() {
        ArrayList arrayList = new ArrayList();
        if (d() == null || d().length() == 0) {
            arrayList.add(new k(getClass(), "name", "Action without name of: " + g()));
        } else if (!f.f(d())) {
            Logger logger = f;
            logger.warning("UPnP specification violation of: " + g().d());
            logger.warning("Invalid action name: " + this);
        }
        for (ActionArgument actionArgument : a()) {
            if (g().h(actionArgument.f()) == null) {
                arrayList.add(new k(getClass(), "arguments", "Action argument references an unknown state variable: " + actionArgument.f()));
            }
        }
        ActionArgument actionArgument2 = null;
        int i = 0;
        int i2 = 0;
        for (ActionArgument actionArgument3 : a()) {
            if (actionArgument3.h()) {
                if (actionArgument3.d() == ActionArgument.Direction.IN) {
                    Logger logger2 = f;
                    logger2.warning("UPnP specification violation of :" + g().d());
                    logger2.warning("Input argument can not have <retval/>");
                } else {
                    if (actionArgument2 != null) {
                        Logger logger3 = f;
                        logger3.warning("UPnP specification violation of: " + g().d());
                        logger3.warning("Only one argument of action '" + d() + "' can be <retval/>");
                    }
                    i2 = i;
                    actionArgument2 = actionArgument3;
                }
            }
            i++;
        }
        if (actionArgument2 != null) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (a()[i3].d() == ActionArgument.Direction.OUT) {
                    Logger logger4 = f;
                    logger4.warning("UPnP specification violation of: " + g().d());
                    logger4.warning("Argument '" + actionArgument2.e() + "' of action '" + d() + "' is <retval/> but not the first OUT argument");
                }
            }
        }
        for (ActionArgument actionArgument4 : this.b) {
            arrayList.addAll(actionArgument4.j());
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(getClass().getSimpleName());
        sb.append(", Arguments: ");
        sb.append(a() != null ? Integer.valueOf(a().length) : "NO ARGS");
        sb.append(") ");
        sb.append(d());
        return sb.toString();
    }

    public a(String str, ActionArgument[] actionArgumentArr) {
        this.a = str;
        if (actionArgumentArr != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ActionArgument actionArgument : actionArgumentArr) {
                actionArgument.i(this);
                if (actionArgument.d().equals(ActionArgument.Direction.IN)) {
                    arrayList.add(actionArgument);
                }
                if (actionArgument.d().equals(ActionArgument.Direction.OUT)) {
                    arrayList2.add(actionArgument);
                }
            }
            this.b = actionArgumentArr;
            this.c = (ActionArgument[]) arrayList.toArray(new ActionArgument[arrayList.size()]);
            this.d = (ActionArgument[]) arrayList2.toArray(new ActionArgument[arrayList2.size()]);
            return;
        }
        this.b = new ActionArgument[0];
        this.c = new ActionArgument[0];
        this.d = new ActionArgument[0];
    }

    public ActionArgument<S> b(String str) {
        for (ActionArgument<S> actionArgument : c()) {
            if (actionArgument.g(str)) {
                return actionArgument;
            }
        }
        return null;
    }

    public ActionArgument<S> e(String str) {
        for (ActionArgument<S> actionArgument : f()) {
            if (actionArgument.e().equals(str)) {
                return actionArgument;
            }
        }
        return null;
    }

    public boolean h() {
        if (a() != null && a().length > 0) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (f() != null && f().length > 0) {
            return true;
        }
        return false;
    }
}
