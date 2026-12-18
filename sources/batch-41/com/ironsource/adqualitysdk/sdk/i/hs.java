package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hs {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private hs f176;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private dp f177;

    public static class b {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private hv f178;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private int f179;

        private b() {
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final hv m131() {
            return this.f178;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final boolean m132(Method method) {
            if (this.f178 == null || (method.getModifiers() & this.f178.ﻛ()) != this.f178.ﻛ() || (method.getModifiers() & this.f178.ﾇ()) != 0 || this.f178.ﱡ().contains(method.getReturnType())) {
                return false;
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (this.f178.ﭖ() != -1 && this.f178.ﭖ() != parameterTypes.length) {
                return false;
            }
            List list = this.f178.ﮐ();
            if (list != null) {
                if (list.size() != parameterTypes.length) {
                    return false;
                }
                for (int i = 0; i < list.size(); i++) {
                    if (!((Class) list.get(i)).equals(parameterTypes[i])) {
                        return false;
                    }
                }
            }
            if (this.f178.ﻏ() != null ? this.f178.ﺙ() ? method.getReturnType().equals(this.f178.ﻏ()) : this.f178.ﻏ().isAssignableFrom(method.getReturnType()) : true) {
                int i2 = this.f179;
                if (i2 == 0) {
                    return true;
                }
                this.f179 = i2 - 1;
            }
            return false;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m133(hv hvVar) {
            this.f178 = hvVar;
            this.f179 = hvVar.ﱟ();
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public hs() {
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m121(Class cls, hv hvVar, List<Method> list) {
        b bVar = new b((byte) 0);
        bVar.m133(hvVar);
        m123(cls, bVar, list);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static List<Method> m122(Class cls, hv hvVar) {
        ArrayList arrayList = new ArrayList();
        m121(cls, hvVar, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Method m124(Class cls, hv hvVar) {
        ArrayList arrayList = new ArrayList();
        m121(cls, hvVar, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Method) arrayList.get(0);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final hs m126() {
        return this.f176;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m130() {
        return this.f177.ｋ();
    }

    public hs(dp dpVar, hs hsVar) {
        this.f177 = dpVar;
        this.f176 = hsVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m123(Class cls, b bVar, List<Method> list) {
        List<Method> listAsList;
        hv hvVarM131 = bVar.m131();
        if (hvVarM131 != null && hvVarM131.ﾒ()) {
            listAsList = m120(cls, hvVarM131.ﾒ(), hvVarM131.ｋ());
        } else {
            listAsList = Arrays.asList(cls.getDeclaredMethods());
        }
        for (Method method : listAsList) {
            if (bVar.m132(method)) {
                list.add(method);
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List<Method> m120(Class cls, boolean z, int i) {
        Method[] methodArr = new Method[0];
        if (cls != null) {
            methodArr = jz.ﻐ(cls.getDeclaredMethods(), cls.getMethods());
            if (!z) {
                return Arrays.asList(methodArr);
            }
            Class superclass = cls.getSuperclass();
            for (int i2 = 0; superclass != null && i2 != i; i2++) {
                methodArr = jz.ﻐ(jz.ﻐ(methodArr, superclass.getDeclaredMethods()), superclass.getMethods());
                superclass = superclass.getSuperclass();
            }
        }
        return Arrays.asList(methodArr);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final do m129(String str) {
        do doVar;
        hs hsVar = this;
        do {
            doVar = (do) hsVar.f177.ﺙ().get(str);
            if (doVar != null) {
                break;
            }
            hsVar = hsVar.f176;
        } while (hsVar != null);
        return doVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<dn> m128() {
        ArrayList arrayList = new ArrayList(this.f177.ﱡ());
        hs hsVar = this.f176;
        if (hsVar != null) {
            arrayList.addAll(hsVar.m128());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<String> m125() {
        ArrayList arrayList = new ArrayList(this.f177.ﻐ());
        hs hsVar = this.f176;
        if (hsVar != null) {
            arrayList.addAll(hsVar.m125());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final dt m127(String str) {
        dt dtVar;
        hs hsVar = this;
        do {
            dtVar = (dt) hsVar.f177.ﾇ().get(str);
            if (dtVar != null) {
                break;
            }
            hsVar = hsVar.f176;
        } while (hsVar != null);
        return dtVar;
    }
}
