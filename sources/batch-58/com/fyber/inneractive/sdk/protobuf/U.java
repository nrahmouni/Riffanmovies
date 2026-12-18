package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class U implements D0 {
    public final a0 a;
    public a0 b;
    public boolean c = false;

    public static void a(a0 a0Var, a0 a0Var2) {
        Q0 q0 = Q0.c;
        q0.getClass();
        q0.a(a0Var.getClass()).a(a0Var, a0Var2);
    }

    public final a0 b() {
        if (this.c) {
            return this.b;
        }
        this.b.makeImmutable();
        this.c = true;
        return this.b;
    }

    public final void c() {
        if (this.c) {
            a0 a0Var = (a0) this.b.dynamicMethod(Z.NEW_MUTABLE_INSTANCE);
            a(a0Var, this.b);
            this.b = a0Var;
            this.c = false;
        }
    }

    public final Object clone() {
        U uNewBuilderForType = this.a.newBuilderForType();
        a0 a0VarB = b();
        uNewBuilderForType.c();
        a(uNewBuilderForType.b, a0VarB);
        return uNewBuilderForType;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.F0
    public final E0 getDefaultInstanceForType() {
        return this.a;
    }

    public U(a0 a0Var) {
        this.a = a0Var;
        this.b = (a0) a0Var.dynamicMethod(Z.NEW_MUTABLE_INSTANCE);
    }

    public static void a(Iterable iterable, List list) {
        Charset charset = m0.a;
        iterable.getClass();
        if (iterable instanceof r0) {
            List listB = ((r0) iterable).b();
            r0 r0Var = (r0) list;
            int size = list.size();
            for (Object obj : listB) {
                if (obj == null) {
                    String str = "Element at index " + (r0Var.size() - size) + " is null.";
                    for (int size2 = r0Var.size() - 1; size2 >= size; size2--) {
                        r0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof s) {
                    r0Var.a((s) obj);
                } else {
                    r0Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof O0) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public final a0 a() {
        a0 a0VarB = b();
        if (a0VarB.isInitialized()) {
            return a0VarB;
        }
        throw new n1();
    }

    public final U a(w wVar, H h) throws IOException {
        c();
        try {
            Q0 q0 = Q0.c;
            a0 a0Var = this.b;
            q0.getClass();
            U0 u0A = q0.a(a0Var.getClass());
            a0 a0Var2 = this.b;
            x xVar = wVar.d;
            if (xVar == null) {
                xVar = new x(wVar);
            }
            u0A.a(a0Var2, xVar, h);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }
}
