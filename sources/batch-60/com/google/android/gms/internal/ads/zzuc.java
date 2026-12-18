package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t0;
import com.applovin.impl.sdk.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@SuppressLint({"InlinedApi"})
public final class zzuc {
    public static final /* synthetic */ int zza = 0;

    @GuardedBy("MediaCodecUtil.class")
    private static final HashMap zzb = new HashMap();

    @Nullable
    public static zzti zza() throws zztw {
        List listZzd = zzd("audio/raw", false, false);
        if (listZzd.isEmpty()) {
            return null;
        }
        return (zzti) listZzd.get(0);
    }

    @Nullable
    public static String zzb(zzz zzzVar) {
        Pair pairZza;
        String str = zzzVar.zzo;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str) && (pairZza = zzdk.zza(zzzVar)) != null) {
            int iIntValue = ((Integer) pairZza.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static synchronized List zzd(String str, boolean z, boolean z2) throws zztw {
        zztv zztvVar = new zztv(str, z, z2);
        HashMap map = zzb;
        List list = (List) map.get(zztvVar);
        if (list != null) {
            return list;
        }
        ArrayList arrayListZzg = zzg(zztvVar, new zztz(z, z2, str.equals("video/mv-hevc")));
        if (z) {
            arrayListZzg.isEmpty();
        }
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayListZzg.size() == 1 && ((zzti) arrayListZzg.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayListZzg.add(zzti.zzd("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            zzh(arrayListZzg, new zztt());
        }
        if (Build.VERSION.SDK_INT < 32 && arrayListZzg.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzti) arrayListZzg.get(0)).zza)) {
            arrayListZzg.add((zzti) arrayListZzg.remove(0));
        }
        zzfyf zzfyfVarZzl = zzfyf.zzl(arrayListZzg);
        map.put(zztvVar, zzfyfVarZzl);
        return zzfyfVarZzl;
    }

    public static List zze(zztr zztrVar, zzz zzzVar, boolean z, boolean z2) throws zztw {
        List listZza = zztrVar.zza(zzzVar.zzo, z, z2);
        List listZzc = zzc(zztrVar, zzzVar, z, z2);
        int i = zzfyf.zzd;
        zzfyc zzfycVar = new zzfyc();
        zzfycVar.zzh(listZza);
        zzfycVar.zzh(listZzc);
        return zzfycVar.zzi();
    }

    @CheckResult
    public static List zzf(List list, final zzz zzzVar) {
        ArrayList arrayList = new ArrayList(list);
        zzh(arrayList, new zzua() { // from class: com.google.android.gms.internal.ads.zztu
            @Override // com.google.android.gms.internal.ads.zzua
            public final int zza(Object obj) {
                int i = zzuc.zza;
                return ((zzti) obj).zze(zzzVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01cc */
    /* JADX WARN: Code duplicated, block: B:39:0x009d */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 */
    /* JADX WARN: Code duplicated, block: B:67:0x0103 */
    /* JADX WARN: Code duplicated, block: B:68:0x0105 */
    /* JADX WARN: Code duplicated, block: B:71:0x010c */
    /* JADX WARN: Code duplicated, block: B:72:0x0111 */
    /* JADX WARN: Code duplicated, block: B:74:0x0117 */
    /* JADX WARN: Code duplicated, block: B:75:0x0119 */
    /* JADX WARN: Code duplicated, block: B:78:0x0123 */
    /* JADX WARN: Code duplicated, block: B:79:0x0128 */
    /* JADX WARN: Code duplicated, block: B:81:0x0138 */
    /* JADX WARN: Code duplicated, block: B:86:0x014a */
    /* JADX WARN: Code duplicated, block: B:88:0x014e */
    /* JADX WARN: Code duplicated, block: B:89:0x0150 */
    /* JADX WARN: Code duplicated, block: B:90:0x0152 */
    /* JADX WARN: Code duplicated, block: B:92:0x0155 */
    /* JADX WARN: Code duplicated, block: B:93:0x0157 */
    /* JADX WARN: Code duplicated, block: B:99:0x0180 */
    /* JADX WARN: Code duplicated, block: B:9:0x002d */
    private static ArrayList zzg(zztv zztvVar, zztx zztxVar) throws zztw {
        String str;
        Exception e;
        String str2;
        boolean zZzd;
        boolean z;
        int i;
        boolean zA;
        boolean zZzi;
        String strZza;
        boolean zA2;
        String str3;
        boolean z2;
        int i2;
        int i3;
        zztv zztvVar2 = zztvVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str4 = zztvVar2.zza;
            int iZza = zztxVar.zza();
            boolean zZze = zztxVar.zze();
            int i4 = 0;
            while (i4 < iZza) {
                MediaCodecInfo mediaCodecInfoZzb = zztxVar.zzb(i4);
                if (Build.VERSION.SDK_INT < 29 || !z3.a.a(mediaCodecInfoZzb)) {
                    String name = mediaCodecInfoZzb.getName();
                    if (mediaCodecInfoZzb.isEncoder() || (!zZze && name.endsWith(".secure"))) {
                        i2 = i4;
                        i3 = iZza;
                    } else {
                        String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                if (!str4.equals("video/dolby-vision")) {
                                    if (!str4.equals("video/mv-hevc")) {
                                        if (!str4.equals("audio/alac") || !"OMX.lge.alac.decoder".equals(name)) {
                                            if (!str4.equals("audio/flac") || !"OMX.lge.flac.decoder".equals(name)) {
                                                if (!str4.equals("audio/ac3") || !"OMX.lge.ac3.decoder".equals(name)) {
                                                    str = null;
                                                    break;
                                                }
                                                str = "audio/lg-ac3";
                                                break;
                                            }
                                            str = "audio/x-lg-flac";
                                            break;
                                        }
                                        str = "audio/x-lg-alac";
                                        break;
                                    }
                                    if (!"c2.qti.mvhevc.decoder".equals(name) && !"c2.qti.mvhevc.decoder.secure".equals(name)) {
                                        str = null;
                                        break;
                                    }
                                    str = "video/x-mvhevc";
                                    break;
                                }
                                if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                    if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str = null;
                                        break;
                                    }
                                    str = "video/dv_hevc";
                                    break;
                                }
                                str = "video/hevcdv";
                                break;
                            }
                            str = supportedTypes[i5];
                            if (str.equalsIgnoreCase(str4)) {
                                break;
                            }
                            i5++;
                        }
                        if (str != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                boolean zZzd2 = zztxVar.zzd("tunneled-playback", str, capabilitiesForType);
                                boolean zZzc = zztxVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zztvVar2.zzc) {
                                    if (zZzd2) {
                                        zZzd = zztxVar.zzd("secure-playback", str, capabilitiesForType);
                                        boolean zZzc2 = zztxVar.zzc("secure-playback", str, capabilitiesForType);
                                        z = zztvVar2.zzb;
                                        if (z) {
                                            if (z) {
                                                if (zZzd) {
                                                    zZzd = true;
                                                }
                                            }
                                            i = Build.VERSION.SDK_INT;
                                            if (i >= 29) {
                                                zA = t0.a(mediaCodecInfoZzb);
                                            } else if (zzi(mediaCodecInfoZzb, str4)) {
                                                zA = false;
                                            } else {
                                                zA = true;
                                            }
                                            zZzi = zzi(mediaCodecInfoZzb, str4);
                                            if (i >= 29) {
                                                zA2 = z3.b.a(mediaCodecInfoZzb);
                                            } else {
                                                strZza = zzfuk.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zA2 = false;
                                                } else {
                                                    zA2 = false;
                                                }
                                            }
                                            try {
                                                if (!zZze) {
                                                    z2 = zZzd;
                                                } else if (z != zZzd) {
                                                    z2 = true;
                                                } else {
                                                    str3 = name;
                                                    i2 = i4;
                                                    i3 = iZza;
                                                    arrayList.add(zzti.zzd(name, str4, str, capabilitiesForType, zA, zZzi, zA2, false, false));
                                                }
                                                if (zZze) {
                                                }
                                                str3 = name;
                                                i2 = i4;
                                                i3 = iZza;
                                                if (zZze) {
                                                    continue;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                str2 = str3;
                                            }
                                        } else {
                                            if (z) {
                                                if (zZzd) {
                                                    zZzd = true;
                                                }
                                            }
                                            i = Build.VERSION.SDK_INT;
                                            if (i >= 29) {
                                                zA = t0.a(mediaCodecInfoZzb);
                                            } else if (zzi(mediaCodecInfoZzb, str4)) {
                                                zA = true;
                                            } else {
                                                zA = false;
                                            }
                                            zZzi = zzi(mediaCodecInfoZzb, str4);
                                            if (i >= 29) {
                                                zA2 = z3.b.a(mediaCodecInfoZzb);
                                            } else {
                                                strZza = zzfuk.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zA2 = false;
                                                } else {
                                                    zA2 = false;
                                                }
                                            }
                                            try {
                                                if (!zZze) {
                                                    z2 = zZzd;
                                                } else if (z != zZzd) {
                                                    z2 = true;
                                                } else {
                                                    str3 = name;
                                                    i2 = i4;
                                                    i3 = iZza;
                                                    arrayList.add(zzti.zzd(name, str4, str, capabilitiesForType, zA, zZzi, zA2, false, false));
                                                }
                                                if (zZze) {
                                                }
                                                str3 = name;
                                                i2 = i4;
                                                i3 = iZza;
                                                if (zZze) {
                                                    continue;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                str2 = str3;
                                            }
                                        }
                                    }
                                } else if (!zZzc) {
                                    zZzd = zztxVar.zzd("secure-playback", str, capabilitiesForType);
                                    boolean zZzc3 = zztxVar.zzc("secure-playback", str, capabilitiesForType);
                                    z = zztvVar2.zzb;
                                    if (z || !zZzc3) {
                                        if (z) {
                                            if (zZzd) {
                                                zZzd = true;
                                            }
                                        }
                                        i = Build.VERSION.SDK_INT;
                                        if (i >= 29) {
                                            zA = t0.a(mediaCodecInfoZzb);
                                        } else if (zzi(mediaCodecInfoZzb, str4)) {
                                            zA = true;
                                        } else {
                                            zA = false;
                                        }
                                        zZzi = zzi(mediaCodecInfoZzb, str4);
                                        if (i >= 29) {
                                            zA2 = z3.b.a(mediaCodecInfoZzb);
                                        } else {
                                            strZza = zzfuk.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
                                                zA2 = false;
                                            } else {
                                                zA2 = true;
                                            }
                                        }
                                        try {
                                            if (!zZze) {
                                                z2 = zZzd;
                                            } else if (z != zZzd) {
                                                z2 = true;
                                            } else {
                                                str3 = name;
                                                i2 = i4;
                                                i3 = iZza;
                                                arrayList.add(zzti.zzd(name, str4, str, capabilitiesForType, zA, zZzi, zA2, false, false));
                                            }
                                            if (!zZze || z) {
                                                str3 = name;
                                                i2 = i4;
                                                i3 = iZza;
                                                if (zZze && z2) {
                                                    StringBuilder sb = new StringBuilder();
                                                    try {
                                                        sb.append(str3);
                                                        sb.append(".secure");
                                                        arrayList.add(zzti.zzd(sb.toString(), str4, str, capabilitiesForType, zA, zZzi, zA2, false, true));
                                                        break;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        str2 = str3;
                                                    }
                                                }
                                                zzea.zzc("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                throw e;
                                            }
                                            str3 = name;
                                            i2 = i4;
                                            i3 = iZza;
                                            arrayList.add(zzti.zzd(name, str4, str, capabilitiesForType, zA, zZzi, zA2, false, false));
                                        } catch (Exception e5) {
                                            e = e5;
                                            str2 = str3;
                                        }
                                    }
                                }
                                i2 = i4;
                                i3 = iZza;
                            } catch (Exception e6) {
                                e = e6;
                                str2 = name;
                            }
                        } else {
                            i2 = i4;
                            i3 = iZza;
                        }
                    }
                } else {
                    i2 = i4;
                    i3 = iZza;
                }
                i4 = i2 + 1;
                zztvVar2 = zztvVar;
                iZza = i3;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new zztw(e7, null);
        }
    }

    private static void zzh(List list, zzua zzuaVar) {
        Collections.sort(list, new zzts(zzuaVar));
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return u0.a(mediaCodecInfo);
        }
        if (zzay.zzh(str)) {
            return true;
        }
        String strZza = zzfuk.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }

    public static List zzc(zztr zztrVar, zzz zzzVar, boolean z, boolean z2) throws zztw {
        String strZzb = zzb(zzzVar);
        if (strZzb == null) {
            return zzfyf.zzn();
        }
        return zztrVar.zza(strZzb, z, z2);
    }
}
