package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzahu {
    public byte[] zzO;
    public zzafa zzU;
    public boolean zzV;
    public zzaez zzX;
    public int zzY;
    private int zzZ;
    public boolean zza;
    public String zzb;
    public String zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public boolean zzh;
    public byte[] zzi;
    public zzaey zzj;
    public byte[] zzk;
    public zzs zzl;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = -1;
    public int zzr = 0;
    public int zzs = -1;
    public float zzt = 0.0f;
    public float zzu = 0.0f;
    public float zzv = 0.0f;
    public byte[] zzw = null;
    public int zzx = -1;
    public boolean zzy = false;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = -1;
    public int zzC = 1000;
    public int zzD = 200;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public float zzN = -1.0f;
    public int zzP = 1;
    public int zzQ = -1;
    public int zzR = 8000;
    public long zzS = 0L;
    public long zzT = 0L;
    public boolean zzW = true;
    private String zzaa = "eng";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x019c */
    /* JADX WARN: Code duplicated, block: B:135:0x025f */
    /* JADX WARN: Code duplicated, block: B:185:0x03cc */
    /* JADX WARN: Code duplicated, block: B:190:0x03e5 */
    /* JADX WARN: Code duplicated, block: B:191:0x03e7 */
    /* JADX WARN: Code duplicated, block: B:194:0x03f4 */
    /* JADX WARN: Code duplicated, block: B:195:0x0404 */
    /* JADX WARN: Code duplicated, block: B:197:0x040a */
    /* JADX WARN: Code duplicated, block: B:199:0x040e */
    /* JADX WARN: Code duplicated, block: B:201:0x0413 */
    /* JADX WARN: Code duplicated, block: B:204:0x041b */
    /* JADX WARN: Code duplicated, block: B:206:0x0420 */
    /* JADX WARN: Code duplicated, block: B:209:0x0427 */
    /* JADX WARN: Code duplicated, block: B:212:0x0435 */
    /* JADX WARN: Code duplicated, block: B:215:0x043a */
    /* JADX WARN: Code duplicated, block: B:217:0x0440 */
    /* JADX WARN: Code duplicated, block: B:240:0x051a */
    /* JADX WARN: Code duplicated, block: B:245:0x053b */
    /* JADX WARN: Code duplicated, block: B:264:0x0587 */
    /* JADX WARN: Code duplicated, block: B:266:0x05a7 */
    /* JADX WARN: Code duplicated, block: B:268:0x05ad */
    /* JADX WARN: Code duplicated, block: B:284:0x05e0 */
    /* JADX WARN: Code duplicated, block: B:289:0x05fa */
    /* JADX WARN: Code duplicated, block: B:290:0x05fd */
    public final void zze(zzadw zzadwVar, int i) throws zzaz {
        byte b;
        List listZzo;
        List list;
        String str;
        int i2;
        String str2;
        int i3;
        zzx zzxVar;
        int i4;
        int iIntValue;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        String str3;
        zzez zzezVarZza;
        String str4 = this.zzc;
        int iZzn = 4;
        int i9 = 0;
        switch (str4) {
            case "V_MPEG4/ISO/AP":
                b = 6;
                break;
            case "V_MPEG4/ISO/SP":
                b = 4;
                break;
            case "A_MS/ACM":
                b = 23;
                break;
            case "A_TRUEHD":
                b = 18;
                break;
            case "A_VORBIS":
                b = 11;
                break;
            case "A_MPEG/L2":
                b = 14;
                break;
            case "A_MPEG/L3":
                b = 15;
                break;
            case "V_MS/VFW/FOURCC":
                b = 9;
                break;
            case "S_DVBSUB":
                b = 33;
                break;
            case "V_MPEG4/ISO/ASP":
                b = 5;
                break;
            case "V_MPEG4/ISO/AVC":
                b = 7;
                break;
            case "S_VOBSUB":
                b = 31;
                break;
            case "A_DTS/LOSSLESS":
                b = 21;
                break;
            case "A_AAC":
                b = 13;
                break;
            case "A_AC3":
                b = 16;
                break;
            case "A_DTS":
                b = 19;
                break;
            case "V_AV1":
                b = 2;
                break;
            case "V_VP8":
                b = 0;
                break;
            case "V_VP9":
                b = 1;
                break;
            case "S_HDMV/PGS":
                b = 32;
                break;
            case "V_THEORA":
                b = 10;
                break;
            case "A_DTS/EXPRESS":
                b = 20;
                break;
            case "A_PCM/FLOAT/IEEE":
                b = 26;
                break;
            case "A_PCM/INT/BIG":
                b = 25;
                break;
            case "A_PCM/INT/LIT":
                b = 24;
                break;
            case "S_TEXT/ASS":
                b = 28;
                break;
            case "S_TEXT/SSA":
                b = 29;
                break;
            case "V_MPEGH/ISO/HEVC":
                b = 8;
                break;
            case "S_TEXT/WEBVTT":
                b = 30;
                break;
            case "S_TEXT/UTF8":
                b = 27;
                break;
            case "V_MPEG2":
                b = 3;
                break;
            case "A_EAC3":
                b = 17;
                break;
            case "A_FLAC":
                b = 22;
                break;
            case "A_OPUS":
                b = 12;
                break;
            default:
                b = -1;
                break;
        }
        int i10 = 4096;
        String str5 = "audio/raw";
        zzk zzkVarZzg = null;
        String str6 = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        byte[] bArr = null;
        switch (b) {
            case 0:
                str5 = "video/x-vnd.on2.vp8";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null && (zzezVarZza = zzez.zza(new zzen(this.zzO))) != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11 = (z ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                } else if (zzay.zzj(str2)) {
                    if (this.zzr == 0) {
                        i7 = this.zzp;
                        iIntValue = -1;
                        if (i7 == -1) {
                            i7 = this.zzm;
                        }
                        this.zzp = i7;
                        i8 = this.zzq;
                        if (i8 == -1) {
                            i8 = this.zzn;
                        }
                        this.zzq = i8;
                    } else {
                        iIntValue = -1;
                    }
                    i5 = this.zzp;
                    if (i5 != iIntValue || (i6 = this.zzq) == iIntValue) {
                        f = -1.0f;
                    } else {
                        f = (this.zzn * i5) / (this.zzm * i6);
                    }
                    if (this.zzy) {
                        if (this.zzE != -1.0f && this.zzF != -1.0f && this.zzG != -1.0f && this.zzH != -1.0f && this.zzI != -1.0f && this.zzJ != -1.0f && this.zzK != -1.0f && this.zzL != -1.0f && this.zzM != -1.0f && this.zzN != -1.0f) {
                            bArr = new byte[25];
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder.put((byte) 0);
                            byteBufferOrder.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzM + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzN + 0.5f));
                            byteBufferOrder.putShort((short) this.zzC);
                            byteBufferOrder.putShort((short) this.zzD);
                        }
                        zzi zziVar = new zzi();
                        zziVar.zzc(this.zzz);
                        zziVar.zzb(this.zzB);
                        zziVar.zzd(this.zzA);
                        zziVar.zze(bArr);
                        zziVar.zzf(this.zzo);
                        zziVar.zza(this.zzo);
                        zzkVarZzg = zziVar.zzg();
                    }
                    if (this.zzb != null && zzahw.zzf.containsKey(this.zzb)) {
                        iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                    }
                    if (this.zzs == 0 || Float.compare(this.zzt, 0.0f) != 0 || Float.compare(this.zzu, 0.0f) != 0) {
                        i9 = iIntValue;
                    } else if (Float.compare(this.zzv, 0.0f) != 0) {
                        if (Float.compare(this.zzv, 90.0f) == 0) {
                            i9 = 90;
                        } else if (Float.compare(this.zzv, -180.0f) == 0 || Float.compare(this.zzv, 180.0f) == 0) {
                            i9 = 180;
                        } else if (Float.compare(this.zzv, -90.0f) == 0) {
                            i9 = 270;
                        } else {
                            i9 = iIntValue;
                        }
                    }
                    zzxVar.zzam(this.zzm);
                    zzxVar.zzQ(this.zzn);
                    zzxVar.zzad(f);
                    zzxVar.zzag(i9);
                    zzxVar.zzae(this.zzw);
                    zzxVar.zzak(this.zzx);
                    zzxVar.zzF(zzkVarZzg);
                    i4 = 2;
                } else {
                    if ("application/x-subrip".equals(str2) && !"text/x-ssa".equals(str2) && !"text/vtt".equals(str2) && !"application/vobsub".equals(str2) && !"application/pgs".equals(str2) && !"application/dvbsubs".equals(str2)) {
                        throw zzaz.zza("Unexpected MIME type.", null);
                    }
                    i4 = 3;
                }
                if (this.zzb != null && !zzahw.zzf.containsKey(this.zzb)) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i11);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan = zzxVar.zzan();
                zzaez zzaezVarZzw = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw;
                zzaezVarZzw.zzm(zzzVarZzan);
                return;
            case 1:
                byte[] bArr2 = this.zzk;
                listZzo = bArr2 == null ? null : zzfyf.zzo(bArr2);
                str5 = "video/x-vnd.on2.vp9";
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z2 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i12 = (z2 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder2.put((byte) 0);
                                byteBufferOrder2.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder2.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder2.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder2.putShort((short) this.zzC);
                                byteBufferOrder2.putShort((short) this.zzD);
                            }
                            zzi zziVar2 = new zzi();
                            zziVar2.zzc(this.zzz);
                            zziVar2.zzb(this.zzB);
                            zziVar2.zzd(this.zzA);
                            zziVar2.zze(bArr);
                            zziVar2.zzf(this.zzo);
                            zziVar2.zza(this.zzo);
                            zzkVarZzg = zziVar2.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i12);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan2 = zzxVar.zzan();
                zzaez zzaezVarZzw2 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw2;
                zzaezVarZzw2.zzm(zzzVarZzan2);
                return;
            case 2:
                byte[] bArr3 = this.zzk;
                listZzo = bArr3 == null ? null : zzfyf.zzo(bArr3);
                str5 = "video/av01";
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z3 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i13 = (z3 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder3 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder3.put((byte) 0);
                                byteBufferOrder3.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder3.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder3.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder3.putShort((short) this.zzC);
                                byteBufferOrder3.putShort((short) this.zzD);
                            }
                            zzi zziVar3 = new zzi();
                            zziVar3.zzc(this.zzz);
                            zziVar3.zzb(this.zzB);
                            zziVar3.zzd(this.zzA);
                            zziVar3.zze(bArr);
                            zziVar3.zzf(this.zzo);
                            zziVar3.zza(this.zzo);
                            zzkVarZzg = zziVar3.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i13);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan3 = zzxVar.zzan();
                zzaez zzaezVarZzw3 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw3;
                zzaezVarZzw3.zzm(zzzVarZzan3);
                return;
            case 3:
                str5 = "video/mpeg2";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z4 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i14 = (z4 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder4 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder4.put((byte) 0);
                                byteBufferOrder4.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder4.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder4.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder4.putShort((short) this.zzC);
                                byteBufferOrder4.putShort((short) this.zzD);
                            }
                            zzi zziVar4 = new zzi();
                            zziVar4.zzc(this.zzz);
                            zziVar4.zzb(this.zzB);
                            zziVar4.zzd(this.zzA);
                            zziVar4.zze(bArr);
                            zziVar4.zzf(this.zzo);
                            zziVar4.zza(this.zzo);
                            zzkVarZzg = zziVar4.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i14);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan4 = zzxVar.zzan();
                zzaez zzaezVarZzw4 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw4;
                zzaezVarZzw4.zzm(zzzVarZzan4);
                return;
            case 4:
            case 5:
            case 6:
                byte[] bArr4 = this.zzk;
                listZzo = bArr4 == null ? null : Collections.singletonList(bArr4);
                str5 = "video/mp4v-es";
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z5 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i15 = (z5 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder5 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder5.put((byte) 0);
                                byteBufferOrder5.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder5.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder5.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder5.putShort((short) this.zzC);
                                byteBufferOrder5.putShort((short) this.zzD);
                            }
                            zzi zziVar5 = new zzi();
                            zziVar5.zzc(this.zzz);
                            zziVar5.zzb(this.zzB);
                            zziVar5.zzd(this.zzA);
                            zziVar5.zze(bArr);
                            zziVar5.zzf(this.zzo);
                            zziVar5.zza(this.zzo);
                            zzkVarZzg = zziVar5.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i15);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan5 = zzxVar.zzan();
                zzaez zzaezVarZzw5 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw5;
                zzaezVarZzw5.zzm(zzzVarZzan5);
                return;
            case 7:
                zzacy zzacyVarZza = zzacy.zza(new zzen(zzi(this.zzc)));
                list = zzacyVarZza.zza;
                this.zzY = zzacyVarZza.zzb;
                str = zzacyVarZza.zzl;
                str5 = "video/avc";
                i2 = -1;
                iZzn = -1;
                List list2 = list;
                str6 = str;
                listZzo = list2;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z6 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i16 = (z6 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder6 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder6.put((byte) 0);
                                byteBufferOrder6.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder6.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder6.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder6.putShort((short) this.zzC);
                                byteBufferOrder6.putShort((short) this.zzD);
                            }
                            zzi zziVar6 = new zzi();
                            zziVar6.zzc(this.zzz);
                            zziVar6.zzb(this.zzB);
                            zziVar6.zzd(this.zzA);
                            zziVar6.zze(bArr);
                            zziVar6.zzf(this.zzo);
                            zziVar6.zza(this.zzo);
                            zzkVarZzg = zziVar6.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i16);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan6 = zzxVar.zzan();
                zzaez zzaezVarZzw6 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw6;
                zzaezVarZzw6.zzm(zzzVarZzan6);
                return;
            case 8:
                zzaei zzaeiVarZza = zzaei.zza(new zzen(zzi(this.zzc)));
                list = zzaeiVarZza.zza;
                this.zzY = zzaeiVarZza.zzb;
                str = zzaeiVarZza.zzn;
                str5 = "video/hevc";
                i2 = -1;
                iZzn = -1;
                List list3 = list;
                str6 = str;
                listZzo = list3;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z7 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i17 = (z7 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder7 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder7.put((byte) 0);
                                byteBufferOrder7.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder7.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder7.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder7.putShort((short) this.zzC);
                                byteBufferOrder7.putShort((short) this.zzD);
                            }
                            zzi zziVar7 = new zzi();
                            zziVar7.zzc(this.zzz);
                            zziVar7.zzb(this.zzB);
                            zziVar7.zzd(this.zzA);
                            zziVar7.zze(bArr);
                            zziVar7.zzf(this.zzo);
                            zziVar7.zza(this.zzo);
                            zzkVarZzg = zziVar7.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i17);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan7 = zzxVar.zzan();
                zzaez zzaezVarZzw7 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw7;
                zzaezVarZzw7.zzm(zzzVarZzan7);
                return;
            case 9:
                Pair pairZzf = zzf(new zzen(zzi(this.zzc)));
                str5 = (String) pairZzf.first;
                listZzo = (List) pairZzf.second;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z8 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i18 = (z8 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder8 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder8.put((byte) 0);
                                byteBufferOrder8.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder8.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder8.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder8.putShort((short) this.zzC);
                                byteBufferOrder8.putShort((short) this.zzD);
                            }
                            zzi zziVar8 = new zzi();
                            zziVar8.zzc(this.zzz);
                            zziVar8.zzb(this.zzB);
                            zziVar8.zzd(this.zzA);
                            zziVar8.zze(bArr);
                            zziVar8.zzf(this.zzo);
                            zziVar8.zza(this.zzo);
                            zzkVarZzg = zziVar8.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i18);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan8 = zzxVar.zzan();
                zzaez zzaezVarZzw8 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw8;
                zzaezVarZzw8.zzm(zzzVarZzan8);
                return;
            case 10:
                str5 = "video/x-unknown";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z9 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i19 = (z9 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder9 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder9.put((byte) 0);
                                byteBufferOrder9.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder9.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder9.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder9.putShort((short) this.zzC);
                                byteBufferOrder9.putShort((short) this.zzD);
                            }
                            zzi zziVar9 = new zzi();
                            zziVar9.zzc(this.zzz);
                            zziVar9.zzb(this.zzB);
                            zziVar9.zzd(this.zzA);
                            zziVar9.zze(bArr);
                            zziVar9.zzf(this.zzo);
                            zziVar9.zza(this.zzo);
                            zzkVarZzg = zziVar9.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i19);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan9 = zzxVar.zzan();
                zzaez zzaezVarZzw9 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw9;
                zzaezVarZzw9.zzm(zzzVarZzan9);
                return;
            case 11:
                i10 = 8192;
                listZzo = zzg(zzi(str4));
                str5 = "audio/vorbis";
                i2 = i10;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z10 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i110 = (z10 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder10 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder10.put((byte) 0);
                                byteBufferOrder10.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder10.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder10.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder10.putShort((short) this.zzC);
                                byteBufferOrder10.putShort((short) this.zzD);
                            }
                            zzi zziVar10 = new zzi();
                            zziVar10.zzc(this.zzz);
                            zziVar10.zzb(this.zzB);
                            zziVar10.zzd(this.zzA);
                            zziVar10.zze(bArr);
                            zziVar10.zzf(this.zzo);
                            zziVar10.zza(this.zzo);
                            zzkVarZzg = zziVar10.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i110);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan10 = zzxVar.zzan();
                zzaez zzaezVarZzw10 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw10;
                zzaezVarZzw10.zzm(zzzVarZzan10);
                return;
            case 12:
                i10 = 5760;
                listZzo = new ArrayList(3);
                listZzo.add(zzi(this.zzc));
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                listZzo.add(byteBufferAllocate.order(byteOrder).putLong(this.zzS).array());
                listZzo.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.zzT).array());
                str5 = "audio/opus";
                i2 = i10;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z11 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i111 = (z11 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder11 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder11.put((byte) 0);
                                byteBufferOrder11.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder11.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder11.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder11.putShort((short) this.zzC);
                                byteBufferOrder11.putShort((short) this.zzD);
                            }
                            zzi zziVar11 = new zzi();
                            zziVar11.zzc(this.zzz);
                            zziVar11.zzb(this.zzB);
                            zziVar11.zzd(this.zzA);
                            zziVar11.zze(bArr);
                            zziVar11.zzf(this.zzo);
                            zziVar11.zza(this.zzo);
                            zzkVarZzg = zziVar11.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i111);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan11 = zzxVar.zzan();
                zzaez zzaezVarZzw11 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw11;
                zzaezVarZzw11.zzm(zzzVarZzan11);
                return;
            case 13:
                listZzo = Collections.singletonList(zzi(str4));
                zzaco zzacoVarZza = zzacq.zza(this.zzk);
                this.zzR = zzacoVarZza.zza;
                this.zzP = zzacoVarZza.zzb;
                str6 = zzacoVarZza.zzc;
                str5 = "audio/mp4a-latm";
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z12 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i112 = (z12 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder12 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder12.put((byte) 0);
                                byteBufferOrder12.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder12.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder12.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder12.putShort((short) this.zzC);
                                byteBufferOrder12.putShort((short) this.zzD);
                            }
                            zzi zziVar12 = new zzi();
                            zziVar12.zzc(this.zzz);
                            zziVar12.zzb(this.zzB);
                            zziVar12.zzd(this.zzA);
                            zziVar12.zze(bArr);
                            zziVar12.zzf(this.zzo);
                            zziVar12.zza(this.zzo);
                            zzkVarZzg = zziVar12.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i112);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan12 = zzxVar.zzan();
                zzaez zzaezVarZzw12 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw12;
                zzaezVarZzw12.zzm(zzzVarZzan12);
                return;
            case 14:
                str5 = "audio/mpeg-L2";
                listZzo = null;
                i2 = i10;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z13 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i113 = (z13 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder13 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder13.put((byte) 0);
                                byteBufferOrder13.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder13.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder13.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder13.putShort((short) this.zzC);
                                byteBufferOrder13.putShort((short) this.zzD);
                            }
                            zzi zziVar13 = new zzi();
                            zziVar13.zzc(this.zzz);
                            zziVar13.zzb(this.zzB);
                            zziVar13.zzd(this.zzA);
                            zziVar13.zze(bArr);
                            zziVar13.zzf(this.zzo);
                            zziVar13.zza(this.zzo);
                            zzkVarZzg = zziVar13.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i113);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan13 = zzxVar.zzan();
                zzaez zzaezVarZzw13 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw13;
                zzaezVarZzw13.zzm(zzzVarZzan13);
                return;
            case 15:
                str5 = "audio/mpeg";
                listZzo = null;
                i2 = i10;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z14 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i114 = (z14 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder14 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder14.put((byte) 0);
                                byteBufferOrder14.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder14.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder14.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder14.putShort((short) this.zzC);
                                byteBufferOrder14.putShort((short) this.zzD);
                            }
                            zzi zziVar14 = new zzi();
                            zziVar14.zzc(this.zzz);
                            zziVar14.zzb(this.zzB);
                            zziVar14.zzd(this.zzA);
                            zziVar14.zze(bArr);
                            zziVar14.zzf(this.zzo);
                            zziVar14.zza(this.zzo);
                            zzkVarZzg = zziVar14.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i114);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan14 = zzxVar.zzan();
                zzaez zzaezVarZzw14 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw14;
                zzaezVarZzw14.zzm(zzzVarZzan14);
                return;
            case 16:
                str5 = "audio/ac3";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z15 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i115 = (z15 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder15 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder15.put((byte) 0);
                                byteBufferOrder15.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder15.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder15.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder15.putShort((short) this.zzC);
                                byteBufferOrder15.putShort((short) this.zzD);
                            }
                            zzi zziVar15 = new zzi();
                            zziVar15.zzc(this.zzz);
                            zziVar15.zzb(this.zzB);
                            zziVar15.zzd(this.zzA);
                            zziVar15.zze(bArr);
                            zziVar15.zzf(this.zzo);
                            zziVar15.zza(this.zzo);
                            zzkVarZzg = zziVar15.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i115);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan15 = zzxVar.zzan();
                zzaez zzaezVarZzw15 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw15;
                zzaezVarZzw15.zzm(zzzVarZzan15);
                return;
            case 17:
                str5 = "audio/eac3";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z16 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i116 = (z16 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder16 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder16.put((byte) 0);
                                byteBufferOrder16.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder16.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder16.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder16.putShort((short) this.zzC);
                                byteBufferOrder16.putShort((short) this.zzD);
                            }
                            zzi zziVar16 = new zzi();
                            zziVar16.zzc(this.zzz);
                            zziVar16.zzb(this.zzB);
                            zziVar16.zzd(this.zzA);
                            zziVar16.zze(bArr);
                            zziVar16.zzf(this.zzo);
                            zziVar16.zza(this.zzo);
                            zzkVarZzg = zziVar16.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i116);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan16 = zzxVar.zzan();
                zzaez zzaezVarZzw16 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw16;
                zzaezVarZzw16.zzm(zzzVarZzan16);
                return;
            case 18:
                this.zzU = new zzafa();
                str5 = "audio/true-hd";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z17 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i117 = (z17 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder17 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder17.put((byte) 0);
                                byteBufferOrder17.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder17.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder17.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder17.putShort((short) this.zzC);
                                byteBufferOrder17.putShort((short) this.zzD);
                            }
                            zzi zziVar17 = new zzi();
                            zziVar17.zzc(this.zzz);
                            zziVar17.zzb(this.zzB);
                            zziVar17.zzd(this.zzA);
                            zziVar17.zze(bArr);
                            zziVar17.zzf(this.zzo);
                            zziVar17.zza(this.zzo);
                            zzkVarZzg = zziVar17.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i117);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan17 = zzxVar.zzan();
                zzaez zzaezVarZzw17 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw17;
                zzaezVarZzw17.zzm(zzzVarZzan17);
                return;
            case 19:
            case 20:
                str5 = "audio/vnd.dts";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z18 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i118 = (z18 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder18 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder18.put((byte) 0);
                                byteBufferOrder18.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder18.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder18.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder18.putShort((short) this.zzC);
                                byteBufferOrder18.putShort((short) this.zzD);
                            }
                            zzi zziVar18 = new zzi();
                            zziVar18.zzc(this.zzz);
                            zziVar18.zzb(this.zzB);
                            zziVar18.zzd(this.zzA);
                            zziVar18.zze(bArr);
                            zziVar18.zzf(this.zzo);
                            zziVar18.zza(this.zzo);
                            zzkVarZzg = zziVar18.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i118);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan18 = zzxVar.zzan();
                zzaez zzaezVarZzw18 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw18;
                zzaezVarZzw18.zzm(zzzVarZzan18);
                return;
            case 21:
                str5 = "audio/vnd.dts.hd";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z19 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i119 = (z19 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder19 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder19.put((byte) 0);
                                byteBufferOrder19.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder19.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder19.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder19.putShort((short) this.zzC);
                                byteBufferOrder19.putShort((short) this.zzD);
                            }
                            zzi zziVar19 = new zzi();
                            zziVar19.zzc(this.zzz);
                            zziVar19.zzb(this.zzB);
                            zziVar19.zzd(this.zzA);
                            zziVar19.zze(bArr);
                            zziVar19.zzf(this.zzo);
                            zziVar19.zza(this.zzo);
                            zzkVarZzg = zziVar19.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i119);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan19 = zzxVar.zzan();
                zzaez zzaezVarZzw19 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw19;
                zzaezVarZzw19.zzm(zzzVarZzan19);
                return;
            case 22:
                listZzo = Collections.singletonList(zzi(str4));
                str5 = "audio/flac";
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z110 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1110 = (z110 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder110 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder110.put((byte) 0);
                                byteBufferOrder110.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder110.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder110.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder110.putShort((short) this.zzC);
                                byteBufferOrder110.putShort((short) this.zzD);
                            }
                            zzi zziVar110 = new zzi();
                            zziVar110.zzc(this.zzz);
                            zziVar110.zzb(this.zzB);
                            zziVar110.zzd(this.zzA);
                            zziVar110.zze(bArr);
                            zziVar110.zzf(this.zzo);
                            zziVar110.zza(this.zzo);
                            zzkVarZzg = zziVar110.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1110);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan110 = zzxVar.zzan();
                zzaez zzaezVarZzw110 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw110;
                zzaezVarZzw110.zzm(zzzVarZzan110);
                return;
            case 23:
                if (zzh(new zzen(zzi(this.zzc)))) {
                    iZzn = zzex.zzn(this.zzQ);
                    if (iZzn == 0) {
                        zzea.zzf("MatroskaExtractor", "Unsupported PCM bit depth: " + this.zzQ + ". Setting mimeType to audio/x-unknown");
                    } else {
                        listZzo = null;
                        str6 = null;
                        i2 = -1;
                    }
                    if (this.zzO != null) {
                        str6 = zzezVarZza.zza;
                        str5 = "video/dolby-vision";
                    }
                    str2 = str5;
                    boolean z111 = this.zzW;
                    if (true != this.zzV) {
                        i3 = 0;
                    } else {
                        i3 = 2;
                    }
                    int i1111 = (z111 ? 1 : 0) | i3;
                    zzxVar = new zzx();
                    if (!zzay.zzh(str2)) {
                        if (zzay.zzj(str2)) {
                            if (this.zzr == 0) {
                                i7 = this.zzp;
                                iIntValue = -1;
                                if (i7 == -1) {
                                    i7 = this.zzm;
                                }
                                this.zzp = i7;
                                i8 = this.zzq;
                                if (i8 == -1) {
                                    i8 = this.zzn;
                                }
                                this.zzq = i8;
                            } else {
                                iIntValue = -1;
                            }
                            i5 = this.zzp;
                            if (i5 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.zzy) {
                                if (this.zzE != -1.0f) {
                                    bArr = new byte[25];
                                    ByteBuffer byteBufferOrder111 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                    byteBufferOrder111.put((byte) 0);
                                    byteBufferOrder111.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                    byteBufferOrder111.putShort((short) (this.zzM + 0.5f));
                                    byteBufferOrder111.putShort((short) (this.zzN + 0.5f));
                                    byteBufferOrder111.putShort((short) this.zzC);
                                    byteBufferOrder111.putShort((short) this.zzD);
                                }
                                zzi zziVar111 = new zzi();
                                zziVar111.zzc(this.zzz);
                                zziVar111.zzb(this.zzB);
                                zziVar111.zzd(this.zzA);
                                zziVar111.zze(bArr);
                                zziVar111.zzf(this.zzo);
                                zziVar111.zza(this.zzo);
                                zzkVarZzg = zziVar111.zzg();
                            }
                            if (this.zzb != null) {
                                iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                            }
                            if (this.zzs == 0) {
                                i9 = iIntValue;
                            } else {
                                i9 = iIntValue;
                            }
                            zzxVar.zzam(this.zzm);
                            zzxVar.zzQ(this.zzn);
                            zzxVar.zzad(f);
                            zzxVar.zzag(i9);
                            zzxVar.zzae(this.zzw);
                            zzxVar.zzak(this.zzx);
                            zzxVar.zzF(zzkVarZzg);
                            i4 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        zzxVar.zzD(this.zzP);
                        zzxVar.zzai(this.zzR);
                        zzxVar.zzab(iZzn);
                        i4 = 1;
                    }
                    if (this.zzb != null) {
                        zzxVar.zzU(this.zzb);
                    }
                    zzxVar.zzR(i);
                    if (true != this.zza) {
                        str3 = "video/x-matroska";
                    } else {
                        str3 = "video/webm";
                    }
                    zzxVar.zzG(str3);
                    zzxVar.zzah(str2);
                    zzxVar.zzX(i2);
                    zzxVar.zzW(this.zzaa);
                    zzxVar.zzaj(i1111);
                    zzxVar.zzT(listZzo);
                    zzxVar.zzE(str6);
                    zzxVar.zzL(this.zzl);
                    zzz zzzVarZzan111 = zzxVar.zzan();
                    zzaez zzaezVarZzw111 = zzadwVar.zzw(this.zzd, i4);
                    this.zzX = zzaezVarZzw111;
                    zzaezVarZzw111.zzm(zzzVarZzan111);
                    return;
                }
                zzea.zzf("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                listZzo = null;
                str6 = null;
                str5 = "audio/x-unknown";
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z112 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1112 = (z112 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder112 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder112.put((byte) 0);
                                byteBufferOrder112.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder112.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder112.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder112.putShort((short) this.zzC);
                                byteBufferOrder112.putShort((short) this.zzD);
                            }
                            zzi zziVar112 = new zzi();
                            zziVar112.zzc(this.zzz);
                            zziVar112.zzb(this.zzB);
                            zziVar112.zzd(this.zzA);
                            zziVar112.zze(bArr);
                            zziVar112.zzf(this.zzo);
                            zziVar112.zza(this.zzo);
                            zzkVarZzg = zziVar112.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1112);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan112 = zzxVar.zzan();
                zzaez zzaezVarZzw112 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw112;
                zzaezVarZzw112.zzm(zzzVarZzan112);
                return;
            case 24:
                iZzn = zzex.zzn(this.zzQ);
                if (iZzn == 0) {
                    zzea.zzf("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.zzQ + ". Setting mimeType to audio/x-unknown");
                    listZzo = null;
                    str6 = null;
                    str5 = "audio/x-unknown";
                    i2 = -1;
                    iZzn = -1;
                } else {
                    listZzo = null;
                    str6 = null;
                    i2 = -1;
                }
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z113 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1113 = (z113 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder113 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder113.put((byte) 0);
                                byteBufferOrder113.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder113.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder113.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder113.putShort((short) this.zzC);
                                byteBufferOrder113.putShort((short) this.zzD);
                            }
                            zzi zziVar113 = new zzi();
                            zziVar113.zzc(this.zzz);
                            zziVar113.zzb(this.zzB);
                            zziVar113.zzd(this.zzA);
                            zziVar113.zze(bArr);
                            zziVar113.zzf(this.zzo);
                            zziVar113.zza(this.zzo);
                            zzkVarZzg = zziVar113.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1113);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan113 = zzxVar.zzan();
                zzaez zzaezVarZzw113 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw113;
                zzaezVarZzw113.zzm(zzzVarZzan113);
                return;
            case 25:
                int i20 = this.zzQ;
                if (i20 == 8) {
                    iZzn = 3;
                } else if (i20 == 16) {
                    iZzn = 268435456;
                } else if (i20 == 24) {
                    iZzn = 1342177280;
                } else {
                    if (i20 != 32) {
                        zzea.zzf("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + i20 + ". Setting mimeType to audio/x-unknown");
                        listZzo = null;
                        str6 = null;
                        str5 = "audio/x-unknown";
                        i2 = -1;
                        iZzn = -1;
                        if (this.zzO != null) {
                            str6 = zzezVarZza.zza;
                            str5 = "video/dolby-vision";
                        }
                        str2 = str5;
                        boolean z114 = this.zzW;
                        if (true != this.zzV) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        int i1114 = (z114 ? 1 : 0) | i3;
                        zzxVar = new zzx();
                        if (!zzay.zzh(str2)) {
                            if (zzay.zzj(str2)) {
                                if (this.zzr == 0) {
                                    i7 = this.zzp;
                                    iIntValue = -1;
                                    if (i7 == -1) {
                                        i7 = this.zzm;
                                    }
                                    this.zzp = i7;
                                    i8 = this.zzq;
                                    if (i8 == -1) {
                                        i8 = this.zzn;
                                    }
                                    this.zzq = i8;
                                } else {
                                    iIntValue = -1;
                                }
                                i5 = this.zzp;
                                if (i5 != iIntValue) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (this.zzy) {
                                    if (this.zzE != -1.0f) {
                                        bArr = new byte[25];
                                        ByteBuffer byteBufferOrder114 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                        byteBufferOrder114.put((byte) 0);
                                        byteBufferOrder114.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                        byteBufferOrder114.putShort((short) (this.zzM + 0.5f));
                                        byteBufferOrder114.putShort((short) (this.zzN + 0.5f));
                                        byteBufferOrder114.putShort((short) this.zzC);
                                        byteBufferOrder114.putShort((short) this.zzD);
                                    }
                                    zzi zziVar114 = new zzi();
                                    zziVar114.zzc(this.zzz);
                                    zziVar114.zzb(this.zzB);
                                    zziVar114.zzd(this.zzA);
                                    zziVar114.zze(bArr);
                                    zziVar114.zzf(this.zzo);
                                    zziVar114.zza(this.zzo);
                                    zzkVarZzg = zziVar114.zzg();
                                }
                                if (this.zzb != null) {
                                    iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                                }
                                if (this.zzs == 0) {
                                    i9 = iIntValue;
                                } else {
                                    i9 = iIntValue;
                                }
                                zzxVar.zzam(this.zzm);
                                zzxVar.zzQ(this.zzn);
                                zzxVar.zzad(f);
                                zzxVar.zzag(i9);
                                zzxVar.zzae(this.zzw);
                                zzxVar.zzak(this.zzx);
                                zzxVar.zzF(zzkVarZzg);
                                i4 = 2;
                            } else {
                                if ("application/x-subrip".equals(str2)) {
                                }
                                i4 = 3;
                            }
                            break;
                        } else {
                            zzxVar.zzD(this.zzP);
                            zzxVar.zzai(this.zzR);
                            zzxVar.zzab(iZzn);
                            i4 = 1;
                        }
                        if (this.zzb != null) {
                            zzxVar.zzU(this.zzb);
                        }
                        zzxVar.zzR(i);
                        if (true != this.zza) {
                            str3 = "video/x-matroska";
                        } else {
                            str3 = "video/webm";
                        }
                        zzxVar.zzG(str3);
                        zzxVar.zzah(str2);
                        zzxVar.zzX(i2);
                        zzxVar.zzW(this.zzaa);
                        zzxVar.zzaj(i1114);
                        zzxVar.zzT(listZzo);
                        zzxVar.zzE(str6);
                        zzxVar.zzL(this.zzl);
                        zzz zzzVarZzan114 = zzxVar.zzan();
                        zzaez zzaezVarZzw114 = zzadwVar.zzw(this.zzd, i4);
                        this.zzX = zzaezVarZzw114;
                        zzaezVarZzw114.zzm(zzzVarZzan114);
                        return;
                    }
                    iZzn = 1610612736;
                }
                listZzo = null;
                str6 = null;
                i2 = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z115 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1115 = (z115 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder115 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder115.put((byte) 0);
                                byteBufferOrder115.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder115.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder115.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder115.putShort((short) this.zzC);
                                byteBufferOrder115.putShort((short) this.zzD);
                            }
                            zzi zziVar115 = new zzi();
                            zziVar115.zzc(this.zzz);
                            zziVar115.zzb(this.zzB);
                            zziVar115.zzd(this.zzA);
                            zziVar115.zze(bArr);
                            zziVar115.zzf(this.zzo);
                            zziVar115.zza(this.zzo);
                            zzkVarZzg = zziVar115.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1115);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan115 = zzxVar.zzan();
                zzaez zzaezVarZzw115 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw115;
                zzaezVarZzw115.zzm(zzzVarZzan115);
                return;
            case 26:
                int i21 = this.zzQ;
                if (i21 == 32) {
                    listZzo = null;
                    str6 = null;
                    i2 = -1;
                } else {
                    zzea.zzf("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + i21 + ". Setting mimeType to audio/x-unknown");
                    listZzo = null;
                    str6 = null;
                    str5 = "audio/x-unknown";
                    i2 = -1;
                    iZzn = -1;
                }
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z116 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1116 = (z116 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder116 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder116.put((byte) 0);
                                byteBufferOrder116.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder116.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder116.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder116.putShort((short) this.zzC);
                                byteBufferOrder116.putShort((short) this.zzD);
                            }
                            zzi zziVar116 = new zzi();
                            zziVar116.zzc(this.zzz);
                            zziVar116.zzb(this.zzB);
                            zziVar116.zzd(this.zzA);
                            zziVar116.zze(bArr);
                            zziVar116.zzf(this.zzo);
                            zziVar116.zza(this.zzo);
                            zzkVarZzg = zziVar116.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1116);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan116 = zzxVar.zzan();
                zzaez zzaezVarZzw116 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw116;
                zzaezVarZzw116.zzm(zzzVarZzan116);
                return;
            case 27:
                str5 = "application/x-subrip";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z117 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1117 = (z117 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder117 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder117.put((byte) 0);
                                byteBufferOrder117.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder117.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder117.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder117.putShort((short) this.zzC);
                                byteBufferOrder117.putShort((short) this.zzD);
                            }
                            zzi zziVar117 = new zzi();
                            zziVar117.zzc(this.zzz);
                            zziVar117.zzb(this.zzB);
                            zziVar117.zzd(this.zzA);
                            zziVar117.zze(bArr);
                            zziVar117.zzf(this.zzo);
                            zziVar117.zza(this.zzo);
                            zzkVarZzg = zziVar117.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1117);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan117 = zzxVar.zzan();
                zzaez zzaezVarZzw117 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw117;
                zzaezVarZzw117.zzm(zzzVarZzan117);
                return;
            case 28:
            case TokenParametersOuterClass$TokenParameters.TRACKINGSTATUS_FIELD_NUMBER /* 29 */:
                listZzo = zzfyf.zzp(zzahw.zzb, zzi(this.zzc));
                str6 = null;
                str5 = "text/x-ssa";
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z118 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1118 = (z118 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder118 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder118.put((byte) 0);
                                byteBufferOrder118.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder118.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder118.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder118.putShort((short) this.zzC);
                                byteBufferOrder118.putShort((short) this.zzD);
                            }
                            zzi zziVar118 = new zzi();
                            zziVar118.zzc(this.zzz);
                            zziVar118.zzb(this.zzB);
                            zziVar118.zzd(this.zzA);
                            zziVar118.zze(bArr);
                            zziVar118.zzf(this.zzo);
                            zziVar118.zza(this.zzo);
                            zzkVarZzg = zziVar118.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1118);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan118 = zzxVar.zzan();
                zzaez zzaezVarZzw118 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw118;
                zzaezVarZzw118.zzm(zzzVarZzan118);
                return;
            case TokenParametersOuterClass$TokenParameters.USERID_FIELD_NUMBER /* 30 */:
                str5 = "text/vtt";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z119 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1119 = (z119 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder119 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder119.put((byte) 0);
                                byteBufferOrder119.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder119.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder119.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder119.putShort((short) this.zzC);
                                byteBufferOrder119.putShort((short) this.zzD);
                            }
                            zzi zziVar119 = new zzi();
                            zziVar119.zzc(this.zzz);
                            zziVar119.zzb(this.zzB);
                            zziVar119.zzd(this.zzA);
                            zziVar119.zze(bArr);
                            zziVar119.zzf(this.zzo);
                            zziVar119.zza(this.zzo);
                            zzkVarZzg = zziVar119.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i1119);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan119 = zzxVar.zzan();
                zzaez zzaezVarZzw119 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw119;
                zzaezVarZzw119.zzm(zzzVarZzan119);
                return;
            case TokenParametersOuterClass$TokenParameters.NETWORK_FIELD_NUMBER /* 31 */:
                listZzo = zzfyf.zzo(zzi(str4));
                str5 = "application/vobsub";
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z1110 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11110 = (z1110 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder1110 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder1110.put((byte) 0);
                                byteBufferOrder1110.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder1110.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder1110.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder1110.putShort((short) this.zzC);
                                byteBufferOrder1110.putShort((short) this.zzD);
                            }
                            zzi zziVar1110 = new zzi();
                            zziVar1110.zzc(this.zzz);
                            zziVar1110.zzb(this.zzB);
                            zziVar1110.zzd(this.zzA);
                            zziVar1110.zze(bArr);
                            zziVar1110.zzf(this.zzo);
                            zziVar1110.zza(this.zzo);
                            zzkVarZzg = zziVar1110.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i11110);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan1110 = zzxVar.zzan();
                zzaez zzaezVarZzw1110 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw1110;
                zzaezVarZzw1110.zzm(zzzVarZzan1110);
                return;
            case TokenParametersOuterClass$TokenParameters.MUTEAUDIO_FIELD_NUMBER /* 32 */:
                str5 = "application/pgs";
                listZzo = null;
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z1111 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11111 = (z1111 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder1111 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder1111.put((byte) 0);
                                byteBufferOrder1111.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder1111.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder1111.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder1111.putShort((short) this.zzC);
                                byteBufferOrder1111.putShort((short) this.zzD);
                            }
                            zzi zziVar1111 = new zzi();
                            zziVar1111.zzc(this.zzz);
                            zziVar1111.zzb(this.zzB);
                            zziVar1111.zzd(this.zzA);
                            zziVar1111.zze(bArr);
                            zziVar1111.zzf(this.zzo);
                            zziVar1111.zza(this.zzo);
                            zzkVarZzg = zziVar1111.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i11111);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan1111 = zzxVar.zzan();
                zzaez zzaezVarZzw1111 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw1111;
                zzaezVarZzw1111.zzm(zzzVarZzan1111);
                return;
            case TokenParametersOuterClass$TokenParameters.USERAGE_FIELD_NUMBER /* 33 */:
                byte[] bArr5 = new byte[4];
                System.arraycopy(zzi(str4), 0, bArr5, 0, 4);
                listZzo = zzfyf.zzo(bArr5);
                str5 = "application/dvbsubs";
                str6 = null;
                i2 = -1;
                iZzn = -1;
                if (this.zzO != null) {
                    str6 = zzezVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str2 = str5;
                boolean z1112 = this.zzW;
                if (true != this.zzV) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11112 = (z1112 ? 1 : 0) | i3;
                zzxVar = new zzx();
                if (!zzay.zzh(str2)) {
                    if (zzay.zzj(str2)) {
                        if (this.zzr == 0) {
                            i7 = this.zzp;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                            i8 = this.zzq;
                            if (i8 == -1) {
                                i8 = this.zzn;
                            }
                            this.zzq = i8;
                        } else {
                            iIntValue = -1;
                        }
                        i5 = this.zzp;
                        if (i5 != iIntValue) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzy) {
                            if (this.zzE != -1.0f) {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder1112 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder1112.put((byte) 0);
                                byteBufferOrder1112.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                                byteBufferOrder1112.putShort((short) (this.zzM + 0.5f));
                                byteBufferOrder1112.putShort((short) (this.zzN + 0.5f));
                                byteBufferOrder1112.putShort((short) this.zzC);
                                byteBufferOrder1112.putShort((short) this.zzD);
                            }
                            zzi zziVar1112 = new zzi();
                            zziVar1112.zzc(this.zzz);
                            zziVar1112.zzb(this.zzB);
                            zziVar1112.zzd(this.zzA);
                            zziVar1112.zze(bArr);
                            zziVar1112.zzf(this.zzo);
                            zziVar1112.zza(this.zzo);
                            zzkVarZzg = zziVar1112.zzg();
                        }
                        if (this.zzb != null) {
                            iIntValue = ((Integer) zzahw.zzf.get(this.zzb)).intValue();
                        }
                        if (this.zzs == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzxVar.zzam(this.zzm);
                        zzxVar.zzQ(this.zzn);
                        zzxVar.zzad(f);
                        zzxVar.zzag(i9);
                        zzxVar.zzae(this.zzw);
                        zzxVar.zzak(this.zzx);
                        zzxVar.zzF(zzkVarZzg);
                        i4 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2)) {
                        }
                        i4 = 3;
                    }
                    break;
                } else {
                    zzxVar.zzD(this.zzP);
                    zzxVar.zzai(this.zzR);
                    zzxVar.zzab(iZzn);
                    i4 = 1;
                }
                if (this.zzb != null) {
                    zzxVar.zzU(this.zzb);
                }
                zzxVar.zzR(i);
                if (true != this.zza) {
                    str3 = "video/x-matroska";
                } else {
                    str3 = "video/webm";
                }
                zzxVar.zzG(str3);
                zzxVar.zzah(str2);
                zzxVar.zzX(i2);
                zzxVar.zzW(this.zzaa);
                zzxVar.zzaj(i11112);
                zzxVar.zzT(listZzo);
                zzxVar.zzE(str6);
                zzxVar.zzL(this.zzl);
                zzz zzzVarZzan1112 = zzxVar.zzan();
                zzaez zzaezVarZzw1112 = zzadwVar.zzw(this.zzd, i4);
                this.zzX = zzaezVarZzw1112;
                zzaezVarZzw1112.zzm(zzzVarZzan1112);
                return;
            default:
                throw zzaz.zza("Unrecognized codec identifier.", null);
        }
    }

    public static /* synthetic */ void zzd(zzahu zzahuVar) {
        zzahuVar.zzX.getClass();
    }

    private static Pair zzf(zzen zzenVar) throws zzaz {
        try {
            zzenVar.zzM(16);
            long jZzs = zzenVar.zzs();
            if (jZzs == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jZzs == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (jZzs != 826496599) {
                zzea.zzf("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            int iZzc = zzenVar.zzc() + 20;
            byte[] bArrZzN = zzenVar.zzN();
            while (true) {
                int length = bArrZzN.length;
                if (iZzc >= length - 4) {
                    throw zzaz.zza("Failed to find FourCC VC1 initialization data", null);
                }
                int i = iZzc + 1;
                if (bArrZzN[iZzc] == 0 && bArrZzN[i] == 0 && bArrZzN[iZzc + 2] == 1 && bArrZzN[iZzc + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrZzN, iZzc, length)));
                }
                iZzc = i;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing FourCC private data", null);
        }
    }

    private static List zzg(byte[] bArr) throws zzaz {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw zzaz.zza("Error parsing vorbis codec private", null);
            }
            int i3 = 0;
            int i4 = 1;
            while (true) {
                int i5 = bArr[i4];
                i4++;
                i = i5 & 255;
                if (i != 255) {
                    break;
                }
                i3 += 255;
            }
            int i6 = i3 + i;
            int i7 = 0;
            while (true) {
                int i8 = bArr[i4];
                i4++;
                i2 = i8 & 255;
                if (i2 != 255) {
                    break;
                }
                i7 += 255;
            }
            int i9 = i7 + i2;
            if (bArr[i4] != 1) {
                throw zzaz.zza("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i4, bArr2, 0, i6);
            int i10 = i4 + i6;
            if (bArr[i10] != 3) {
                throw zzaz.zza("Error parsing vorbis codec private", null);
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw zzaz.zza("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing vorbis codec private", null);
        }
    }

    private final byte[] zzi(String str) throws zzaz {
        byte[] bArr = this.zzk;
        if (bArr != null) {
            return bArr;
        }
        throw zzaz.zza("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    private static boolean zzh(zzen zzenVar) throws zzaz {
        try {
            int iZzk = zzenVar.zzk();
            if (iZzk == 1) {
                return true;
            }
            if (iZzk == 65534) {
                zzenVar.zzL(24);
                if (zzenVar.zzt() == zzahw.zze.getMostSignificantBits() && zzenVar.zzt() == zzahw.zze.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing MS/ACM codec private", null);
        }
    }
}
