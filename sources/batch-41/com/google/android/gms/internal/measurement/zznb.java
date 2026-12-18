package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Init of enum field 'zzc' uses external variables
	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zznb {
    public static final zznb zza;
    public static final zznb zzb;
    public static final zznb zzc;
    public static final zznb zzd;
    public static final zznb zze;
    public static final zznb zzf;
    public static final zznb zzg;
    public static final zznb zzh;
    public static final zznb zzi;
    public static final zznb zzj;
    public static final zznb zzk;
    public static final zznb zzl;
    public static final zznb zzm;
    public static final zznb zzn;
    public static final zznb zzo;
    public static final zznb zzp;
    public static final zznb zzq;
    public static final zznb zzr;
    private static final /* synthetic */ zznb[] zzs;
    private final zznc zzt;

    public final zznc zza() {
        return this.zzt;
    }

    static {
        zznb zznbVar = new zznb("DOUBLE", 0, zznc.DOUBLE, 1);
        zza = zznbVar;
        zznb zznbVar2 = new zznb("FLOAT", 1, zznc.FLOAT, 5);
        zzb = zznbVar2;
        zznc zzncVar = zznc.LONG;
        zznb zznbVar3 = new zznb("INT64", 2, zzncVar, 0);
        zzc = zznbVar3;
        zznb zznbVar4 = new zznb("UINT64", 3, zzncVar, 0);
        zzd = zznbVar4;
        zznc zzncVar2 = zznc.INT;
        zznb zznbVar5 = new zznb("INT32", 4, zzncVar2, 0);
        zze = zznbVar5;
        zznb zznbVar6 = new zznb("FIXED64", 5, zzncVar, 1);
        zzf = zznbVar6;
        zznb zznbVar7 = new zznb("FIXED32", 6, zzncVar2, 5);
        zzg = zznbVar7;
        zznb zznbVar8 = new zznb("BOOL", 7, zznc.BOOLEAN, 0);
        zzh = zznbVar8;
        zznb zznbVar9 = new zznb("STRING", 8, zznc.STRING, 2);
        zzi = zznbVar9;
        zznc zzncVar3 = zznc.MESSAGE;
        zznb zznbVar10 = new zznb("GROUP", 9, zzncVar3, 3);
        zzj = zznbVar10;
        zznb zznbVar11 = new zznb("MESSAGE", 10, zzncVar3, 2);
        zzk = zznbVar11;
        zznb zznbVar12 = new zznb("BYTES", 11, zznc.BYTE_STRING, 2);
        zzl = zznbVar12;
        zznb zznbVar13 = new zznb("UINT32", 12, zzncVar2, 0);
        zzm = zznbVar13;
        zznb zznbVar14 = new zznb("ENUM", 13, zznc.ENUM, 0);
        zzn = zznbVar14;
        zznb zznbVar15 = new zznb("SFIXED32", 14, zzncVar2, 5);
        zzo = zznbVar15;
        zznb zznbVar16 = new zznb("SFIXED64", 15, zzncVar, 1);
        zzp = zznbVar16;
        zznb zznbVar17 = new zznb("SINT32", 16, zzncVar2, 0);
        zzq = zznbVar17;
        zznb zznbVar18 = new zznb("SINT64", 17, zzncVar, 0);
        zzr = zznbVar18;
        zzs = new zznb[]{zznbVar, zznbVar2, zznbVar3, zznbVar4, zznbVar5, zznbVar6, zznbVar7, zznbVar8, zznbVar9, zznbVar10, zznbVar11, zznbVar12, zznbVar13, zznbVar14, zznbVar15, zznbVar16, zznbVar17, zznbVar18};
    }

    public static zznb[] values() {
        return (zznb[]) zzs.clone();
    }

    private zznb(String str, int i, zznc zzncVar, int i2) {
        super(str, i);
        this.zzt = zzncVar;
    }
}
