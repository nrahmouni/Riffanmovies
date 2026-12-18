package com.unity3d.ads.core.data.datasource;

import kotlin.Result;
import kotlin.c;
import wh.p;

/* JADX INFO: compiled from: AndroidFIdExistenceDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidFIdExistenceDataSource implements FIdExistenceDataSource {
    private final String className;

    public AndroidFIdExistenceDataSource(String str) {
        p.g(str, "className");
        this.className = str;
    }

    @Override // com.unity3d.ads.core.data.datasource.FIdExistenceDataSource
    public boolean invoke() {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(Class.forName(this.className));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(c.a(th));
        }
        return Result.isSuccess-impl(obj);
    }
}
