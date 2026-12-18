package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbaa extends Thread {
    private boolean zza;
    private boolean zzb;
    private final Object zzc;
    private final zzazr zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;
    private final boolean zzn;
    private final boolean zzo;

    @VisibleForTesting
    public final zzazz zza(@Nullable View view, zzazq zzazqVar) {
        if (view != null) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            if ((view instanceof TextView) && !(view instanceof EditText)) {
                CharSequence text = ((TextView) view).getText();
                if (!TextUtils.isEmpty(text)) {
                    zzazqVar.zzh(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
                    return new zzazz(this, 1, 0);
                }
            } else if ((view instanceof WebView) && !(view instanceof zzcfe)) {
                WebView webView = (WebView) view;
                if (PlatformVersion.isAtLeastKitKat()) {
                    zzazqVar.zzf();
                    webView.post(new zzazy(this, zzazqVar, webView, globalVisibleRect));
                    return new zzazz(this, 0, 1);
                }
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    zzazz zzazzVarZza = zza(viewGroup.getChildAt(i3), zzazqVar);
                    i += zzazzVarZza.zza;
                    i2 += zzazzVarZza.zzb;
                }
                return new zzazz(this, i, i2);
            }
        }
        return new zzazz(this, 0, 0);
    }

    public zzbaa() {
        zzazr zzazrVar = new zzazr();
        this.zza = false;
        this.zzb = false;
        this.zzd = zzazrVar;
        this.zzc = new Object();
        this.zzf = ((Long) zzbet.zzd.zze()).intValue();
        this.zzg = ((Long) zzbet.zza.zze()).intValue();
        this.zzh = ((Long) zzbet.zze.zze()).intValue();
        this.zzi = ((Long) zzbet.zzc.zze()).intValue();
        this.zzj = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzai)).intValue();
        this.zzk = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaj)).intValue();
        this.zzl = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzak)).intValue();
        this.zze = ((Long) zzbet.zzf.zze()).intValue();
        this.zzm = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzam);
        this.zzn = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzan)).booleanValue();
        this.zzo = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzao)).booleanValue();
        ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzap)).booleanValue();
        setName("ContentFetchTask");
    }

    @VisibleForTesting
    public final void zzb(View view) {
        try {
            zzazq zzazqVar = new zzazq(this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzo);
            Context contextZzb = com.google.android.gms.ads.internal.zzv.zzb().zzb();
            if (contextZzb != null) {
                String str = this.zzm;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = (String) view.getTag(contextZzb.getResources().getIdentifier((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzal), "id", contextZzb.getPackageName()));
                    if (str2 != null && str2.equals(str)) {
                        return;
                    }
                }
            }
            zzazz zzazzVarZza = zza(view, zzazqVar);
            zzazqVar.zzj();
            if (zzazzVarZza.zza == 0 && zzazzVarZza.zzb == 0) {
                return;
            }
            int i = zzazzVarZza.zzb;
            if (i != 0) {
                if (i == 0) {
                }
                this.zzd.zza(zzazqVar);
            } else if (zzazqVar.zzb() == 0) {
                return;
            }
            if (this.zzd.zzc(zzazqVar)) {
                return;
            }
            this.zzd.zza(zzazqVar);
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Exception in fetchContentOnUIThread", e);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "ContentFetchTask.fetchContent");
        }
    }

    public final void zzd() {
        synchronized (this.zzc) {
            if (this.zza) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Content hash thread already started, quitting...");
            } else {
                this.zza = true;
                start();
            }
        }
    }

    public final void zze() {
        synchronized (this.zzc) {
            this.zzb = true;
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("ContentFetchThread: paused, pause = true");
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ea */
    /* JADX WARN: Code duplicated, block: B:63:0x00e6 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Object obj;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                try {
                    Context contextZzb = com.google.android.gms.ads.internal.zzv.zzb().zzb();
                    if (contextZzb != null) {
                        ActivityManager activityManager = (ActivityManager) contextZzb.getSystemService("activity");
                        KeyguardManager keyguardManager = (KeyguardManager) contextZzb.getSystemService("keyguard");
                        if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ActivityManager.RunningAppProcessInfo next = it.next();
                                    if (Process.myPid() == next.pid) {
                                        if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) contextZzb.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                            Activity activityZza = com.google.android.gms.ads.internal.zzv.zzb().zza();
                                            if (activityZza == null) {
                                                int i = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zze("ContentFetchThread: no activity. Sleeping.");
                                                zze();
                                                break;
                                            }
                                            View viewFindViewById = null;
                                            try {
                                                if (activityZza.getWindow() != null && activityZza.getWindow().getDecorView() != null) {
                                                    viewFindViewById = activityZza.getWindow().getDecorView().findViewById(R.id.content);
                                                }
                                            } catch (Exception e) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "ContentFetchTask.extractContent");
                                                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zze("Failed getting root view of activity. Content not extracted.");
                                            }
                                            if (viewFindViewById == null) {
                                                break;
                                            }
                                            viewFindViewById.post(new zzazw(this, viewFindViewById));
                                            break;
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                        Thread.sleep(this.zze * 1000);
                        obj = this.zzc;
                        synchronized (obj) {
                            while (this.zzb) {
                                try {
                                    try {
                                        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zze("ContentFetchTask: waiting");
                                        obj.wait();
                                    } catch (InterruptedException unused) {
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(th2, "ContentFetchTask.isInForeground");
                }
                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("ContentFetchTask: sleeping");
                zze();
                Thread.sleep(this.zze * 1000);
            } catch (InterruptedException e2) {
                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Error in ContentFetchTask", e2);
            } catch (Exception e3) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Error in ContentFetchTask", e3);
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "ContentFetchTask.run");
            }
            obj = this.zzc;
            synchronized (obj) {
                while (this.zzb) {
                    try {
                        try {
                            int i8 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zze("ContentFetchTask: waiting");
                            obj.wait();
                        } catch (InterruptedException unused2) {
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    @VisibleForTesting
    public final void zzc(zzazq zzazqVar, WebView webView, String str, boolean z) {
        zzazqVar.zze();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (!this.zzn && !TextUtils.isEmpty(webView.getTitle())) {
                    zzazqVar.zzi(webView.getTitle() + "\n" + strOptString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    zzazqVar.zzi(strOptString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzazqVar.zzl()) {
                this.zzd.zzb(zzazqVar);
            }
        } catch (JSONException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Json string may be malformed.");
        } catch (Throwable th) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get webview content.", th);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "ContentFetchTask.processWebViewContent");
        }
    }
}
