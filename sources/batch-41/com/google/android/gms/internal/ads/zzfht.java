package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfht extends zzgyv implements zzhah {
    private static final zzfht zza;
    private static volatile zzhao zzb;
    private int zzB;
    private int zzF;
    private int zzG;
    private int zzH;
    private long zzI;
    private int zzJ;
    private int zzQ;
    private int zzR;
    private int zzT;
    private long zzad;
    private int zzaf;
    private int zzag;
    private int zzah;
    private zzfja zzai;
    private int zzaj;
    private zzfiu zzak;
    private zzfib zzal;
    private zzfih zzam;
    private zzfie zzan;
    private zzfix zzao;
    private zzfio zzap;
    private zzfil zzaq;
    private zzhcc zzar;
    private zzfjd zzat;
    private int zzc;
    private int zzd;
    private int zze;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private String zzf = "";
    private zzgzd zzj = zzgyv.zzbG();
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzx = "";
    private String zzy = "";
    private String zzz = "";
    private String zzA = "";
    private String zzC = "";
    private String zzD = "";
    private zzgzg zzE = zzgyv.zzbI();
    private String zzK = "";
    private String zzL = "";
    private String zzM = "";
    private String zzN = "";
    private String zzO = "";
    private String zzP = "";
    private String zzS = "";
    private String zzU = "";
    private String zzV = "";
    private String zzW = "";
    private String zzX = "";
    private String zzY = "";
    private String zzZ = "";
    private String zzaa = "";
    private String zzab = "";
    private String zzac = "";
    private String zzae = "";
    private String zzas = "";

    public static /* synthetic */ void zzw(zzfht zzfhtVar, int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzfhtVar.zzJ = i - 2;
    }

    public static /* synthetic */ void zzy(zzfht zzfhtVar, int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzfhtVar.zzF = i - 2;
    }

    static {
        zzfht zzfhtVar = new zzfht();
        zza = zzfhtVar;
        zzgyv.zzbZ(zzfht.class, zzfhtVar);
    }

    public static zzfhq zza() {
        return (zzfhq) zza.zzaZ();
    }

    public static /* synthetic */ void zzc(zzfht zzfhtVar, Iterable iterable) {
        zzgzg zzgzgVar = zzfhtVar.zzE;
        if (!zzgzgVar.zzc()) {
            zzfhtVar.zzE = zzgyv.zzbJ(zzgzgVar);
        }
        zzgww.zzaQ(iterable, zzfhtVar.zzE);
    }

    private zzfht() {
    }

    public static /* synthetic */ void zzd(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzy = str;
    }

    public static /* synthetic */ void zzf(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzK = str;
    }

    public static /* synthetic */ void zzg(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzac = str;
    }

    public static /* synthetic */ void zzi(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzL = str;
    }

    public static /* synthetic */ void zzk(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzX = str;
    }

    public static /* synthetic */ void zzn(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzA = str;
    }

    public static /* synthetic */ void zzo(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzZ = str;
    }

    public static /* synthetic */ void zzq(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzu = str;
    }

    public static /* synthetic */ void zzr(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzab = str;
    }

    public static /* synthetic */ void zzv(zzfht zzfhtVar, String str) {
        str.getClass();
        zzfhtVar.zzaa = str;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzfhs zzfhsVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzfht.class) {
                                        zzgyqVar = zzb;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq(zza);
                                            zzb = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zza;
                    }
                    return new zzfhq(zzfhsVar);
                }
                return new zzfht();
            }
            return zzgyv.zzbQ(zza, "\u0004A\u0000\u0001\u0001AA\u0000\u0002\u0000\u0001\f\u0002\u0007\u0003\u0002\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\f\n\u0004\u000b\u0002\f\f\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ\u0012Ȉ\u0013Ȉ\u0014Ȉ\u0015Ȉ\u0016Ȉ\u0017Ȉ\u0018Ȉ\u0019%\u001aȈ\u001bȈ\u001cȈ\u001d\u0002\u001eȈ\u001f\u0002 \u0002!\u0002\"\u0002#\u0002$\u0002%,&\f'\f(\f)ဉ\u0001*ဉ\u0002+\u0004,Ȉ-Ȉ.Ȉ/\f0\u00041\u00042Ȉ3Ȉ4ဉ\u00035\f6ဉ\u00047Ȉ8\u00049ဉ\u0000:ဉ\u0005;ဉ\u0006<Ȉ=ဉ\u0007>ဉ\b?Ȉ@ȈAဉ\t", new Object[]{"zzc", "zzd", "zzk", "zzl", "zzp", "zzu", "zzy", "zzA", "zzB", "zzF", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzv", "zzw", "zzC", "zzD", "zzE", "zzM", "zzN", "zzV", "zzad", "zzf", "zzg", "zzh", "zzi", "zzm", "zzn", "zzo", "zzj", "zzag", "zzah", "zze", "zzak", "zzal", "zzQ", "zzS", "zzP", "zzO", "zzaj", "zzR", "zzT", "zzU", "zzz", "zzam", "zzG", "zzan", "zzae", "zzaf", "zzai", "zzao", "zzap", "zzW", "zzaq", "zzar", "zzas", "zzx", "zzat"});
        }
        return (byte) 1;
    }
}
