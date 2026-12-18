package com.google.android.gms.internal.measurement;

import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzkn {
    public static final zzkn zza;
    public static final zzkn zzb;
    public static final zzkn zzc;
    public static final zzkn zzd;
    public static final zzkn zze;
    public static final zzkn zzf;
    public static final zzkn zzg;
    public static final zzkn zzh;
    public static final zzkn zzi;
    public static final zzkn zzj;
    private static final /* synthetic */ zzkn[] zzk;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    public final Class zza() {
        return this.zzm;
    }

    static {
        zzkn zzknVar = new zzkn("VOID", 0, Void.class, Void.class, null);
        zza = zzknVar;
        Class cls = Integer.TYPE;
        zzkn zzknVar2 = new zzkn("INT", 1, cls, Integer.class, 0);
        zzb = zzknVar2;
        zzkn zzknVar3 = new zzkn("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzknVar3;
        zzkn zzknVar4 = new zzkn("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD));
        zzd = zzknVar4;
        zzkn zzknVar5 = new zzkn("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzknVar5;
        zzkn zzknVar6 = new zzkn("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzknVar6;
        zzkn zzknVar7 = new zzkn("STRING", 6, String.class, String.class, RootConfig.DEFAULT_URL);
        zzg = zzknVar7;
        zzkn zzknVar8 = new zzkn("BYTE_STRING", 7, zzjb.class, zzjb.class, zzjb.zzb);
        zzh = zzknVar8;
        zzkn zzknVar9 = new zzkn("ENUM", 8, cls, Integer.class, null);
        zzi = zzknVar9;
        zzkn zzknVar10 = new zzkn("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzknVar10;
        zzk = new zzkn[]{zzknVar, zzknVar2, zzknVar3, zzknVar4, zzknVar5, zzknVar6, zzknVar7, zzknVar8, zzknVar9, zzknVar10};
    }

    public static zzkn[] values() {
        return (zzkn[]) zzk.clone();
    }

    private zzkn(String str, int i, Class cls, Class cls2, Object obj) {
        super(str, i);
        this.zzl = cls;
        this.zzm = cls2;
        this.zzn = obj;
    }
}
