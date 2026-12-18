package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class co {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private c f457;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private dt f458;

    public static class b {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private co f459 = new co();

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final b m563(Class cls) {
            this.f459.f457 = new a(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final co m564() {
            return this.f459;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final b m565(dt dtVar) {
            this.f459.f458 = dtVar;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final b m566(Class cls) {
            this.f459.f457 = new d(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final b m567(Class cls) {
            this.f459.f457 = new e(cls);
            return this;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private Class f460;

        /* JADX INFO: renamed from: ﻐ */
        public abstract boolean mo562(ht htVar);

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final Class m568() {
            return this.f460;
        }

        public c(Class cls) {
            this.f460 = cls;
        }
    }

    public static class a extends c {
        public a(Class cls) {
            super(cls);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.co.c
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final boolean mo562(ht htVar) {
            return m568().isInstance(htVar.ｋ());
        }
    }

    public static class d extends c {
        public d(Class cls) {
            super(cls);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.co.c
        /* JADX INFO: renamed from: ﻐ */
        public final boolean mo562(ht htVar) {
            return m568().equals(htVar.ﾇ().getType());
        }
    }

    public static class e extends c {
        public e(Class cls) {
            super(cls);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.co.c
        /* JADX INFO: renamed from: ﻐ */
        public final boolean mo562(ht htVar) {
            return m568().isAssignableFrom(htVar.ﾇ().getType());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m561(ht htVar, dr drVar, cp cpVar, List<Object> list) {
        c cVar = this.f457;
        if (cVar != null && !cVar.mo562(htVar)) {
            return false;
        }
        if (this.f458 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, htVar);
        return this.f458.m825(drVar, cpVar, arrayList).m836();
    }
}
