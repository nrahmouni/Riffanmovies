package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfnc {
    private final HashMap zza = new HashMap();
    private final HashMap zzb = new HashMap();
    private final HashMap zzc = new HashMap();
    private final HashSet zzd = new HashSet();
    private final HashSet zze = new HashSet();
    private final HashSet zzf = new HashSet();
    private final HashMap zzg = new HashMap();
    private final HashSet zzh = new HashSet();
    private final Map zzi = new WeakHashMap();
    private boolean zzj;

    public final HashSet zze() {
        return this.zzf;
    }

    public final HashSet zzf() {
        return this.zze;
    }

    public final void zzh() {
        this.zzj = true;
    }

    public final View zza(String str) {
        return (View) this.zzc.get(str);
    }

    public final zzfnb zzb(View view) {
        HashMap map = this.zzb;
        zzfnb zzfnbVar = (zzfnb) map.get(view);
        if (zzfnbVar != null) {
            map.remove(view);
        }
        return zzfnbVar;
    }

    public final String zzc(String str) {
        return (String) this.zzg.get(str);
    }

    public final String zzd(View view) {
        HashMap map = this.zza;
        if (map.size() == 0) {
            return null;
        }
        String str = (String) map.get(view);
        if (str != null) {
            map.remove(view);
        }
        return str;
    }

    public final void zzg() {
        this.zza.clear();
        this.zzb.clear();
        this.zzc.clear();
        this.zzd.clear();
        this.zze.clear();
        this.zzf.clear();
        this.zzg.clear();
        this.zzj = false;
        this.zzh.clear();
    }

    public final boolean zzj(String str) {
        return this.zzh.contains(str);
    }

    public final boolean zzk(View view) {
        Map map = this.zzi;
        if (!map.containsKey(view)) {
            return true;
        }
        map.put(view, Boolean.TRUE);
        return false;
    }

    public final int zzl(View view) {
        if (this.zzd.contains(view)) {
            return 1;
        }
        return this.zzj ? 2 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzi() {
        String str;
        Activity activity;
        boolean zIsInPictureInPictureMode;
        Boolean bool;
        zzflz zzflzVarZza = zzflz.zza();
        if (zzflzVarZza != null) {
            for (zzflh zzflhVar : zzflzVarZza.zzb()) {
                View viewZzf = zzflhVar.zzf();
                if (zzflhVar.zzj()) {
                    String strZzh = zzflhVar.zzh();
                    if (viewZzf != null) {
                        Context context = viewZzf.getContext();
                        while (true) {
                            str = null;
                            if (context instanceof ContextWrapper) {
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                    break;
                                }
                                context = ((ContextWrapper) context).getBaseContext();
                            } else {
                                activity = null;
                                break;
                            }
                        }
                        if (activity != null) {
                            zIsInPictureInPictureMode = activity.isInPictureInPictureMode();
                        } else {
                            zIsInPictureInPictureMode = false;
                        }
                        if (zIsInPictureInPictureMode) {
                            this.zzh.add(strZzh);
                        }
                        if (!viewZzf.isAttachedToWindow()) {
                            str = "notAttached";
                        } else {
                            if (viewZzf.hasWindowFocus()) {
                                this.zzi.remove(viewZzf);
                                bool = Boolean.FALSE;
                            } else {
                                Map map = this.zzi;
                                if (map.containsKey(viewZzf)) {
                                    bool = (Boolean) map.get(viewZzf);
                                } else {
                                    Boolean bool2 = Boolean.FALSE;
                                    map.put(viewZzf, bool2);
                                    bool = bool2;
                                }
                            }
                            if (bool.booleanValue() && !zIsInPictureInPictureMode) {
                                str = "noWindowFocus";
                            } else {
                                HashSet hashSet = new HashSet();
                                View view = viewZzf;
                                while (true) {
                                    if (view != null) {
                                        String strZza = zzfna.zza(view);
                                        if (strZza != null) {
                                            str = strZza;
                                            break;
                                        }
                                        hashSet.add(view);
                                        Object parent = view.getParent();
                                        if (parent instanceof View) {
                                            view = (View) parent;
                                        } else {
                                            view = null;
                                        }
                                    } else {
                                        this.zzd.addAll(hashSet);
                                        break;
                                    }
                                }
                            }
                        }
                        if (str == null) {
                            this.zze.add(strZzh);
                            this.zza.put(viewZzf, strZzh);
                            for (zzfmc zzfmcVar : zzflhVar.zzi()) {
                                View view2 = (View) zzfmcVar.zzb().get();
                                if (view2 != null) {
                                    HashMap map2 = this.zzb;
                                    zzfnb zzfnbVar = (zzfnb) map2.get(view2);
                                    if (zzfnbVar != null) {
                                        zzfnbVar.zzc(zzflhVar.zzh());
                                    } else {
                                        map2.put(view2, new zzfnb(zzfmcVar, zzflhVar.zzh()));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.zzf.add(strZzh);
                            this.zzc.put(strZzh, viewZzf);
                            this.zzg.put(strZzh, str);
                        }
                    } else {
                        this.zzf.add(strZzh);
                        this.zzg.put(strZzh, "noAdView");
                    }
                }
            }
        }
    }
}
