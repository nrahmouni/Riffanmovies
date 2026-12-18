package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@SuppressLint({"InlinedApi"})
public final class zzdk {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 1};
    private static final String[] zzc = {"", "A", "B", "C"};
    private static final Pattern zzd = Pattern.compile("^\\D?(\\d+)$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:145:0x0284 */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 */
    /* JADX WARN: Code duplicated, block: B:57:0x0110 */
    /* JADX WARN: Failed to clean up code after switch over string restore
    ny4cht.hn6rpj: Can't remove SSA var: r1v78 int, still in use, count: 1, list:
      (r1v78 int) from 0x0061: IF  (r1v78 int) != (1567 int)  -> B:18:0x0063 A[HIDDEN]
    	at eate3n.rd23e9.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
    	at eate3n.aw4g8w.pe472t(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:157)
    	at eate3n.aw4g8w.aw4g8w(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:22)
    	at eate3n.aw4g8w.nag3n9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at eate3n.aw4g8w.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at eate3n.ygmbt3.accept(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
    	at java.util.ArrayList.forEach(ArrayList.java:1621)
    	at eate3n.aw4g8w.ygmbt3(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:16)
    	at eate3n.aw4g8w.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:42)
    	at eate3n.aw4g8w.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:65)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:278)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:154)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:12)
    	at y645nm.vk34n7.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:19)
    	at y645nm.vk34n7.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:16)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    ny4cht.hn6rpj: Can't remove SSA var: r1v78 int, still in use, count: 1, list:
      (r1v78 int) from 0x0061: IF  (r1v78 int) != (1567 int)  -> B:18:0x0063 A[HIDDEN]
    	at eate3n.rd23e9.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
    	at eate3n.aw4g8w.pe472t(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:157)
    	at eate3n.aw4g8w.aw4g8w(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:22)
    	at eate3n.aw4g8w.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:4)
    	at eate3n.aw4g8w.tyagx7(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:35)
    	at eate3n.aw4g8w.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:22)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:285)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:154)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:12)
    	at y645nm.vk34n7.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:19)
    	at y645nm.vk34n7.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:16)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static Pair zza(zzz zzzVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num;
        Integer num2;
        String str = zzzVar.zzk;
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            int i8 = 16;
            int i9 = 3;
            int i10 = 2;
            if (!"video/dolby-vision".equals(zzzVar.zzo)) {
                int i11 = 0;
                switch (strArrSplit[0]) {
                    case "s263":
                        String str2 = zzzVar.zzk;
                        Pair pair = new Pair(1, 1);
                        if (strArrSplit.length < 3) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str2)));
                            return pair;
                        }
                        try {
                            return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                        } catch (NumberFormatException unused) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str2)));
                            return pair;
                        }
                    case "avc1":
                    case "avc2":
                        String str3 = zzzVar.zzk;
                        int length = strArrSplit.length;
                        if (length < 2) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str3)));
                            break;
                        } else {
                            try {
                                if (strArrSplit[1].length() == 6) {
                                    i = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                                    i2 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                } else if (length < 3) {
                                    zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str3);
                                } else {
                                    i = Integer.parseInt(strArrSplit[1]);
                                    i2 = Integer.parseInt(strArrSplit[2]);
                                }
                                if (i == 66) {
                                    i10 = 1;
                                } else if (i != 77) {
                                    if (i == 88) {
                                        i10 = 4;
                                    } else if (i == 100) {
                                        i10 = 8;
                                    } else if (i == 110) {
                                        i10 = 16;
                                    } else if (i != 122) {
                                        i10 = i != 244 ? -1 : 64;
                                    } else {
                                        i10 = 32;
                                    }
                                }
                                if (i10 == -1) {
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown AVC profile: " + i);
                                } else {
                                    switch (i2) {
                                        case zzbch$zzaf$zza.zzj /* 10 */:
                                            i3 = 1;
                                            break;
                                        case zzbch$zzaf$zza.zzk /* 11 */:
                                            i3 = 4;
                                            break;
                                        case zzbch$zzaf$zza.zzl /* 12 */:
                                            i3 = 8;
                                            break;
                                        case zzbch$zzaf$zza.zzm /* 13 */:
                                            i3 = 16;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 20:
                                                    i3 = 32;
                                                    break;
                                                case 21:
                                                    i3 = 64;
                                                    break;
                                                case 22:
                                                    i3 = 128;
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 30:
                                                            i3 = 256;
                                                            break;
                                                        case 31:
                                                            i3 = 512;
                                                            break;
                                                        case 32:
                                                            i3 = 1024;
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 40:
                                                                    i3 = 2048;
                                                                    break;
                                                                case 41:
                                                                    i3 = 4096;
                                                                    break;
                                                                case 42:
                                                                    i3 = 8192;
                                                                    break;
                                                                default:
                                                                    switch (i2) {
                                                                        case 50:
                                                                            i3 = 16384;
                                                                            break;
                                                                        case 51:
                                                                            i3 = 32768;
                                                                            break;
                                                                        case 52:
                                                                            i3 = 65536;
                                                                            break;
                                                                        default:
                                                                            i3 = -1;
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    if (i3 != -1) {
                                        return new Pair(Integer.valueOf(i10), Integer.valueOf(i3));
                                    }
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown AVC level: " + i2);
                                }
                            } catch (NumberFormatException unused2) {
                                zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str3)));
                            }
                            break;
                        }
                        break;
                    case "vp09":
                        String str4 = zzzVar.zzk;
                        if (strArrSplit.length < 3) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str4)));
                            break;
                        } else {
                            try {
                                int i12 = Integer.parseInt(strArrSplit[1]);
                                int i13 = Integer.parseInt(strArrSplit[2]);
                                if (i12 == 0) {
                                    i4 = 1;
                                } else if (i12 == 1) {
                                    i4 = 2;
                                } else if (i12 != 2) {
                                    i4 = i12 != 3 ? -1 : 8;
                                } else {
                                    i4 = 4;
                                }
                                if (i4 == -1) {
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown VP9 profile: " + i12);
                                } else {
                                    if (i13 == 10) {
                                        i10 = 1;
                                    } else if (i13 != 11) {
                                        if (i13 == 20) {
                                            i10 = 4;
                                        } else if (i13 == 21) {
                                            i10 = 8;
                                        } else if (i13 == 30) {
                                            i10 = 16;
                                        } else if (i13 == 31) {
                                            i10 = 32;
                                        } else if (i13 == 40) {
                                            i10 = 64;
                                        } else if (i13 == 41) {
                                            i10 = 128;
                                        } else if (i13 == 50) {
                                            i10 = 256;
                                        } else if (i13 != 51) {
                                            switch (i13) {
                                                case 60:
                                                    i10 = 2048;
                                                    break;
                                                case 61:
                                                    i10 = 4096;
                                                    break;
                                                case 62:
                                                    i10 = 8192;
                                                    break;
                                                default:
                                                    i10 = -1;
                                                    break;
                                            }
                                        } else {
                                            i10 = 512;
                                        }
                                    }
                                    if (i10 != -1) {
                                        return new Pair(Integer.valueOf(i4), Integer.valueOf(i10));
                                    }
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown VP9 level: " + i13);
                                }
                            } catch (NumberFormatException unused3) {
                                zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str4)));
                            }
                            break;
                        }
                        break;
                    case "hev1":
                    case "hvc1":
                        return zzb(zzzVar.zzk, strArrSplit, zzzVar.zzE);
                    case "av01":
                        String str5 = zzzVar.zzk;
                        zzk zzkVar = zzzVar.zzE;
                        if (strArrSplit.length < 4) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str5)));
                            break;
                        } else {
                            try {
                                int i14 = Integer.parseInt(strArrSplit[1]);
                                int i15 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                                int i16 = Integer.parseInt(strArrSplit[3]);
                                if (i14 != 0) {
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown AV1 profile: " + i14);
                                } else {
                                    if (i16 == 8) {
                                        i5 = 1;
                                    } else if (i16 != 10) {
                                        zzea.zzf("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i16);
                                    } else {
                                        i5 = (zzkVar == null || !(zzkVar.zze != null || (i6 = zzkVar.zzd) == 7 || i6 == 6)) ? 2 : 4096;
                                    }
                                    switch (i15) {
                                        case zzg:
                                            i10 = 1;
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            i10 = 4;
                                            break;
                                        case 3:
                                            i10 = 8;
                                            break;
                                        case 4:
                                            i10 = 16;
                                            break;
                                        case 5:
                                            i10 = 32;
                                            break;
                                        case zzbch$zzaf$zza.zzf /* 6 */:
                                            i10 = 64;
                                            break;
                                        case zzbch$zzaf$zza.zzg /* 7 */:
                                            i10 = 128;
                                            break;
                                        case zzbch$zzaf$zza.zzh /* 8 */:
                                            i10 = 256;
                                            break;
                                        case zzbch$zzaf$zza.zzi /* 9 */:
                                            i10 = 512;
                                            break;
                                        case zzbch$zzaf$zza.zzj /* 10 */:
                                            i10 = 1024;
                                            break;
                                        case zzbch$zzaf$zza.zzk /* 11 */:
                                            i10 = 2048;
                                            break;
                                        case zzbch$zzaf$zza.zzl /* 12 */:
                                            i10 = 4096;
                                            break;
                                        case zzbch$zzaf$zza.zzm /* 13 */:
                                            i10 = 8192;
                                            break;
                                        case 14:
                                            i10 = 16384;
                                            break;
                                        case 15:
                                            i10 = 32768;
                                            break;
                                        case 16:
                                            i10 = 65536;
                                            break;
                                        case 17:
                                            i10 = 131072;
                                            break;
                                        case 18:
                                            i10 = 262144;
                                            break;
                                        case 19:
                                            i10 = 524288;
                                            break;
                                        case 20:
                                            i10 = 1048576;
                                            break;
                                        case 21:
                                            i10 = 2097152;
                                            break;
                                        case 22:
                                            i10 = 4194304;
                                            break;
                                        case 23:
                                            i10 = 8388608;
                                            break;
                                        default:
                                            i10 = -1;
                                            break;
                                    }
                                    if (i10 != -1) {
                                        return new Pair(Integer.valueOf(i5), Integer.valueOf(i10));
                                    }
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown AV1 level: " + i15);
                                }
                            } catch (NumberFormatException unused4) {
                                zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str5)));
                            }
                            break;
                        }
                        break;
                    case "mp4a":
                        String str6 = zzzVar.zzk;
                        if (strArrSplit.length != 3) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str6)));
                            break;
                        } else {
                            try {
                                if ("audio/mp4a-latm".equals(zzay.zzd(Integer.parseInt(strArrSplit[1], 16)))) {
                                    int i17 = Integer.parseInt(strArrSplit[2]);
                                    if (i17 == 17) {
                                        i9 = 17;
                                    } else if (i17 == 20) {
                                        i9 = 20;
                                    } else if (i17 == 23) {
                                        i9 = 23;
                                    } else if (i17 == 29) {
                                        i9 = 29;
                                    } else if (i17 == 39) {
                                        i9 = 39;
                                    } else if (i17 != 42) {
                                        switch (i17) {
                                            case 1:
                                                i9 = 1;
                                                break;
                                            case 2:
                                                i9 = 2;
                                                break;
                                            case 3:
                                                break;
                                            case 4:
                                                i9 = 4;
                                                break;
                                            case 5:
                                                i9 = 5;
                                                break;
                                            case zzbch$zzaf$zza.zzf /* 6 */:
                                                i9 = 6;
                                                break;
                                            default:
                                                i9 = -1;
                                                break;
                                        }
                                    } else {
                                        i9 = 42;
                                    }
                                    if (i9 != -1) {
                                        return new Pair(Integer.valueOf(i9), 0);
                                    }
                                }
                            } catch (NumberFormatException unused5) {
                                zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str6)));
                            }
                            break;
                        }
                        break;
                    case "ac-4":
                        if (strArrSplit.length != 4) {
                            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(str));
                            break;
                        } else {
                            try {
                                int i18 = Integer.parseInt(strArrSplit[1]);
                                int i19 = Integer.parseInt(strArrSplit[2]);
                                int i20 = Integer.parseInt(strArrSplit[3]);
                                if (i18 != 0) {
                                    if (i18 != 1) {
                                        if (i18 != 2) {
                                            i11 = i19;
                                            i7 = -1;
                                        } else if (i19 == 1) {
                                            i7 = 1026;
                                            i11 = 1;
                                        } else if (i19 == 2) {
                                            i7 = 1028;
                                            i11 = 2;
                                        } else {
                                            i11 = i19;
                                            i7 = -1;
                                        }
                                    } else if (i19 == 0) {
                                        i7 = 513;
                                    } else if (i19 == 1) {
                                        i7 = 514;
                                        i11 = 1;
                                    } else {
                                        i11 = i19;
                                        i7 = -1;
                                    }
                                } else if (i19 == 0) {
                                    i7 = 257;
                                } else {
                                    i11 = i19;
                                    i7 = -1;
                                }
                                if (i7 == -1) {
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i18 + "." + i11);
                                } else {
                                    if (i20 == 0) {
                                        i8 = 1;
                                    } else if (i20 == 1) {
                                        i8 = 2;
                                    } else if (i20 == 2) {
                                        i8 = 4;
                                    } else if (i20 == 3) {
                                        i8 = 8;
                                    } else if (i20 != 4) {
                                        i8 = -1;
                                    }
                                    if (i8 != -1) {
                                        return new Pair(Integer.valueOf(i7), Integer.valueOf(i8));
                                    }
                                    zzea.zzf("CodecSpecificDataUtil", "Unknown AC-4 level: " + i20);
                                }
                            } catch (NumberFormatException unused6) {
                                zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(str));
                            }
                            break;
                        }
                        break;
                }
            } else if (strArrSplit.length < 3) {
                zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
            } else {
                Matcher matcher = zzd.matcher(strArrSplit[1]);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup != null) {
                        if (strGroup.hashCode() != 1567) {
                            switch (strGroup) {
                                case "00":
                                    num = 1;
                                    break;
                                case "01":
                                    num = 2;
                                    break;
                                case "02":
                                    num = 4;
                                    break;
                                case "03":
                                    num = 8;
                                    break;
                                case "04":
                                    num = 16;
                                    break;
                                case "05":
                                    num = 32;
                                    break;
                                case "06":
                                    num = 64;
                                    break;
                                case "07":
                                    num = 128;
                                    break;
                                case "08":
                                    num = 256;
                                    break;
                                case "09":
                                    num = 512;
                                    break;
                                default:
                                    num = null;
                                    break;
                            }
                        } else if (strGroup.equals("10")) {
                            num = 1024;
                        } else {
                            num = null;
                        }
                    } else {
                        num = null;
                    }
                    if (num == null) {
                        zzea.zzf("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: ".concat(String.valueOf(strGroup)));
                    } else {
                        String str7 = strArrSplit[2];
                        if (str7 != null) {
                            str7.hashCode();
                            switch (str7) {
                                case "01":
                                    num2 = 1;
                                    break;
                                case "02":
                                    num2 = 2;
                                    break;
                                case "03":
                                    num2 = 4;
                                    break;
                                case "04":
                                    num2 = 8;
                                    break;
                                case "05":
                                    num2 = 16;
                                    break;
                                case "06":
                                    num2 = 32;
                                    break;
                                case "07":
                                    num2 = 64;
                                    break;
                                case "08":
                                    num2 = 128;
                                    break;
                                case "09":
                                    num2 = 256;
                                    break;
                                default:
                                    switch (str7) {
                                        case 1567:
                                            if (!str7.equals("10")) {
                                                num2 = null;
                                            } else {
                                                num2 = 512;
                                            }
                                            break;
                                        case 1568:
                                            if (!str7.equals("11")) {
                                                num2 = null;
                                            } else {
                                                num2 = 1024;
                                            }
                                            break;
                                        case 1569:
                                            if (!str7.equals("12")) {
                                                num2 = null;
                                            } else {
                                                num2 = 2048;
                                            }
                                            break;
                                        case 1570:
                                            if (!str7.equals("13")) {
                                                num2 = null;
                                            } else {
                                                num2 = 4096;
                                            }
                                            break;
                                        default:
                                            num2 = null;
                                            break;
                                    }
                            }
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                            return new Pair(num, num2);
                        }
                        zzea.zzf("CodecSpecificDataUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str7)));
                    }
                } else {
                    zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0196 */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 */
    @Nullable
    public static Pair zzb(String str, String[] strArr, @Nullable zzk zzkVar) {
        int i;
        Integer num;
        if (strArr.length < 4) {
            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = zzd.matcher(strArr[1]);
        if (!matcher.matches()) {
            zzea.zzf("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else if ("2".equals(strGroup)) {
            i = (zzkVar == null || zzkVar.zzd != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                zzea.zzf("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            i = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "L30":
                    num = 1;
                    break;
                case "L60":
                    num = 4;
                    break;
                case "L63":
                    num = 16;
                    break;
                case "L90":
                    num = 64;
                    break;
                case "L93":
                    num = 256;
                    break;
                case "L120":
                    num = 1024;
                    break;
                case "L123":
                    num = 4096;
                    break;
                case "L150":
                    num = 16384;
                    break;
                case "L153":
                    num = 65536;
                    break;
                case "L156":
                    num = 262144;
                    break;
                case "L180":
                    num = 1048576;
                    break;
                case "L183":
                    num = 4194304;
                    break;
                case "L186":
                    num = 16777216;
                    break;
                case "H30":
                    num = 2;
                    break;
                case "H60":
                    num = 8;
                    break;
                case "H63":
                    num = 32;
                    break;
                case "H90":
                    num = 128;
                    break;
                case "H93":
                    num = 512;
                    break;
                case "H120":
                    num = 2048;
                    break;
                case "H123":
                    num = 8192;
                    break;
                case "H150":
                    num = 32768;
                    break;
                case "H153":
                    num = 131072;
                    break;
                case "H156":
                    num = 524288;
                    break;
                case "H180":
                    num = 2097152;
                    break;
                case "H183":
                    num = 8388608;
                    break;
                case "H186":
                    num = 33554432;
                    break;
                default:
                    num = null;
                    break;
            }
        } else {
            num = null;
        }
        if (num != null) {
            return new Pair(Integer.valueOf(i), num);
        }
        zzea.zzf("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(String.valueOf(str2)));
        return null;
    }

    public static String zzc(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String zzd(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = new Object[5];
        objArr[0] = zzc[i];
        objArr[1] = Integer.valueOf(i2);
        objArr[2] = Integer.valueOf(i3);
        objArr[3] = Character.valueOf(true != z ? 'L' : 'H');
        objArr[4] = Integer.valueOf(i4);
        String str = zzex.zza;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i5 = 6;
        while (i5 > 0) {
            int i6 = i5 - 1;
            if (iArr[i6] != 0) {
                break;
            }
            i5 = i6;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    public static byte[] zze(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(zzb, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }
}
