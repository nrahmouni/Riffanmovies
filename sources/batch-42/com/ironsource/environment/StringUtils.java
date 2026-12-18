package com.ironsource.environment;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.n9;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class StringUtils {
    public static String decodeURI(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    public static String encodeURI(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20");
        } catch (UnsupportedEncodingException e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    public static String toLowerCase(String str) {
        return str == null ? VersionInfo.MAVEN_GROUP : str.toLowerCase(Locale.ENGLISH);
    }

    public static String toUpperCase(String str) {
        return str == null ? VersionInfo.MAVEN_GROUP : str.toUpperCase(Locale.ENGLISH);
    }
}
