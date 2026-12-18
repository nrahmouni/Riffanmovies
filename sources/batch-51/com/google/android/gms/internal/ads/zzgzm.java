package com.google.android.gms.internal.ads;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Init of enum field 'zzb' uses external variables
	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzgzm {
    public static final zzgzm zza;
    public static final zzgzm zzb;
    public static final zzgzm zzc;
    public static final zzgzm zzd;
    public static final zzgzm zze;
    public static final zzgzm zzf;
    public static final zzgzm zzg;
    public static final zzgzm zzh;
    public static final zzgzm zzi;
    public static final zzgzm zzj;
    private static final /* synthetic */ zzgzm[] zzk;
    private final Class zzl;

    public final Class zza() {
        return this.zzl;
    }

    static {
        zzgzm zzgzmVar = new zzgzm("VOID", 0, Void.class, Void.class, null);
        zza = zzgzmVar;
        Class cls = Integer.TYPE;
        zzgzm zzgzmVar2 = new zzgzm("INT", 1, cls, Integer.class, 0);
        zzb = zzgzmVar2;
        zzgzm zzgzmVar3 = new zzgzm("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzgzmVar3;
        zzgzm zzgzmVar4 = new zzgzm("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzgzmVar4;
        zzgzm zzgzmVar5 = new zzgzm("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzgzmVar5;
        zzgzm zzgzmVar6 = new zzgzm("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzgzmVar6;
        zzgzm zzgzmVar7 = new zzgzm("STRING", 6, String.class, String.class, "");
        zzg = zzgzmVar7;
        zzgzm zzgzmVar8 = new zzgzm("BYTE_STRING", 7, zzgxn.class, zzgxn.class, zzgxn.zzb);
        zzh = zzgzmVar8;
        zzgzm zzgzmVar9 = new zzgzm("ENUM", 8, cls, Integer.class, null);
        zzi = zzgzmVar9;
        zzgzm zzgzmVar10 = new zzgzm("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzgzmVar10;
        zzk = new zzgzm[]{zzgzmVar, zzgzmVar2, zzgzmVar3, zzgzmVar4, zzgzmVar5, zzgzmVar6, zzgzmVar7, zzgzmVar8, zzgzmVar9, zzgzmVar10};
    }

    public static zzgzm[] values() {
        return (zzgzm[]) zzk.clone();
    }

    private zzgzm(String str, int i, Class cls, Class cls2, Object obj) {
        super(str, i);
        this.zzl = cls2;
    }
}
