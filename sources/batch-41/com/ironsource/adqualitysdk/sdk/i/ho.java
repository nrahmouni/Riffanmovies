package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ho {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private a f158;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<Field> f159;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private hp f160;

    public class a {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private int f162;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private hp f163;

        private a() {
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void m92(hp hpVar) {
            this.f163 = hpVar;
            this.f162 = hpVar.m100();
        }

        /* JADX INFO: renamed from: ｋ */
        public boolean mo91(Field field) {
            if (this.f163 == null || (field.getModifiers() & this.f163.ﻛ()) != this.f163.ﻛ() || (field.getModifiers() & this.f163.ﾇ()) != 0 || this.f163.m101().contains(field.getType())) {
                return false;
            }
            if (this.f163.m99() ? field.getType().equals(this.f163.m98()) : this.f163.m98().isAssignableFrom(field.getType())) {
                int i = this.f162;
                if (i == 0) {
                    return true;
                }
                this.f162 = i - 1;
            }
            return false;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final hp m93() {
            return this.f163;
        }

        public /* synthetic */ a(ho hoVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final <T> Field m87(Class cls, Class<T> cls2) {
        Field fieldM88;
        synchronized (ju.class) {
            if (this.f160 == null) {
                this.f160 = new hp();
            }
            this.f160.m103(cls2);
            fieldM88 = m88(cls, this.f160);
        }
        return fieldM88;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Field m88(Class cls, hp hpVar) {
        synchronized (ju.class) {
            if (this.f159 == null) {
                this.f159 = new ArrayList();
            }
            this.f159.clear();
            m85(cls, hpVar, this.f159);
            if (this.f159.isEmpty()) {
                return null;
            }
            return this.f159.get(0);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Field m89(Class cls, final String str) {
        a aVar = new a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.ho.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ho.a
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final boolean mo91(Field field) {
                return field.getType().getName().toLowerCase().startsWith(str.toLowerCase());
            }
        };
        synchronized (ho.class) {
            if (this.f159 == null) {
                this.f159 = new ArrayList();
            }
            this.f159.clear();
            m82(cls, aVar, this.f159);
            if (this.f159.isEmpty()) {
                return null;
            }
            return this.f159.get(0);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Field[] m86(Class cls, boolean z, int i, List<String> list) {
        while (cls != null && !jz.ﻐ(cls, list)) {
            cls = cls.getSuperclass();
        }
        Field[] fieldArr = new Field[0];
        if (cls != null) {
            Field[] declaredFields = new Field[0];
            Field[] fields = new Field[0];
            try {
                declaredFields = cls.getDeclaredFields();
            } catch (Error unused) {
            }
            try {
                fields = cls.getFields();
            } catch (Error unused2) {
            }
            fieldArr = jz.ﾒ(declaredFields, fields);
            if (!z) {
                return fieldArr;
            }
            Class superclass = cls.getSuperclass();
            for (int i2 = 0; superclass != null && i2 != i; i2++) {
                try {
                    fieldArr = jz.ﾒ(fieldArr, superclass.getDeclaredFields());
                } catch (Error unused3) {
                }
                try {
                    fieldArr = jz.ﾒ(fieldArr, superclass.getFields());
                } catch (Error unused4) {
                }
                superclass = superclass.getSuperclass();
            }
        }
        return fieldArr;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m82(Class cls, a aVar, List<Field> list) {
        for (Field field : m83(cls, aVar.m93())) {
            if (aVar.mo91(field)) {
                field.setAccessible(true);
                list.add(field);
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m85(Class cls, hp hpVar, List<Field> list) {
        synchronized (ho.class) {
            if (this.f158 == null) {
                this.f158 = new a(this);
            }
            this.f158.m92(hpVar);
            m82(cls, this.f158, list);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<Field> m90(Class cls, hp hpVar) {
        ArrayList arrayList = new ArrayList();
        m85(cls, hpVar, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Field[] m83(Class cls, hp hpVar) {
        if (hpVar != null && hpVar.ﾒ()) {
            return m86(cls, hpVar.ﾒ(), hpVar.ｋ(), null);
        }
        try {
            return cls.getDeclaredFields();
        } catch (Error unused) {
            return cls.getFields();
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static hp.e m84() {
        return new hp.e();
    }
}
