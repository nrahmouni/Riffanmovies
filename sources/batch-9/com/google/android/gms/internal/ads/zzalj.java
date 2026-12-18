package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzalj {
    private static final Pattern zzc = Pattern.compile("\\{([^}]*)\\}");
    private static final Pattern zzd;
    private static final Pattern zze;
    private static final Pattern zzf;
    public final int zza;

    @Nullable
    public final PointF zzb;

    private zzalj(int i, @Nullable PointF pointF) {
        this.zza = i;
        this.zzb = pointF;
    }

    static {
        String str = zzex.zza;
        Locale locale = Locale.US;
        zzd = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        zze = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        zzf = Pattern.compile("\\\\an(\\d+)");
    }

    public static zzalj zza(String str) {
        int iZza;
        PointF pointF;
        String strGroup;
        String strGroup2;
        Matcher matcher = zzc.matcher(str);
        PointF pointF2 = null;
        int i = -1;
        while (matcher.find()) {
            String strGroup3 = matcher.group(1);
            strGroup3.getClass();
            try {
                Matcher matcher2 = zzd.matcher(strGroup3);
                Matcher matcher3 = zze.matcher(strGroup3);
                boolean zFind = matcher2.find();
                boolean zFind2 = matcher3.find();
                if (zFind) {
                    if (zFind2) {
                        zzea.zze("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + strGroup3 + "'");
                    }
                    strGroup = matcher2.group(1);
                    strGroup2 = matcher2.group(2);
                    strGroup.getClass();
                    float f = Float.parseFloat(strGroup.trim());
                    strGroup2.getClass();
                    pointF = new PointF(f, Float.parseFloat(strGroup2.trim()));
                } else if (zFind2) {
                    String strGroup4 = matcher3.group(1);
                    String strGroup5 = matcher3.group(2);
                    strGroup = strGroup4;
                    strGroup2 = strGroup5;
                    strGroup.getClass();
                    float f2 = Float.parseFloat(strGroup.trim());
                    strGroup2.getClass();
                    pointF = new PointF(f2, Float.parseFloat(strGroup2.trim()));
                } else {
                    pointF = null;
                }
                if (pointF != null) {
                    pointF2 = pointF;
                }
            } catch (RuntimeException unused) {
            }
            try {
                Matcher matcher4 = zzf.matcher(strGroup3);
                if (matcher4.find()) {
                    String strGroup6 = matcher4.group(1);
                    strGroup6.getClass();
                    iZza = zzalk.zza(strGroup6);
                } else {
                    iZza = -1;
                }
                if (iZza != -1) {
                    i = iZza;
                }
            } catch (RuntimeException unused2) {
            }
        }
        return new zzalj(i, pointF2);
    }

    public static String zzb(String str) {
        return zzc.matcher(str).replaceAll("");
    }
}
