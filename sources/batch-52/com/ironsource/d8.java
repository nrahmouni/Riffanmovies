package com.ironsource;

import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d8 implements hf {
    private final Boolean a;
    private final Integer b;
    private final l8 c;

    public d8(Boolean bool, Integer num, l8 l8Var) {
        this.a = bool;
        this.b = num;
        this.c = l8Var;
    }

    public /* synthetic */ d8(Boolean bool, Integer num, l8 l8Var, int i, wh.i iVar) {
        this(bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : l8Var);
    }

    private final Object a(l8 l8Var) {
        return new e8(this.a, this.b, l8Var).a();
    }

    public Object a() {
        la laVar;
        Throwable th = Result.exceptionOrNull-impl(new ma(this.a).a());
        if (th != null) {
            return Result.constructor-impl(kotlin.c.a(th));
        }
        Boolean bool = this.a;
        if (bool != null) {
            bool.booleanValue();
            laVar = new la(this.a.booleanValue());
        } else {
            laVar = null;
        }
        return Result.constructor-impl(laVar);
    }

    public Object b() {
        cp cpVar;
        Integer num;
        l8 l8Var = l8.f;
        Throwable th = Result.exceptionOrNull-impl(a(l8Var));
        if (th != null) {
            return Result.constructor-impl(kotlin.c.a(th));
        }
        if (!wh.p.b(this.a, Boolean.TRUE) || (num = this.b) == null) {
            cpVar = null;
        } else {
            num.intValue();
            cpVar = new cp(l8Var.a(this.b), null, 2, null);
        }
        return Result.constructor-impl(cpVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031 */
    public Object c() {
        ot otVar;
        Integer num;
        Throwable th = Result.exceptionOrNull-impl(a(this.c));
        if (th != null) {
            return Result.constructor-impl(kotlin.c.a(th));
        }
        if (!wh.p.b(this.a, Boolean.TRUE) || (num = this.b) == null) {
            otVar = null;
        } else {
            int iIntValue = num.intValue();
            l8 l8Var = this.c;
            if (l8Var != null) {
                otVar = new ot(iIntValue, l8Var);
            } else {
                otVar = null;
            }
        }
        return Result.constructor-impl(otVar);
    }

    public final Boolean d() {
        return this.a;
    }

    public final Integer e() {
        return this.b;
    }

    public final l8 f() {
        return this.c;
    }
}
