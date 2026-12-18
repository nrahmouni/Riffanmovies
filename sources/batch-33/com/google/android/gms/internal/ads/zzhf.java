package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzhf {
    private static final Pattern zza = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
    private static final Pattern zzb = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    public static long zza(@Nullable String str, @Nullable String str2) {
        long j = -1;
        if (!TextUtils.isEmpty(str)) {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                zzea.zzc("HttpUtil", "Unexpected Content-Length [" + str + "]");
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            Matcher matcher = zza.matcher(str2);
            if (matcher.matches()) {
                try {
                    String strGroup = matcher.group(2);
                    strGroup.getClass();
                    long j2 = Long.parseLong(strGroup);
                    String strGroup2 = matcher.group(1);
                    strGroup2.getClass();
                    long j3 = (j2 - Long.parseLong(strGroup2)) + 1;
                    if (j < 0) {
                        return j3;
                    }
                    if (j != j3) {
                        zzea.zzf("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
                        return Math.max(j, j3);
                    }
                    return j;
                } catch (NumberFormatException unused2) {
                    zzea.zzc("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
                    return j;
                }
            }
            return j;
        }
        return j;
    }

    public static long zzb(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = zzb.matcher(str);
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                return Long.parseLong(strGroup);
            }
            return -1L;
        }
        return -1L;
    }
}
