package com.vungle.ads.internal.network.converters;

import ih.s;
import okhttp3.ResponseBody;
import th.b;

/* JADX INFO: compiled from: EmptyResponseConverter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class EmptyResponseConverter implements Converter<ResponseBody, Void> {
    public Void convert(ResponseBody responseBody) {
        if (responseBody != null) {
            try {
                responseBody.close();
                s sVar = s.a;
                b.a(responseBody, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(responseBody, th);
                    throw th2;
                }
            }
        }
        return null;
    }
}
