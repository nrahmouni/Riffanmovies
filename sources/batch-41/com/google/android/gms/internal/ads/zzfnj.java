package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfnj implements zzfmk {
    private static final zzfnj zza = new zzfnj();
    private static final Handler zzb = new Handler(Looper.getMainLooper());
    private static Handler zzc = null;
    private static final Runnable zzd = new zzfnf();
    private static final Runnable zze = new zzfng();
    private int zzg;
    private long zzm;
    private final List zzf = new ArrayList();
    private boolean zzh = false;
    private final List zzi = new ArrayList();
    private final zzfnc zzk = new zzfnc();
    private final zzfmm zzj = new zzfmm();
    private final zzfnd zzl = new zzfnd(new zzfnm());

    public static zzfnj zzd() {
        return zza;
    }

    public static /* bridge */ /* synthetic */ void zzg(zzfnj zzfnjVar) {
        zzfnjVar.zzg = 0;
        zzfnjVar.zzi.clear();
        zzfnjVar.zzh = false;
        for (zzflh zzflhVar : zzflz.zza().zzb()) {
        }
        zzfnjVar.zzm = System.nanoTime();
        zzfnc zzfncVar = zzfnjVar.zzk;
        zzfncVar.zzi();
        long jNanoTime = System.nanoTime();
        zzfmm zzfmmVar = zzfnjVar.zzj;
        zzfml zzfmlVarZza = zzfmmVar.zza();
        if (zzfncVar.zze().size() > 0) {
            for (String str : zzfncVar.zze()) {
                JSONObject jSONObjectZza = zzfmlVarZza.zza(null);
                View viewZza = zzfncVar.zza(str);
                zzfml zzfmlVarZzb = zzfmmVar.zzb();
                String strZzc = zzfncVar.zzc(str);
                if (strZzc != null) {
                    JSONObject jSONObjectZza2 = zzfmlVarZzb.zza(viewZza);
                    zzfmv.zzb(jSONObjectZza2, str);
                    try {
                        jSONObjectZza2.put("notVisibleReason", strZzc);
                    } catch (JSONException e) {
                        zzfmw.zza("Error with setting not visible reason", e);
                    }
                    zzfmv.zzc(jSONObjectZza, jSONObjectZza2);
                }
                zzfmv.zzf(jSONObjectZza);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                zzfnjVar.zzl.zzc(jSONObjectZza, hashSet, jNanoTime);
            }
        }
        zzfnc zzfncVar2 = zzfnjVar.zzk;
        if (zzfncVar2.zzf().size() > 0) {
            JSONObject jSONObjectZza3 = zzfmlVarZza.zza(null);
            zzfnjVar.zzk(null, zzfmlVarZza, jSONObjectZza3, 1, false);
            zzfmv.zzf(jSONObjectZza3);
            zzfnjVar.zzl.zzd(jSONObjectZza3, zzfncVar2.zzf(), jNanoTime);
        } else {
            zzfnjVar.zzl.zzb();
        }
        zzfncVar2.zzg();
        long jNanoTime2 = System.nanoTime() - zzfnjVar.zzm;
        List<zzfni> list = zzfnjVar.zzf;
        if (list.size() > 0) {
            for (zzfni zzfniVar : list) {
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                zzfniVar.zzb();
                if (zzfniVar instanceof zzfnh) {
                    ((zzfnh) zzfniVar).zza();
                }
            }
        }
        zzfmj.zza().zzc();
    }

    private final void zzk(View view, zzfml zzfmlVar, JSONObject jSONObject, int i, boolean z) {
        zzfmlVar.zzb(view, jSONObject, this, i == 1, z);
    }

    private static final void zzl() {
        Handler handler = zzc;
        if (handler != null) {
            handler.removeCallbacks(zze);
            zzc = null;
        }
    }

    public final void zzi() {
        if (zzc == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            zzc = handler;
            handler.post(zzd);
            zzc.postDelayed(zze, 200L);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    public final void zza(View view, zzfml zzfmlVar, JSONObject jSONObject, boolean z) {
        zzfnc zzfncVar;
        int iZzl;
        boolean z2;
        boolean z3;
        if (zzfna.zza(view) == null && (iZzl = (zzfncVar = this.zzk).zzl(view)) != 3) {
            JSONObject jSONObjectZza = zzfmlVar.zza(view);
            zzfmv.zzc(jSONObject, jSONObjectZza);
            String strZzd = zzfncVar.zzd(view);
            if (strZzd != null) {
                zzfmv.zzb(jSONObjectZza, strZzd);
                try {
                    jSONObjectZza.put("hasWindowFocus", Boolean.valueOf(this.zzk.zzk(view)));
                } catch (JSONException e) {
                    zzfmw.zza("Error with setting has window focus", e);
                }
                Boolean boolValueOf = Boolean.valueOf(this.zzk.zzj(strZzd));
                if (boolValueOf.booleanValue()) {
                    try {
                        jSONObjectZza.put("isPipActive", boolValueOf);
                    } catch (JSONException e2) {
                        zzfmw.zza("Error with setting is picture-in-picture active", e2);
                    }
                }
                this.zzk.zzh();
            } else {
                zzfnb zzfnbVarZzb = zzfncVar.zzb(view);
                if (zzfnbVarZzb != null) {
                    zzfmc zzfmcVarZza = zzfnbVarZzb.zza();
                    JSONArray jSONArray = new JSONArray();
                    ArrayList arrayListZzb = zzfnbVarZzb.zzb();
                    int size = arrayListZzb.size();
                    for (int i = 0; i < size; i++) {
                        jSONArray.put((String) arrayListZzb.get(i));
                    }
                    try {
                        jSONObjectZza.put("isFriendlyObstructionFor", jSONArray);
                        jSONObjectZza.put("friendlyObstructionClass", zzfmcVarZza.zzd());
                        jSONObjectZza.put("friendlyObstructionPurpose", zzfmcVarZza.zza());
                        jSONObjectZza.put("friendlyObstructionReason", zzfmcVarZza.zzc());
                    } catch (JSONException e3) {
                        zzfmw.zza("Error with setting friendly obstruction", e3);
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z && !z2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                zzk(view, zzfmlVar, jSONObjectZza, iZzl, z3);
            }
            this.zzg++;
        }
    }

    public final void zzh() {
        zzl();
    }

    public final void zzj() {
        zzl();
        this.zzf.clear();
        zzb.post(new zzfne(this));
    }
}
