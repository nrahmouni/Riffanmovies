package io.bidmachine.models;

import java.util.Map;

/* JADX INFO: compiled from: ICustomParams.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface ICustomParams<SelfType> {
    SelfType addParam(String str, double d);

    SelfType addParam(String str, float f);

    SelfType addParam(String str, int i);

    SelfType addParam(String str, String str2);

    SelfType addParam(String str, boolean z);

    SelfType addParams(Map<String, String> map);
}
