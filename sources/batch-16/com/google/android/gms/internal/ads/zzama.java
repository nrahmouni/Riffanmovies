package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzama {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzen zzc = new zzen();
    private final StringBuilder zzd = new StringBuilder();

    public static void zzc(zzen zzenVar) {
        while (true) {
            for (boolean z = true; zzenVar.zza() > 0 && z; z = false) {
                char c = (char) zzenVar.zzN()[zzenVar.zzc()];
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    zzenVar.zzM(1);
                } else {
                    int iZzc = zzenVar.zzc();
                    int iZzd = zzenVar.zzd();
                    byte[] bArrZzN = zzenVar.zzN();
                    if (iZzc + 2 <= iZzd) {
                        int i = iZzc + 1;
                        if (bArrZzN[iZzc] == 47) {
                            int i2 = i + 1;
                            if (bArrZzN[i] == 42) {
                                while (true) {
                                    int i3 = i2 + 1;
                                    if (i3 >= iZzd) {
                                        break;
                                    }
                                    if (((char) bArrZzN[i2]) == '*' && ((char) bArrZzN[i3]) == '/') {
                                        iZzd = i3 + 1;
                                        i2 = iZzd;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                zzenVar.zzM(iZzd - zzenVar.zzc());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    private static String zzd(zzen zzenVar, StringBuilder sb) {
        char c;
        sb.setLength(0);
        int iZzc = zzenVar.zzc();
        int iZzd = zzenVar.zzd();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (iZzc < iZzd && !z) {
                    c = (char) zzenVar.zzN()[iZzc];
                    if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'z') || ((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                        break;
                    }
                    z = true;
                } else {
                    break loop0;
                }
            }
            sb.append(c);
            iZzc++;
        }
        zzenVar.zzM(iZzc - zzenVar.zzc());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:102:0x01de */
    /* JADX WARN: Code duplicated, block: B:104:0x01e6 */
    /* JADX WARN: Code duplicated, block: B:105:0x01eb */
    /* JADX WARN: Code duplicated, block: B:107:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:108:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:110:0x0200 */
    /* JADX WARN: Code duplicated, block: B:116:0x0213 */
    /* JADX WARN: Code duplicated, block: B:118:0x0219 */
    /* JADX WARN: Code duplicated, block: B:120:0x0221 */
    /* JADX WARN: Code duplicated, block: B:122:0x0229 */
    /* JADX WARN: Code duplicated, block: B:123:0x022e */
    /* JADX WARN: Code duplicated, block: B:125:0x0236 */
    /* JADX WARN: Code duplicated, block: B:126:0x023b */
    /* JADX WARN: Code duplicated, block: B:128:0x0243 */
    /* JADX WARN: Code duplicated, block: B:130:0x024b */
    /* JADX WARN: Code duplicated, block: B:131:0x0250 */
    /* JADX WARN: Code duplicated, block: B:133:0x0258 */
    /* JADX WARN: Code duplicated, block: B:135:0x0260 */
    /* JADX WARN: Code duplicated, block: B:136:0x0265 */
    /* JADX WARN: Code duplicated, block: B:138:0x026d */
    /* JADX WARN: Code duplicated, block: B:140:0x027d */
    /* JADX WARN: Code duplicated, block: B:141:0x0299 */
    /* JADX WARN: Code duplicated, block: B:143:0x02a8 */
    /* JADX WARN: Code duplicated, block: B:145:0x02ac */
    /* JADX WARN: Code duplicated, block: B:151:0x02bb */
    /* JADX WARN: Code duplicated, block: B:153:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:154:0x02c5 */
    /* JADX WARN: Code duplicated, block: B:156:0x02cd */
    /* JADX WARN: Code duplicated, block: B:157:0x02cf */
    /* JADX WARN: Code duplicated, block: B:159:0x02d2 */
    /* JADX WARN: Code duplicated, block: B:160:0x02d4 */
    /* JADX WARN: Code duplicated, block: B:161:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:164:0x02e1 */
    /* JADX WARN: Code duplicated, block: B:165:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:177:0x02db */
    /* JADX WARN: Code duplicated, block: B:188:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:191:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:194:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:196:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:198:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:8:0x003e */
    /* JADX WARN: Code duplicated, block: B:96:0x01bb */
    /* JADX WARN: Code duplicated, block: B:97:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:99:0x01cc */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x027d, please report this as an issue */
    public final List zzb(zzen zzenVar) {
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        byte b;
        boolean z;
        StringBuilder sb = this.zzd;
        int i = 0;
        sb.setLength(0);
        int iZzc = zzenVar.zzc();
        while (!TextUtils.isEmpty(zzenVar.zzz(StandardCharsets.UTF_8))) {
        }
        zzen zzenVar2 = this.zzc;
        zzenVar2.zzJ(zzenVar.zzN(), zzenVar.zzc());
        zzenVar2.zzL(iZzc);
        ArrayList arrayList = new ArrayList();
        while (true) {
            zzc(zzenVar2);
            if (zzenVar2.zza() >= 5 && "::cue".equals(zzenVar2.zzB(5, StandardCharsets.UTF_8))) {
                int iZzc2 = zzenVar2.zzc();
                String strZza = zza(zzenVar2, sb);
                if (strZza == null) {
                    strTrim = null;
                } else if ("{".equals(strZza)) {
                    zzenVar2.zzL(iZzc2);
                    strTrim = "";
                } else {
                    if ("(".equals(strZza)) {
                        int iZzc3 = zzenVar2.zzc();
                        int iZzd = zzenVar2.zzd();
                        int i2 = i;
                        while (iZzc3 < iZzd && i2 == 0) {
                            int i3 = iZzc3 + 1;
                            i2 = ((char) zzenVar2.zzN()[iZzc3]) == ')' ? 1 : i;
                            iZzc3 = i3;
                        }
                        strTrim = zzenVar2.zzB((iZzc3 - 1) - zzenVar2.zzc(), StandardCharsets.UTF_8).trim();
                    } else {
                        strTrim = null;
                    }
                    if (!")".equals(zza(zzenVar2, sb))) {
                        strTrim = null;
                    }
                }
            } else {
                strTrim = null;
            }
            if (strTrim == null || !"{".equals(zza(zzenVar2, sb))) {
                break;
            }
            zzamb zzambVar = new zzamb();
            if (!"".equals(strTrim)) {
                int iIndexOf = strTrim.indexOf(91);
                if (iIndexOf != -1) {
                    Matcher matcher2 = zza.matcher(strTrim.substring(iIndexOf));
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        zzambVar.zzv(strGroup2);
                    }
                    strTrim = strTrim.substring(i, iIndexOf);
                }
                String str = zzex.zza;
                String[] strArrSplit = strTrim.split("\\.", -1);
                String str2 = strArrSplit[i];
                int iIndexOf2 = str2.indexOf(35);
                if (iIndexOf2 != -1) {
                    zzambVar.zzu(str2.substring(i, iIndexOf2));
                    zzambVar.zzt(str2.substring(iIndexOf2 + 1));
                } else {
                    zzambVar.zzu(str2);
                }
                int length = strArrSplit.length;
                if (length > 1) {
                    zzambVar.zzs((String[]) Arrays.copyOfRange(strArrSplit, 1, length));
                }
            }
            int i4 = i;
            String strZza2 = null;
            while (i4 == 0) {
                int iZzc4 = zzenVar2.zzc();
                strZza2 = zza(zzenVar2, sb);
                int i5 = (strZza2 == null || "}".equals(strZza2)) ? 1 : i;
                if (i5 == 0) {
                    zzenVar2.zzL(iZzc4);
                    zzc(zzenVar2);
                    String strZzd = zzd(zzenVar2, sb);
                    if (!"".equals(strZzd) && ":".equals(zza(zzenVar2, sb))) {
                        zzc(zzenVar2);
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = i;
                        while (true) {
                            if (i6 != 0) {
                                string = sb2.toString();
                                break;
                            }
                            int iZzc5 = zzenVar2.zzc();
                            String strZza3 = zza(zzenVar2, sb);
                            if (strZza3 == null) {
                                string = null;
                                break;
                            }
                            if ("}".equals(strZza3) || ";".equals(strZza3)) {
                                zzenVar2.zzL(iZzc5);
                                i6 = 1;
                            } else {
                                sb2.append(strZza3);
                            }
                        }
                        if (string != null && !"".equals(string)) {
                            int iZzc6 = zzenVar2.zzc();
                            String strZza4 = zza(zzenVar2, sb);
                            if (";".equals(strZza4)) {
                                if ("color".equals(strZzd)) {
                                    zzambVar.zzk(zzdl.zza(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzambVar.zzh(zzdl.zza(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzambVar.zzp(1);
                                    } else if ("under".equals(string)) {
                                        zzambVar.zzp(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    if ("all".equals(string)) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    zzambVar.zzj(z);
                                } else if ("text-decoration".equals(strZzd)) {
                                    if ("underline".equals(string)) {
                                        zzambVar.zzq(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzambVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if ("bold".equals(string)) {
                                        zzambVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if ("italic".equals(string)) {
                                        zzambVar.zzo(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    matcher = zzb.matcher(zzfuk.zza(string));
                                    if (matcher.matches()) {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode != 3592) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                            } else if (strGroup.equals("em")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                        } else if (strGroup.equals("%")) {
                                            b = 2;
                                        } else {
                                            b = -1;
                                        }
                                        if (b != 0) {
                                            zzambVar.zzn(1);
                                        } else if (b != 1) {
                                            zzambVar.zzn(2);
                                        } else {
                                            if (b == 2) {
                                                throw new IllegalStateException();
                                            }
                                            zzambVar.zzn(3);
                                        }
                                        String strGroup3 = matcher.group(1);
                                        strGroup3.getClass();
                                        zzambVar.zzm(Float.parseFloat(strGroup3));
                                    } else {
                                        zzea.zzf("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("}".equals(strZza4)) {
                                zzenVar2.zzL(iZzc6);
                                if ("color".equals(strZzd)) {
                                    zzambVar.zzk(zzdl.zza(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzambVar.zzh(zzdl.zza(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzambVar.zzp(1);
                                    } else if ("under".equals(string)) {
                                        zzambVar.zzp(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    if ("all".equals(string) || string.startsWith("digits")) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzambVar.zzj(z);
                                } else if ("text-decoration".equals(strZzd)) {
                                    if ("underline".equals(string)) {
                                        zzambVar.zzq(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzambVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if ("bold".equals(string)) {
                                        zzambVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if ("italic".equals(string)) {
                                        zzambVar.zzo(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    matcher = zzb.matcher(zzfuk.zza(string));
                                    if (matcher.matches()) {
                                        zzea.zzf("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    } else {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode != 3592 && strGroup.equals("px")) {
                                                    b = 0;
                                                } else {
                                                    b = -1;
                                                }
                                            } else if (strGroup.equals("em")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                        } else if (strGroup.equals("%")) {
                                            b = 2;
                                        } else {
                                            b = -1;
                                        }
                                        if (b != 0) {
                                            zzambVar.zzn(1);
                                        } else if (b != 1) {
                                            zzambVar.zzn(2);
                                        } else {
                                            if (b == 2) {
                                                throw new IllegalStateException();
                                            }
                                            zzambVar.zzn(3);
                                        }
                                        String strGroup4 = matcher.group(1);
                                        strGroup4.getClass();
                                        zzambVar.zzm(Float.parseFloat(strGroup4));
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i4 = i5;
                i = 0;
            }
            if ("}".equals(strZza2)) {
                arrayList.add(zzambVar);
            }
            i = 0;
        }
        return arrayList;
    }

    @Nullable
    public static String zza(zzen zzenVar, StringBuilder sb) {
        zzc(zzenVar);
        if (zzenVar.zza() == 0) {
            return null;
        }
        String strZzd = zzd(zzenVar, sb);
        if (!"".equals(strZzd)) {
            return strZzd;
        }
        char cZzm = (char) zzenVar.zzm();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cZzm);
        return sb2.toString();
    }
}
