package com.fyber.inneractive.sdk.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d1 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ f1 d;

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        if (i < this.d.b.size()) {
            return (Map.Entry) this.d.b.get(this.a);
        }
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return (Map.Entry) this.c.next();
    }

    public d1(f1 f1Var) {
        this.d = f1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a + 1 < this.d.b.size()) {
            return true;
        }
        if (!this.d.c.isEmpty()) {
            if (this.c == null) {
                this.c = this.d.c.entrySet().iterator();
            }
            if (this.c.hasNext()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        f1 f1Var = this.d;
        int i = f1.h;
        f1Var.a();
        if (this.a >= this.d.b.size()) {
            if (this.c == null) {
                this.c = this.d.c.entrySet().iterator();
            }
            this.c.remove();
            return;
        }
        f1 f1Var2 = this.d;
        int i2 = this.a;
        this.a = i2 - 1;
        f1Var2.a();
        Object obj = ((c1) f1Var2.b.remove(i2)).b;
        if (f1Var2.c.isEmpty()) {
            return;
        }
        Iterator it = f1Var2.c().entrySet().iterator();
        f1Var2.b.add(new c1(f1Var2, (Map.Entry) it.next()));
        it.remove();
    }
}
