package com.fyber.inneractive.sdk.bidder;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.protobuf.U;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.bidder.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class AbstractC0014h {
    public static TokenParametersOuterClass.TokenParameters.NullableString a(String str) {
        y yVarNewBuilder = TokenParametersOuterClass.TokenParameters.NullableString.newBuilder();
        if (!TextUtils.isEmpty(str)) {
            yVarNewBuilder.c();
            TokenParametersOuterClass.TokenParameters.NullableString.access$5500((TokenParametersOuterClass.TokenParameters.NullableString) ((U) yVarNewBuilder).b, str);
        }
        return (TokenParametersOuterClass.TokenParameters.NullableString) yVarNewBuilder.a();
    }

    public static TokenParametersOuterClass.TokenParameters.NullableBool a(Boolean bool) {
        v vVarNewBuilder = TokenParametersOuterClass.TokenParameters.NullableBool.newBuilder();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            vVarNewBuilder.c();
            TokenParametersOuterClass.TokenParameters.NullableBool.access$6000((TokenParametersOuterClass.TokenParameters.NullableBool) ((U) vVarNewBuilder).b, zBooleanValue);
        }
        return (TokenParametersOuterClass.TokenParameters.NullableBool) vVarNewBuilder.a();
    }

    public static TokenParametersOuterClass.TokenParameters.NullableUInt32 a(int i) {
        z zVarNewBuilder = TokenParametersOuterClass.TokenParameters.NullableUInt32.newBuilder();
        if (i > 0) {
            zVarNewBuilder.c();
            TokenParametersOuterClass.TokenParameters.NullableUInt32.access$7200((TokenParametersOuterClass.TokenParameters.NullableUInt32) ((U) zVarNewBuilder).b, i);
        }
        return (TokenParametersOuterClass.TokenParameters.NullableUInt32) zVarNewBuilder.a();
    }
}
