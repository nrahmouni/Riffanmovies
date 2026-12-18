package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class rv {
    public static String a(int i) {
        String str = "not defined message for " + i;
        if (i != 404) {
            switch (i) {
                case 1004:
                    return "malformed url exception";
                case dr.a.d /* 1005 */:
                    break;
                case dr.a.f /* 1006 */:
                    return "http empty response";
                default:
                    switch (i) {
                        case 1008:
                            return "socket timeout exception";
                        case 1009:
                            return "io exception";
                        case dr.a.i /* 1010 */:
                            return "uri syntax exception";
                        case 1011:
                            return "http error code";
                        default:
                            switch (i) {
                                case 1018:
                                    return "file not found exception";
                                case 1019:
                                    return "out of memory exception";
                                case 1020:
                                    return "failed to create folder for file";
                                default:
                                    return str;
                            }
                    }
            }
        }
        return "http not found";
    }
}
