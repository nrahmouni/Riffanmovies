package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajl {
    private static final zzfvt zza = zzfvt.zzb(zzfup.zzc(':'));
    private static final zzfvt zzb = zzfvt.zzb(zzfup.zzc('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    public final int zza(zzadu zzaduVar, zzaep zzaepVar, List list) throws IOException {
        byte b;
        char c;
        int i = this.zzd;
        if (i == 0) {
            long jZzd = zzaduVar.zzd();
            zzaepVar.zza = (jZzd == -1 || jZzd < 8) ? 0L : jZzd - 8;
            this.zzd = 1;
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            char c2 = 2819;
            short s = 2817;
            short s2 = 2816;
            short s3 = 2192;
            if (i != 2) {
                long jZzf = zzaduVar.zzf();
                int iZzd = (int) ((zzaduVar.zzd() - zzaduVar.zzf()) - ((long) this.zze));
                zzen zzenVar = new zzen(iZzd);
                zzaduVar.zzi(zzenVar.zzN(), 0, iZzd);
                int i3 = 0;
                while (true) {
                    List list2 = this.zzc;
                    if (i3 >= list2.size()) {
                        zzaepVar.zza = 0L;
                        return 1;
                    }
                    zzajk zzajkVar = (zzajk) list2.get(i3);
                    zzenVar.zzL((int) (zzajkVar.zza - jZzf));
                    zzenVar.zzM(4);
                    int iZzi = zzenVar.zzi();
                    switch (zzenVar.zzB(iZzi, StandardCharsets.UTF_8)) {
                        case "SlowMotion_Data":
                            b = 0;
                            break;
                        case "Super_SlowMotion_Edit_Data":
                            b = 3;
                            break;
                        case "Super_SlowMotion_Data":
                            b = 1;
                            break;
                        case "Super_SlowMotion_Deflickering_On":
                            b = 4;
                            break;
                        case "Super_SlowMotion_BGM":
                            b = 2;
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        c = 2192;
                    } else if (b == 1) {
                        c = 2816;
                    } else if (b == 2) {
                        c = 2817;
                    } else if (b == 3) {
                        c = c2;
                    } else {
                        if (b != 4) {
                            throw zzaz.zza("Invalid SEF name", null);
                        }
                        c = 2820;
                    }
                    int i4 = zzajkVar.zzb - (iZzi + 8);
                    if (c == 2192) {
                        ArrayList arrayList = new ArrayList();
                        List listZzf = zzb.zzf(zzenVar.zzB(i4, StandardCharsets.UTF_8));
                        for (int i5 = 0; i5 < listZzf.size(); i5++) {
                            List listZzf2 = zza.zzf((CharSequence) listZzf.get(i5));
                            if (listZzf2.size() != 3) {
                                throw zzaz.zza(null, null);
                            }
                            try {
                                arrayList.add(new zzahl(Long.parseLong((String) listZzf2.get(0)), Long.parseLong((String) listZzf2.get(1)), 1 << (Integer.parseInt((String) listZzf2.get(2)) - 1)));
                            } catch (NumberFormatException e) {
                                throw zzaz.zza(null, e);
                            }
                        }
                        list.add(new zzahm(arrayList));
                    } else if (c != 2816 && c != 2817 && c != c2 && c != 2820) {
                        throw new IllegalStateException();
                    }
                    i3++;
                    c2 = 2819;
                }
            } else {
                long jZzd2 = zzaduVar.zzd();
                int i6 = this.zze - 20;
                zzen zzenVar2 = new zzen(i6);
                zzaduVar.zzi(zzenVar2.zzN(), 0, i6);
                int i7 = 0;
                while (i7 < i6 / 12) {
                    zzenVar2.zzM(i2);
                    short sZzD = zzenVar2.zzD();
                    if (sZzD == s3 || sZzD == s2 || sZzD == s || sZzD == 2819 || sZzD == 2820) {
                        this.zzc.add(new zzajk(sZzD, (jZzd2 - ((long) this.zze)) - ((long) zzenVar2.zzi()), zzenVar2.zzi()));
                    } else {
                        zzenVar2.zzM(8);
                    }
                    i7++;
                    i6 = i6;
                    i2 = 2;
                    s = 2817;
                    s2 = 2816;
                    s3 = 2192;
                }
                List list3 = this.zzc;
                if (list3.isEmpty()) {
                    zzaepVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzaepVar.zza = ((zzajk) list3.get(0)).zza;
                }
            }
        } else {
            zzen zzenVar3 = new zzen(8);
            zzaduVar.zzi(zzenVar3.zzN(), 0, 8);
            this.zze = zzenVar3.zzi() + 8;
            if (zzenVar3.zzg() != 1397048916) {
                zzaepVar.zza = 0L;
            } else {
                zzaepVar.zza = zzaduVar.zzf() - ((long) (this.zze - 12));
                this.zzd = 2;
            }
        }
        return 1;
    }

    public final void zzb() {
        this.zzc.clear();
        this.zzd = 0;
    }
}
