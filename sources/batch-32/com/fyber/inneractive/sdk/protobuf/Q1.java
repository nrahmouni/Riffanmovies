package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class Q1 {
    public static Object a(w wVar, K1 k1, P1 p1) {
        switch (F1.a[k1.ordinal()]) {
            case 1:
                return Double.valueOf(wVar.f());
            case 2:
                return Float.valueOf(wVar.j());
            case 3:
                return Long.valueOf(wVar.l());
            case 4:
                return Long.valueOf(wVar.v());
            case 5:
                return Integer.valueOf(wVar.k());
            case 6:
                return Long.valueOf(wVar.i());
            case 7:
                return Integer.valueOf(wVar.h());
            case 8:
                return Boolean.valueOf(wVar.d());
            case NATIVE_DATA_ASSET_TYPE_ADDRESS_VALUE:
                return wVar.e();
            case 10:
                return Integer.valueOf(wVar.u());
            case NATIVE_DATA_ASSET_TYPE_DISPLAY_URL_VALUE:
                return Integer.valueOf(wVar.n());
            case NATIVE_DATA_ASSET_TYPE_CTA_TEXT_VALUE:
                return Long.valueOf(wVar.o());
            case NATIVE_DATA_ASSET_TYPE_PRIVACY_SHEET_VALUE:
                return Integer.valueOf(wVar.p());
            case 14:
                return Long.valueOf(wVar.q());
            case 15:
                return p1.a(wVar);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
