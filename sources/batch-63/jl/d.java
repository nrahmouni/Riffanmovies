package jl;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.InvalidValueException;
import ql.l;

/* JADX INFO: compiled from: ActionInvocation.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d<S extends l> {
    public final org.fourthline.cling.model.meta.a<S> a;
    public final rl.a b;
    public Map<String, b<S>> c;
    public Map<String, b<S>> d;
    public ActionException e;

    public d(org.fourthline.cling.model.meta.a<S> aVar) {
        this(aVar, null, null, null);
    }

    public d(org.fourthline.cling.model.meta.a<S> aVar, b<S>[] bVarArr, b<S>[] bVarArr2, rl.a aVar2) {
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = null;
        if (aVar == null) {
            throw new IllegalArgumentException("Action can not be null");
        }
        this.a = aVar;
        l(bVarArr);
        n(bVarArr2);
        this.b = aVar2;
    }

    public org.fourthline.cling.model.meta.a<S> a() {
        return this.a;
    }

    public rl.a b() {
        return this.b;
    }

    public ActionException c() {
        return this.e;
    }

    public b<S> e(ActionArgument<S> actionArgument) {
        return this.c.get(actionArgument.e());
    }

    public b<S> g(ActionArgument<S> actionArgument) {
        return this.d.get(actionArgument.e());
    }

    public Map<String, b<S>> h() {
        return Collections.unmodifiableMap(this.d);
    }

    public void i(ActionException actionException) {
        this.e = actionException;
    }

    public void j(String str, Object obj) throws InvalidValueException {
        k(new b<>(f(str), obj));
    }

    public void k(b<S> bVar) {
        this.c.put(bVar.d().e(), bVar);
    }

    public void l(b<S>[] bVarArr) {
        if (bVarArr == null) {
            return;
        }
        for (b<S> bVar : bVarArr) {
            this.c.put(bVar.d().e(), bVar);
        }
    }

    public void m(b<S> bVar) {
        this.d.put(bVar.d().e(), bVar);
    }

    public void n(b<S>[] bVarArr) {
        if (bVarArr == null) {
            return;
        }
        for (b<S> bVar : bVarArr) {
            this.d.put(bVar.d().e(), bVar);
        }
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") " + a();
    }

    public b<S> d(String str) {
        return e(f(str));
    }

    public ActionArgument<S> f(String str) {
        ActionArgument<S> actionArgumentB = a().b(str);
        if (actionArgumentB != null) {
            return actionArgumentB;
        }
        throw new IllegalArgumentException("Argument not found: " + str);
    }

    public d(ActionException actionException) {
        this.c = new LinkedHashMap();
        new LinkedHashMap();
        this.a = null;
        this.c = null;
        this.d = null;
        this.e = actionException;
        this.b = null;
    }
}
