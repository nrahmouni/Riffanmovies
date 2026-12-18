package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzafp implements zzafh {
    public final zzfyf zza;
    private final int zzb;

    private zzafp(int i, zzfyf zzfyfVar) {
        this.zzb = i;
        this.zza = zzfyfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final int zza() {
        return this.zzb;
    }

    public static zzafp zzc(int i, zzen zzenVar) {
        String str;
        String str2;
        zzfyc zzfycVar = new zzfyc();
        int iZzd = zzenVar.zzd();
        int iZzb = -2;
        while (zzenVar.zza() > 8) {
            int iZzi = zzenVar.zzi();
            int iZzc = zzenVar.zzc() + zzenVar.zzi();
            zzenVar.zzK(iZzc);
            zzafh zzafqVar = null;
            if (iZzi != 1414744396) {
                switch (iZzi) {
                    case 1718776947:
                        if (iZzb == 2) {
                            zzenVar.zzM(4);
                            int iZzi2 = zzenVar.zzi();
                            int iZzi3 = zzenVar.zzi();
                            zzenVar.zzM(4);
                            int iZzi4 = zzenVar.zzi();
                            switch (iZzi4) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                zzx zzxVar = new zzx();
                                zzxVar.zzam(iZzi2);
                                zzxVar.zzQ(iZzi3);
                                zzxVar.zzah(str2);
                                zzafqVar = new zzafq(zzxVar.zzan());
                            } else {
                                zzea.zzf("StreamFormatChunk", "Ignoring track with unsupported compression " + iZzi4);
                            }
                        } else if (iZzb != 1) {
                            zzea.zzf("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzex.zzD(iZzb)));
                        } else {
                            int iZzk = zzenVar.zzk();
                            if (iZzk == 1) {
                                str = "audio/raw";
                            } else if (iZzk == 85) {
                                str = "audio/mpeg";
                            } else if (iZzk == 255) {
                                str = "audio/mp4a-latm";
                            } else if (iZzk != 8192) {
                                str = iZzk != 8193 ? null : "audio/vnd.dts";
                            } else {
                                str = "audio/ac3";
                            }
                            if (str != null) {
                                int iZzk2 = zzenVar.zzk();
                                int iZzi5 = zzenVar.zzi();
                                zzenVar.zzM(6);
                                int iZzn = zzex.zzn(zzenVar.zzk());
                                int iZzk3 = zzenVar.zza() > 0 ? zzenVar.zzk() : 0;
                                zzx zzxVar2 = new zzx();
                                zzxVar2.zzah(str);
                                zzxVar2.zzD(iZzk2);
                                zzxVar2.zzai(iZzi5);
                                if (str.equals("audio/raw") && iZzn != 0) {
                                    zzxVar2.zzab(iZzn);
                                }
                                if (str.equals("audio/mp4a-latm") && iZzk3 > 0) {
                                    byte[] bArr = new byte[iZzk3];
                                    zzenVar.zzH(bArr, 0, iZzk3);
                                    zzxVar2.zzT(zzfyf.zzo(bArr));
                                }
                                zzafqVar = new zzafq(zzxVar2.zzan());
                            } else {
                                zzea.zzf("StreamFormatChunk", "Ignoring track with unsupported format tag " + iZzk);
                            }
                        }
                        break;
                    case 1751742049:
                        zzafqVar = zzafm.zzb(zzenVar);
                        break;
                    case 1752331379:
                        zzafqVar = zzafn.zzd(zzenVar);
                        break;
                    case 1852994675:
                        zzafqVar = zzafr.zzb(zzenVar);
                        break;
                }
            } else {
                zzafqVar = zzc(zzenVar.zzi(), zzenVar);
            }
            if (zzafqVar != null) {
                if (zzafqVar.zza() == 1752331379) {
                    iZzb = ((zzafn) zzafqVar).zzb();
                }
                zzfycVar.zzf(zzafqVar);
            }
            zzenVar.zzL(iZzc);
            zzenVar.zzK(iZzd);
        }
        return new zzafp(i, zzfycVar.zzi());
    }

    @Nullable
    public final zzafh zzb(Class cls) {
        zzfyf zzfyfVar = this.zza;
        int size = zzfyfVar.size();
        int i = 0;
        while (i < size) {
            zzafh zzafhVar = (zzafh) zzfyfVar.get(i);
            i++;
            if (zzafhVar.getClass() == cls) {
                return zzafhVar;
            }
        }
        return null;
    }
}
