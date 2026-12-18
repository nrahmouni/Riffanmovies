package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.protobuf.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzyu extends zzza implements zzmc {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfzq zzc = zzfzq.zzb(new Comparator() { // from class: com.google.android.gms.internal.ads.zzxu
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            Integer num2 = (Integer) obj2;
            int i = zzyu.zzb;
            if (num.intValue() == -1) {
                return num2.intValue() == -1 ? 0 : -1;
            }
            if (num2.intValue() == -1) {
                return 1;
            }
            return num.intValue() - num2.intValue();
        }
    });

    @Nullable
    public final Context zza;
    private final Object zzd;

    @GuardedBy("lock")
    private zzyi zze;

    @Nullable
    @GuardedBy("lock")
    private Thread zzf;

    @Nullable
    private zzym zzg;
    private zze zzh;
    private final zzxq zzi;

    private static void zzt(zzxk zzxkVar, zzbr zzbrVar, Map map) {
        for (int i = 0; i < zzxkVar.zzb; i++) {
            if (((zzbn) zzbrVar.zzD.get(zzxkVar.zzb(i))) != null) {
                throw null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final Pair zzd(zzyz zzyzVar, int[][][] iArr, final int[] iArr2, zzvh zzvhVar, zzbl zzblVar) throws zzin {
        final zzyi zzyiVar;
        int i;
        final boolean z;
        final String str;
        final String languageTag;
        int[] iArr3;
        int length;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        Context context2;
        synchronized (this.zzd) {
            this.zzf = Thread.currentThread();
            zzyiVar = this.zze;
        }
        if (zzyiVar.zzQ && Build.VERSION.SDK_INT >= 32 && this.zzg == null) {
            this.zzg = new zzym(this.zza, this);
        }
        int i2 = 2;
        zzyv[] zzyvVarArr = new zzyv[2];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= 2) {
                z = false;
                break;
            }
            if (zzyzVar.zzc(i4) == 2 && zzyzVar.zzd(i4).zzb > 0) {
                z = true;
                break;
            }
            i4++;
        }
        Pair pairZzv = zzv(1, zzyzVar, iArr, new zzyo() { // from class: com.google.android.gms.internal.ads.zzxz
            @Override // com.google.android.gms.internal.ads.zzyo
            public final List zza(int i5, zzbm zzbmVar, int[] iArr4) {
                zzxz zzxzVar = this;
                final zzyu zzyuVar = zzxzVar.zza;
                final zzyi zzyiVar2 = zzyiVar;
                zzfvf zzfvfVar = new zzfvf() { // from class: com.google.android.gms.internal.ads.zzyb
                    public final boolean zza(Object obj) {
                        return zzyu.zzm(zzyuVar, zzyiVar2, (zzz) obj);
                    }
                };
                int i6 = iArr2[i5];
                int i7 = zzfyf.zzd;
                zzfyc zzfycVar = new zzfyc();
                int i8 = 0;
                while (i8 < zzbmVar.zza) {
                    zzfycVar.zzf(new zzye(i5, zzbmVar, i8, zzyiVar2, iArr4[i8], z, zzfvfVar, i6));
                    i8++;
                    zzxzVar = this;
                }
                return zzfycVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzya
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzye) Collections.max((List) obj)).compareTo((zzye) Collections.max((List) obj2));
            }
        });
        if (pairZzv != null) {
            zzyvVarArr[((Integer) pairZzv.second).intValue()] = (zzyv) pairZzv.first;
        }
        if (pairZzv == null) {
            str = null;
        } else {
            Object obj = pairZzv.first;
            str = ((zzyv) obj).zza.zzb(((zzyv) obj).zzb[0]).zzd;
        }
        int i5 = ((zzbr) zzyiVar).zzu.zzb;
        final Point pointZzw = (!((zzbr) zzyiVar).zzk || (context2 = this.zza) == null) ? null : zzex.zzw(context2);
        Pair pairZzv2 = zzv(2, zzyzVar, iArr, new zzyo() { // from class: com.google.android.gms.internal.ads.zzxx
            /* JADX WARN: Code duplicated, block: B:29:0x004c */
            @Override // com.google.android.gms.internal.ads.zzyo
            public final List zza(int i6, zzbm zzbmVar, int[] iArr4) {
                int i7;
                int i8;
                int i9;
                int i10;
                Point point;
                int i11 = zzyu.zzb;
                zzyi zzyiVar2 = zzyiVar;
                int i12 = iArr2[i6];
                Point point2 = pointZzw;
                int i13 = point2 != null ? point2.x : ((zzbr) zzyiVar2).zzi;
                int i14 = point2 != null ? point2.y : ((zzbr) zzyiVar2).zzj;
                boolean z2 = ((zzbr) zzyiVar2).zzl;
                int i15 = -1;
                if (i13 == Integer.MAX_VALUE) {
                    i7 = k0.READ_DONE;
                } else if (i14 == Integer.MAX_VALUE) {
                    i7 = Integer.MAX_VALUE;
                } else {
                    int i16 = Integer.MAX_VALUE;
                    for (int i17 = 0; i17 < zzbmVar.zza; i17++) {
                        zzz zzzVarZzb = zzbmVar.zzb(i17);
                        int i18 = zzzVarZzb.zzv;
                        if (i18 > 0 && (i8 = zzzVarZzb.zzw) > 0) {
                            if (!z2) {
                                i9 = i14;
                                i10 = i13;
                            } else if ((i18 > i8) != (i13 > i14)) {
                                i10 = i14;
                                i9 = i13;
                            } else {
                                i9 = i14;
                                i10 = i13;
                            }
                            int i19 = i18 * i9;
                            int i20 = i8 * i10;
                            if (i19 >= i20) {
                                String str2 = zzex.zza;
                                point = new Point(i10, ((i20 + i18) - 1) / i18);
                            } else {
                                String str3 = zzex.zza;
                                point = new Point(((i19 + i8) - 1) / i8, i9);
                            }
                            int i21 = i18 * i8;
                            if (i18 >= ((int) (point.x * 0.98f)) && i8 >= ((int) (point.y * 0.98f)) && i21 < i16) {
                                i16 = i21;
                            }
                        }
                    }
                    i7 = i16;
                }
                int i22 = zzfyf.zzd;
                zzfyc zzfycVar = new zzfyc();
                int i23 = 0;
                while (i23 < zzbmVar.zza) {
                    int iZza = zzbmVar.zzb(i23).zza();
                    zzfycVar.zzf(new zzys(i6, zzbmVar, i23, zzyiVar2, iArr4[i23], str, i12, i7 == Integer.MAX_VALUE || (iZza != i15 && iZza <= i7)));
                    i23++;
                    i15 = -1;
                }
                return zzfycVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxy
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                List list = (List) obj2;
                List list2 = (List) obj3;
                return zzfxu.zzj().zzc((zzys) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzyq
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        return zzys.zzd((zzys) obj4, (zzys) obj5);
                    }
                }), (zzys) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzyq
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        return zzys.zzd((zzys) obj4, (zzys) obj5);
                    }
                }), new Comparator() { // from class: com.google.android.gms.internal.ads.zzyq
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        return zzys.zzd((zzys) obj4, (zzys) obj5);
                    }
                }).zzb(list.size(), list2.size()).zzc((zzys) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzyr
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        return zzys.zza((zzys) obj4, (zzys) obj5);
                    }
                }), (zzys) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzyr
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        return zzys.zza((zzys) obj4, (zzys) obj5);
                    }
                }), new Comparator() { // from class: com.google.android.gms.internal.ads.zzyr
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        return zzys.zza((zzys) obj4, (zzys) obj5);
                    }
                }).zza();
            }
        });
        int i6 = 4;
        Pair pairZzv3 = pairZzv2 == null ? zzv(4, zzyzVar, iArr, new zzyo() { // from class: com.google.android.gms.internal.ads.zzxv
            @Override // com.google.android.gms.internal.ads.zzyo
            public final List zza(int i7, zzbm zzbmVar, int[] iArr4) {
                int i8 = zzyu.zzb;
                int i9 = zzfyf.zzd;
                zzfyc zzfycVar = new zzfyc();
                for (int i10 = 0; i10 < zzbmVar.zza; i10++) {
                    zzfycVar.zzf(new zzyf(i7, zzbmVar, i10, zzyiVar, iArr4[i10]));
                }
                return zzfycVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxw
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((zzyf) ((List) obj2).get(0)).compareTo((zzyf) ((List) obj3).get(0));
            }
        }) : null;
        if (pairZzv3 != null) {
            zzyvVarArr[((Integer) pairZzv3.second).intValue()] = (zzyv) pairZzv3.first;
        } else if (pairZzv2 != null) {
            zzyvVarArr[((Integer) pairZzv2.second).intValue()] = (zzyv) pairZzv2.first;
        }
        if (!((zzbr) zzyiVar).zzx || (context = this.zza) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            languageTag = null;
        } else {
            String str2 = zzex.zza;
            languageTag = locale.toLanguageTag();
        }
        int i7 = 3;
        Pair pairZzv4 = zzv(3, zzyzVar, iArr, new zzyo() { // from class: com.google.android.gms.internal.ads.zzyc
            @Override // com.google.android.gms.internal.ads.zzyo
            public final List zza(int i8, zzbm zzbmVar, int[] iArr4) {
                int i9 = zzyu.zzb;
                int i10 = zzfyf.zzd;
                zzfyc zzfycVar = new zzfyc();
                for (int i11 = 0; i11 < zzbmVar.zza; i11++) {
                    String str3 = languageTag;
                    int i12 = i11;
                    zzfycVar.zzf(new zzyn(i8, zzbmVar, i12, zzyiVar, iArr4[i11], str, str3));
                }
                return zzfycVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzyd
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((zzyn) ((List) obj2).get(0)).compareTo((zzyn) ((List) obj3).get(0));
            }
        });
        if (pairZzv4 != null) {
            zzyvVarArr[((Integer) pairZzv4.second).intValue()] = (zzyv) pairZzv4.first;
        }
        int i8 = 0;
        while (i8 < i2) {
            int iZzc = zzyzVar.zzc(i8);
            if (iZzc != i2 && iZzc != i && iZzc != i7 && iZzc != i6) {
                zzxk zzxkVarZzd = zzyzVar.zzd(i8);
                int[][] iArr4 = iArr[i8];
                int i9 = i3;
                int i10 = i9;
                zzbm zzbmVar = null;
                zzyg zzygVar = null;
                while (i9 < zzxkVarZzd.zzb) {
                    zzbm zzbmVarZzb = zzxkVarZzd.zzb(i9);
                    int[] iArr5 = iArr4[i9];
                    zzyg zzygVar2 = zzygVar;
                    for (int i11 = i3; i11 < zzbmVarZzb.zza; i11++) {
                        if (zzmb.zza(iArr5[i11], zzyiVar.zzR)) {
                            zzyg zzygVar3 = new zzyg(zzbmVarZzb.zzb(i11), iArr5[i11]);
                            if (zzygVar2 == null || zzygVar3.compareTo(zzygVar2) > 0) {
                                zzygVar2 = zzygVar3;
                                zzbmVar = zzbmVarZzb;
                                i10 = i11;
                            }
                        }
                    }
                    i9++;
                    zzygVar = zzygVar2;
                    i3 = 0;
                }
                zzyvVarArr[i8] = zzbmVar == null ? null : new zzyv(zzbmVar, new int[]{i10}, 0);
            }
            i8++;
            i2 = 2;
            i3 = 0;
            i7 = 3;
            i = 1;
            i6 = 4;
        }
        HashMap map = new HashMap();
        int i12 = 2;
        for (int i13 = 0; i13 < 2; i13++) {
            zzt(zzyzVar.zzd(i13), zzyiVar, map);
        }
        zzt(zzyzVar.zze(), zzyiVar, map);
        for (int i14 = 0; i14 < 2; i14++) {
            if (((zzbn) map.get(Integer.valueOf(zzyzVar.zzc(i14)))) != null) {
                throw null;
            }
        }
        int i15 = 0;
        while (i15 < i12) {
            zzxk zzxkVarZzd2 = zzyzVar.zzd(i15);
            if (zzyiVar.zzf(i15, zzxkVarZzd2)) {
                if (zzyiVar.zzd(i15, zzxkVarZzd2) != null) {
                    throw null;
                }
                zzyvVarArr[i15] = null;
            }
            i15++;
            i12 = 2;
        }
        int i16 = 0;
        for (int i17 = i12; i16 < i17; i17 = 2) {
            int iZzc2 = zzyzVar.zzc(i16);
            if (zzyiVar.zze(i16) || ((zzbr) zzyiVar).zzE.contains(Integer.valueOf(iZzc2))) {
                zzyvVarArr[i16] = null;
            }
            i16++;
        }
        zzxq zzxqVar = this.zzi;
        zzzl zzzlVarZzq = zzq();
        zzfyf zzfyfVarZzd = zzxr.zzd(zzyvVarArr);
        int i18 = 2;
        zzyw[] zzywVarArr = new zzyw[2];
        int i19 = 0;
        while (i19 < i18) {
            zzyv zzyvVar = zzyvVarArr[i19];
            if (zzyvVar != null && (length = (iArr3 = zzyvVar.zzb).length) != 0) {
                zzywVarArr[i19] = length == 1 ? new zzyx(zzyvVar.zza, iArr3[0], 0, 0, null) : zzxqVar.zza(zzyvVar.zza, iArr3, 0, zzzlVarZzq, (zzfyf) zzfyfVarZzd.get(i19));
            }
            i19++;
            i18 = 2;
        }
        zzme[] zzmeVarArr = new zzme[i18];
        for (int i20 = 0; i20 < i18; i20++) {
            zzmeVarArr[i20] = (zzyiVar.zze(i20) || ((zzbr) zzyiVar).zzE.contains(Integer.valueOf(zzyzVar.zzc(i20))) || (zzyzVar.zzc(i20) != -2 && zzywVarArr[i20] == null)) ? null : zzme.zza;
        }
        return Pair.create(zzmeVarArr, zzywVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    @Nullable
    public final zzmc zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    public final boolean zzn() {
        return true;
    }

    public zzyu(Context context) {
        zzxq zzxqVar = new zzxq();
        zzyi zzyiVar = zzyi.zzF;
        this.zzd = new Object();
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzi = zzxqVar;
        if (zzyiVar instanceof zzyi) {
            this.zze = zzyiVar;
        } else {
            zzyh zzyhVar = new zzyh(zzyiVar, null);
            zzyhVar.zzw(zzyiVar);
            this.zze = new zzyi(zzyhVar);
        }
        this.zzh = zze.zza;
        if (this.zze.zzQ && context == null) {
            zzea.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static /* bridge */ /* synthetic */ int zzb(int i, int i2) {
        return (i == 0 || i != i2) ? Integer.bitCount(i & i2) : k0.READ_DONE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005d */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* synthetic */ boolean zzm(zzyu zzyuVar, zzyi zzyiVar, zzz zzzVar) {
        zzym zzymVar;
        zzym zzymVar2;
        if (zzyiVar.zzQ) {
            int i = zzzVar.zzG;
            byte b = -1;
            if (i != -1 && i > 2) {
                String str = zzzVar.zzo;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -2123537834:
                            if (str.equals("audio/eac3-joc")) {
                                b = 2;
                            }
                            break;
                        case 187078296:
                            if (str.equals("audio/ac3")) {
                                b = 0;
                            }
                            break;
                        case 187078297:
                            if (str.equals("audio/ac4")) {
                                b = 3;
                            }
                            break;
                        case 1504578661:
                            if (str.equals("audio/eac3")) {
                                b = 1;
                            }
                            break;
                    }
                    if ((b != 0 && b != 1 && b != 2 && b != 3) || (Build.VERSION.SDK_INT >= 32 && (zzymVar2 = zzyuVar.zzg) != null && zzymVar2.zze())) {
                        return Build.VERSION.SDK_INT >= 32 ? false : false;
                    }
                } else if (Build.VERSION.SDK_INT >= 32 || (zzymVar = zzyuVar.zzg) == null || !zzymVar.zze() || !zzymVar.zzc() || !zzyuVar.zzg.zzd() || !zzyuVar.zzg.zzb(zzyuVar.zzh, zzzVar)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu() {
        boolean z;
        zzym zzymVar;
        synchronized (this.zzd) {
            z = false;
            if (this.zze.zzQ && Build.VERSION.SDK_INT >= 32 && (zzymVar = this.zzg) != null && zzymVar.zze()) {
                z = true;
            }
        }
        if (z) {
            zzs();
        }
    }

    @Nullable
    private static final Pair zzv(int i, zzyz zzyzVar, int[][][] iArr, zzyo zzyoVar, Comparator comparator) {
        RandomAccess randomAccessZzo;
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 2; i2++) {
            if (i == zzyzVar.zzc(i2)) {
                zzxk zzxkVarZzd = zzyzVar.zzd(i2);
                for (int i3 = 0; i3 < zzxkVarZzd.zzb; i3++) {
                    zzbm zzbmVarZzb = zzxkVarZzd.zzb(i3);
                    List listZza = zzyoVar.zza(i2, zzbmVarZzb, iArr[i2][i3]);
                    int i4 = zzbmVarZzb.zza;
                    boolean[] zArr = new boolean[i4];
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i5 + 1;
                        zzyp zzypVar = (zzyp) listZza.get(i5);
                        int iZzb = zzypVar.zzb();
                        if (!zArr[i5] && iZzb != 0) {
                            if (iZzb == 1) {
                                randomAccessZzo = zzfyf.zzo(zzypVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzypVar);
                                for (int i7 = i6; i7 < i4; i7++) {
                                    zzyp zzypVar2 = (zzyp) listZza.get(i7);
                                    if (zzypVar2.zzb() == 2 && zzypVar.zzc(zzypVar2)) {
                                        arrayList2.add(zzypVar2);
                                        z = true;
                                        zArr[i7] = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                randomAccessZzo = arrayList2;
                            }
                            arrayList.add(randomAccessZzo);
                        }
                        i5 = i6;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((zzyp) list.get(i8)).zzc;
        }
        zzyp zzypVar3 = (zzyp) list.get(0);
        return Pair.create(new zzyv(zzypVar3.zzb, iArr2, 0), Integer.valueOf(zzypVar3.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzmc
    public final void zza(zzma zzmaVar) {
        synchronized (this.zzd) {
            boolean z = this.zze.zzU;
        }
    }

    public final zzyi zzf() {
        zzyi zzyiVar;
        synchronized (this.zzd) {
            zzyiVar = this.zze;
        }
        return zzyiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    public final void zzj() {
        zzym zzymVar;
        synchronized (this.zzd) {
            Thread thread = this.zzf;
            if (thread != null) {
                zzdd.zzg(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzymVar = this.zzg) != null) {
            zzymVar.zza();
            this.zzg = null;
        }
        super.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    public final void zzk(zze zzeVar) {
        if (this.zzh.equals(zzeVar)) {
            return;
        }
        this.zzh = zzeVar;
        zzu();
    }

    public final void zzl(zzyh zzyhVar) {
        boolean z;
        zzyi zzyiVar = new zzyi(zzyhVar);
        synchronized (this.zzd) {
            z = !this.zze.equals(zzyiVar);
            this.zze = zzyiVar;
        }
        if (z) {
            if (zzyiVar.zzQ && this.zza == null) {
                zzea.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            zzs();
        }
    }

    public static int zzc(zzz zzzVar, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzzVar.zzd)) {
            return 4;
        }
        String strZzh = zzh(str);
        String strZzh2 = zzh(zzzVar.zzd);
        if (strZzh2 != null && strZzh != null) {
            if (!strZzh2.startsWith(strZzh) && !strZzh.startsWith(strZzh2)) {
                String str2 = zzex.zza;
                if (!strZzh2.split("-", 2)[0].equals(strZzh.split("-", 2)[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        }
        if (!z || strZzh2 != null) {
            return 0;
        }
        return 1;
    }

    @Nullable
    public static String zzh(@Nullable String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "und")) {
            return str;
        }
        return null;
    }
}
