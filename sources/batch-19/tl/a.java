package tl;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: FieldStateVariableAccessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends c {
    public Field a;

    @Override // tl.c
    public Object b(Object obj) throws Exception {
        return om.d.b(this.a, obj);
    }

    public Field d() {
        return this.a;
    }

    @Override // tl.c
    public String toString() {
        return super.toString() + " Field: " + d();
    }

    public a(Field field) {
        this.a = field;
    }

    @Override // tl.c
    public Class<?> a() {
        return d().getType();
    }
}
