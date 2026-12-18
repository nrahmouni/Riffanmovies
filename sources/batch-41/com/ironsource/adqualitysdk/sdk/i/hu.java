package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hu {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<List<Field>> f180;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private int f181;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m139(Field field) {
        this.f180.get(this.f181).add(field);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m136() {
        this.f180.remove(this.f181);
        this.f181--;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<List<Field>> m137() {
        return this.f180;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m138() {
        int i = this.f181 + 1;
        this.f181 = i;
        this.f180.add(i, new ArrayList());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m140(Field field) {
        this.f180.get(this.f181).remove(field);
    }

    public hu() {
        ArrayList arrayList = new ArrayList();
        this.f180 = arrayList;
        int i = (-1) + 1;
        this.f181 = i;
        arrayList.add(i, new ArrayList());
    }
}
