package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzalh implements zzakr {
    private static final Pattern zza = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean zzb;

    @Nullable
    private final zzalg zzc;
    private final zzen zzd;
    private Map zze;
    private float zzf;
    private float zzg;

    public zzalh() {
        this(null);
    }

    private static float zzb(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02d4 */
    /* JADX WARN: Code duplicated, block: B:141:0x02f9 */
    @Override // com.google.android.gms.internal.ads.zzakr
    public final void zza(byte[] bArr, int i, int i2, zzakq zzakqVar, zzdn zzdnVar) {
        zzalg zzalgVarZza;
        int i3;
        zzalg zzalgVar;
        int i4;
        int i5;
        Layout.Alignment alignment;
        int i6;
        int i7;
        int i8;
        Integer num;
        int i9;
        zzalh zzalhVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        zzen zzenVar = zzalhVar.zzd;
        zzenVar.zzJ(bArr, i + i2);
        zzenVar.zzL(i);
        Charset charsetZzC = zzenVar.zzC();
        if (charsetZzC == null) {
            charsetZzC = StandardCharsets.UTF_8;
        }
        if (zzalhVar.zzb) {
            zzalgVarZza = zzalhVar.zzc;
        } else {
            zzalhVar.zze(zzenVar, charsetZzC);
            zzalgVarZza = null;
        }
        while (true) {
            String strZzz = zzenVar.zzz(charsetZzC);
            if (strZzz == null) {
                int i10 = 0;
                while (i10 < arrayList.size()) {
                    List list = (List) arrayList.get(i10);
                    if (!list.isEmpty()) {
                        if (i10 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i10)).longValue();
                        zzdnVar.zza(new zzakj(list, jLongValue, ((Long) arrayList2.get(i10 + 1)).longValue() - jLongValue));
                        i3 = 1;
                    } else if (i10 != 0) {
                        i3 = 1;
                    } else {
                        i10 = 0;
                        if (i10 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue2 = ((Long) arrayList2.get(i10)).longValue();
                        zzdnVar.zza(new zzakj(list, jLongValue2, ((Long) arrayList2.get(i10 + 1)).longValue() - jLongValue2));
                        i3 = 1;
                    }
                    i10 += i3;
                }
                return;
            }
            if (strZzz.startsWith("Format:")) {
                zzalgVarZza = zzalg.zza(strZzz);
            } else {
                if (strZzz.startsWith("Dialogue:")) {
                    if (zzalgVarZza == null) {
                        zzea.zzf("SsaParser", "Skipping dialogue line before complete format: ".concat(strZzz));
                    } else {
                        zzdd.zzd(strZzz.startsWith("Dialogue:"));
                        String strSubstring = strZzz.substring(9);
                        int i11 = zzalgVarZza.zzf;
                        String[] strArrSplit = strSubstring.split(",", i11);
                        if (strArrSplit.length != i11) {
                            zzea.zzf("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strZzz));
                        } else {
                            int i12 = zzalgVarZza.zza;
                            if (i12 != -1) {
                                try {
                                    i4 = Integer.parseInt(strArrSplit[i12].trim());
                                } catch (RuntimeException unused) {
                                    zzea.zzf("SsaParser", "Fail to parse layer: ".concat(String.valueOf(strArrSplit[zzalgVarZza.zza])));
                                    i4 = 0;
                                }
                            } else {
                                i4 = 0;
                            }
                            long jZzd = zzd(strArrSplit[zzalgVarZza.zzb]);
                            if (jZzd == -9223372036854775807L) {
                                zzea.zzf("SsaParser", "Skipping invalid timing: ".concat(strZzz));
                            } else {
                                long jZzd2 = zzd(strArrSplit[zzalgVarZza.zzc]);
                                if (jZzd2 == -9223372036854775807L || jZzd2 <= jZzd) {
                                    zzalgVar = zzalgVarZza;
                                    zzenVar = zzenVar;
                                    zzea.zzf("SsaParser", "Skipping invalid timing: ".concat(strZzz));
                                } else {
                                    Map map = zzalhVar.zze;
                                    zzalk zzalkVar = (map == null || (i9 = zzalgVarZza.zzd) == -1) ? null : (zzalk) map.get(strArrSplit[i9].trim());
                                    String str = strArrSplit[zzalgVarZza.zze];
                                    zzalj zzaljVarZza = zzalj.zza(str);
                                    String strReplace = zzalj.zzb(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f = zzalhVar.zzf;
                                    float f2 = zzalhVar.zzg;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    zzcs zzcsVar = new zzcs();
                                    zzcsVar.zzl(spannableString);
                                    zzcsVar.zzp(i4);
                                    if (zzalkVar != null) {
                                        Integer num2 = zzalkVar.zzc;
                                        zzalgVar = zzalgVarZza;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (zzalkVar.zzj == 3 && (num = zzalkVar.zzd) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f3 = zzalkVar.zze;
                                        if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                                            zzcsVar.zzn(f3 / f2, 1);
                                        }
                                        if (zzalkVar.zzf) {
                                            if (zzalkVar.zzg) {
                                                i7 = 33;
                                                i8 = 0;
                                                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                            } else {
                                                i7 = 33;
                                                i8 = 0;
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            }
                                            i5 = 2;
                                        } else {
                                            i7 = 33;
                                            i8 = 0;
                                            if (zzalkVar.zzg) {
                                                i5 = 2;
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            } else {
                                                i5 = 2;
                                            }
                                        }
                                        if (zzalkVar.zzh) {
                                            spannableString.setSpan(new UnderlineSpan(), i8, spannableString.length(), i7);
                                        }
                                        if (zzalkVar.zzi) {
                                            spannableString.setSpan(new StrikethroughSpan(), i8, spannableString.length(), i7);
                                        }
                                    } else {
                                        zzalgVar = zzalgVarZza;
                                        zzenVar = zzenVar;
                                        jZzd2 = jZzd2;
                                        i5 = 2;
                                    }
                                    int i13 = zzaljVarZza.zza;
                                    if (i13 == -1) {
                                        i13 = zzalkVar != null ? zzalkVar.zzb : -1;
                                    }
                                    switch (i13) {
                                        case 0:
                                        default:
                                            zzea.zzf("SsaParser", "Unknown alignment: " + i13);
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    zzcsVar.zzm(alignment);
                                    int i14 = Integer.MIN_VALUE;
                                    switch (i13) {
                                        case 0:
                                        default:
                                            zzea.zzf("SsaParser", "Unknown alignment: " + i13);
                                        case -1:
                                            i6 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i6 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i6 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i6 = i5;
                                            break;
                                    }
                                    zzcsVar.zzi(i6);
                                    switch (i13) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            zzea.zzf("SsaParser", "Unknown alignment: " + i13);
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i14 = i5;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i14 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i14 = 0;
                                            break;
                                    }
                                    zzcsVar.zzf(i14);
                                    PointF pointF = zzaljVarZza.zzb;
                                    if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
                                        zzcsVar.zzh(zzb(zzcsVar.zzb()));
                                        zzcsVar.zze(zzb(zzcsVar.zza()), 0);
                                    } else {
                                        zzcsVar.zzh(pointF.x / f);
                                        zzcsVar.zze(pointF.y / f2, 0);
                                    }
                                    zzcu zzcuVarZzq = zzcsVar.zzq();
                                    int iZzc = zzc(jZzd2, arrayList2, arrayList);
                                    for (int iZzc2 = zzc(jZzd, arrayList2, arrayList); iZzc2 < iZzc; iZzc2++) {
                                        ((List) arrayList.get(iZzc2)).add(zzcuVarZzq);
                                    }
                                }
                            }
                        }
                    }
                    zzalgVar = zzalgVarZza;
                    zzenVar = zzenVar;
                } else {
                    zzalgVar = zzalgVarZza;
                    zzenVar = zzenVar;
                }
                zzalhVar = this;
                charsetZzC = charsetZzC;
                zzalgVarZza = zzalgVar;
                zzenVar = zzenVar;
            }
        }
    }

    public zzalh(@Nullable List list) {
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
        this.zzd = new zzen();
        if (list == null || list.isEmpty()) {
            this.zzb = false;
            this.zzc = null;
            return;
        }
        this.zzb = true;
        String strZzB = zzex.zzB((byte[]) list.get(0));
        zzdd.zzd(strZzB.startsWith("Format:"));
        zzalg zzalgVarZza = zzalg.zza(strZzB);
        zzalgVarZza.getClass();
        this.zzc = zzalgVarZza;
        zze(new zzen((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    private static long zzd(String str) {
        Matcher matcher = zza.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = zzex.zza;
        long j = Long.parseLong(strGroup) * 3600000000L;
        long j2 = Long.parseLong(matcher.group(2)) * 60000000;
        return j + j2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    private static int zzc(long j, List list, List list2) {
        int i;
        ArrayList arrayList;
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                if (((Long) list.get(size)).longValue() == j) {
                    return size;
                }
                if (((Long) list.get(size)).longValue() < j) {
                    i = size + 1;
                    break;
                }
            } else {
                i = 0;
                break;
            }
        }
        list.add(i, Long.valueOf(j));
        if (i == 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList((Collection) list2.get(i - 1));
        }
        list2.add(i, arrayList);
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void zze(zzen zzenVar, Charset charset) {
        while (true) {
            String strZzz = zzenVar.zzz(charset);
            if (strZzz != null) {
                if ("[Script Info]".equalsIgnoreCase(strZzz)) {
                    while (true) {
                        String strZzz2 = zzenVar.zzz(charset);
                        if (strZzz2 == null || (zzenVar.zza() != 0 && zzenVar.zze(charset) == 91)) {
                            break;
                        }
                        String[] strArrSplit = strZzz2.split(":");
                        if (strArrSplit.length == 2) {
                            byte b = 0;
                            String strZza = zzfuk.zza(strArrSplit[0].trim());
                            switch (strZza.hashCode()) {
                                case 1879649548:
                                    if (!strZza.equals("playresx")) {
                                        b = -1;
                                    }
                                    break;
                                case 1879649549:
                                    if (strZza.equals("playresy")) {
                                        b = 1;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                default:
                                    b = -1;
                                    break;
                            }
                            try {
                                if (b != 0) {
                                    if (b == 1) {
                                        this.zzg = Float.parseFloat(strArrSplit[1].trim());
                                    }
                                } else {
                                    this.zzf = Float.parseFloat(strArrSplit[1].trim());
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                } else if ("[V4+ Styles]".equalsIgnoreCase(strZzz)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    zzali zzaliVarZza = null;
                    while (true) {
                        String strZzz3 = zzenVar.zzz(charset);
                        if (strZzz3 != null && (zzenVar.zza() == 0 || zzenVar.zze(charset) != 91)) {
                            if (strZzz3.startsWith("Format:")) {
                                zzaliVarZza = zzali.zza(strZzz3);
                            } else if (strZzz3.startsWith("Style:")) {
                                if (zzaliVarZza == null) {
                                    zzea.zzf("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strZzz3));
                                } else {
                                    zzalk zzalkVarZzb = zzalk.zzb(strZzz3, zzaliVarZza);
                                    if (zzalkVarZzb != null) {
                                        linkedHashMap.put(zzalkVarZzb.zza, zzalkVarZzb);
                                    }
                                }
                            }
                        }
                    }
                    this.zze = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(strZzz)) {
                    zzea.zze("SsaParser", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(strZzz)) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
