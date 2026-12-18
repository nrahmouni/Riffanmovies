package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzccr extends zzcbf implements TextureView.SurfaceTextureListener, zzcbp {
    private final zzcbz zzc;
    private final zzcca zzd;
    private final zzcby zze;

    @Nullable
    private final zzdsc zzf;
    private zzcbe zzg;
    private Surface zzh;
    private zzcbq zzi;
    private String zzj;
    private String[] zzk;
    private boolean zzl;
    private int zzm;
    private zzcbx zzn;
    private final boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private float zzt;

    private final boolean zzac() {
        return zzad() && this.zzm != 1;
    }

    private final boolean zzad() {
        zzcbq zzcbqVar = this.zzi;
        return (zzcbqVar == null || !zzcbqVar.zzV() || this.zzl) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.ads", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final int zzb() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            return zzcbqVar.zzr();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final int zzd() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final int zze() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final String zzj() {
        return "ExoPlayer/2".concat(true != this.zzo ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzr(zzcbe zzcbeVar) {
        this.zzg = zzcbeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    @Nullable
    public final Integer zzw() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            return zzcbqVar.zzC();
        }
        return null;
    }

    public static /* synthetic */ void zzG(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzi();
        }
    }

    public static /* synthetic */ void zzH(zzccr zzccrVar, int i) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.onWindowVisibilityChanged(i);
        }
    }

    public static /* synthetic */ void zzI(zzccr zzccrVar, String str) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzb("ExoPlayerAdapter error", str);
        }
    }

    public static /* synthetic */ void zzJ(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zze();
        }
    }

    public static /* synthetic */ void zzK(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zza();
        }
    }

    public static /* synthetic */ void zzL(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzh();
        }
    }

    public static /* synthetic */ void zzM(zzccr zzccrVar) {
        float fZza = zzccrVar.zzb.zza();
        zzcbq zzcbqVar = zzccrVar.zzi;
        if (zzcbqVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zzcbqVar.zzT(fZza, false);
        } catch (IOException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("", e);
        }
    }

    public static /* synthetic */ void zzN(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzd();
        }
    }

    public static /* synthetic */ void zzO(zzccr zzccrVar, int i, int i2) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzj(i, i2);
        }
    }

    public static /* synthetic */ void zzP(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzf();
        }
    }

    public static /* synthetic */ void zzQ(zzccr zzccrVar, String str) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzc("ExoPlayerAdapter exception", str);
        }
    }

    public static /* synthetic */ void zzS(zzccr zzccrVar) {
        zzcbe zzcbeVar = zzccrVar.zzg;
        if (zzcbeVar != null) {
            zzcbeVar.zzg();
        }
    }

    private final void zzU() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzQ(true);
        }
    }

    private final void zzV() {
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccq
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzP(this.zza);
            }
        });
        zzn();
        this.zzd.zzb();
        if (this.zzq) {
            zzp();
        }
    }

    private final void zzW(boolean z, @Nullable Integer num) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null && !z) {
            zzcbqVar.zzP(num);
            return;
        }
        if (this.zzj == null || this.zzh == null) {
            return;
        }
        if (z) {
            if (!zzad()) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                zzcbqVar.zzU();
                zzY();
            }
        }
        if (this.zzj.startsWith("cache:")) {
            zzcdl zzcdlVarZzo = this.zzc.zzo(this.zzj);
            if (zzcdlVarZzo instanceof zzcdu) {
                zzcbq zzcbqVarZza = ((zzcdu) zzcdlVarZzo).zza();
                this.zzi = zzcbqVarZza;
                zzcbqVarZza.zzP(num);
                if (!this.zzi.zzV()) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(zzcdlVarZzo instanceof zzcdr)) {
                    String strValueOf = String.valueOf(this.zzj);
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache miss: ".concat(strValueOf));
                    return;
                }
                zzcdr zzcdrVar = (zzcdr) zzcdlVarZzo;
                String strZzF = zzF();
                ByteBuffer byteBufferZzl = zzcdrVar.zzl();
                boolean zZzm = zzcdrVar.zzm();
                String strZzk = zzcdrVar.zzk();
                if (strZzk == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache URL is null.");
                    return;
                } else {
                    zzcbq zzcbqVarZzE = zzE(num);
                    this.zzi = zzcbqVarZzE;
                    zzcbqVarZzE.zzG(new Uri[]{Uri.parse(strZzk)}, strZzF, byteBufferZzl, zZzm);
                }
            }
        } else {
            this.zzi = zzE(num);
            String strZzF2 = zzF();
            Uri[] uriArr = new Uri[this.zzk.length];
            int i5 = 0;
            while (true) {
                String[] strArr = this.zzk;
                if (i5 >= strArr.length) {
                    break;
                }
                uriArr[i5] = Uri.parse(strArr[i5]);
                i5++;
            }
            this.zzi.zzF(uriArr, strZzF2);
        }
        this.zzi.zzL(this);
        zzZ(this.zzh, false);
        if (this.zzi.zzV()) {
            int iZzt = this.zzi.zzt();
            this.zzm = iZzt;
            if (iZzt == 3) {
                zzV();
            }
        }
    }

    private final void zzX() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzQ(false);
        }
    }

    private final void zzY() {
        if (this.zzi != null) {
            zzZ(null, true);
            zzcbq zzcbqVar = this.zzi;
            if (zzcbqVar != null) {
                zzcbqVar.zzL(null);
                this.zzi.zzH();
                this.zzi = null;
            }
            this.zzm = 1;
            this.zzl = false;
            this.zzp = false;
            this.zzq = false;
        }
    }

    private final void zzZ(Surface surface, boolean z) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zzcbqVar.zzS(surface, z);
        } catch (IOException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("", e);
        }
    }

    private final void zzaa() {
        zzab(this.zzr, this.zzs);
    }

    private final void zzab(int i, int i2) {
        float f = i2 > 0 ? i / i2 : 1.0f;
        if (this.zzt != f) {
            this.zzt = f;
            requestLayout();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zzdsc zzdscVar;
        if (this.zzo) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznu)).booleanValue() && (zzdscVar = this.zzf) != null) {
                zzdsb zzdsbVarZza = zzdscVar.zza();
                zzdsbVarZza.zzb("action", "svp_aepv");
                zzdsbVarZza.zzj();
            }
            zzcbx zzcbxVar = new zzcbx(getContext());
            this.zzn = zzcbxVar;
            zzcbxVar.zzd(surfaceTexture, i, i2);
            zzcbx zzcbxVar2 = this.zzn;
            zzcbxVar2.start();
            SurfaceTexture surfaceTextureZzb = zzcbxVar2.zzb();
            if (surfaceTextureZzb != null) {
                surfaceTexture = surfaceTextureZzb;
            } else {
                this.zzn.zze();
                this.zzn = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.zzh = surface;
        if (this.zzi == null) {
            zzW(false, null);
        } else {
            zzZ(surface, true);
            if (!this.zze.zza) {
                zzU();
            }
        }
        if (this.zzr == 0 || this.zzs == 0) {
            zzab(i, i2);
        } else {
            zzaa();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccn
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzL(this.zza);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i, final int i2) {
        zzcbx zzcbxVar = this.zzn;
        if (zzcbxVar != null) {
            zzcbxVar.zzc(i, i2);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcci
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzO(this.zza, i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzd.zzf(this);
        this.zza.zza(surfaceTexture, this.zzg);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i) {
        com.google.android.gms.ads.internal.util.zze.zza("AdExoPlayerView3 window visibility changed to " + i);
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcch
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzH(this.zza, i);
            }
        });
        super.onWindowVisibilityChanged(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzA(int i) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzN(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzB(int i) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzR(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzC(@Nullable String str, @Nullable String[] strArr, @Nullable Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.zzk = new String[]{str};
        } else {
            this.zzk = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.zzj;
        boolean z = this.zze.zzk && str2 != null && !str.equals(str2) && this.zzm == 4;
        this.zzj = str;
        zzW(z, num);
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzD(int i, int i2) {
        this.zzr = i;
        this.zzs = i2;
        zzaa();
    }

    public final zzcbq zzE(@Nullable Integer num) {
        zzcby zzcbyVar = this.zze;
        zzcbz zzcbzVar = this.zzc;
        zzcem zzcemVar = new zzcem(zzcbzVar.getContext(), zzcbyVar, zzcbzVar, num);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("ExoPlayerAdapter initialized.");
        return zzcemVar;
    }

    public final String zzF() {
        zzcbz zzcbzVar = this.zzc;
        return com.google.android.gms.ads.internal.zzv.zzr().zzc(zzcbzVar.getContext(), zzcbzVar.zzm().afmaVersion);
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final long zzf() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            return zzcbqVar.zzx();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final long zzg() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            return zzcbqVar.zzA();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final long zzh() {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            return zzcbqVar.zzB();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzi(final boolean z, final long j) {
        if (this.zzc != null) {
            zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcck
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc.zzv(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzl(String str, Exception exc) {
        final String strZzT = zzT("onLoadException", exc);
        String strConcat = "ExoPlayerAdapter exception: ".concat(strZzT);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "AdExoPlayerView.onException");
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccl
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzQ(this.zza, strZzT);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzm(int i) {
        if (this.zzm != i) {
            this.zzm = i;
            if (i == 3) {
                zzV();
                return;
            }
            if (i != 4) {
                return;
            }
            if (this.zze.zza) {
                zzX();
            }
            this.zzd.zze();
            this.zzb.zzc();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccp
                @Override // java.lang.Runnable
                public final void run() {
                    zzccr.zzK(this.zza);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf, com.google.android.gms.internal.ads.zzccc
    public final void zzn() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccg
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzM(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzs(@Nullable String str) {
        if (str != null) {
            zzC(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzu(float f, float f2) {
        zzcbx zzcbxVar = this.zzn;
        if (zzcbxVar != null) {
            zzcbxVar.zzf(f, f2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzv() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcce
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzS(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzx(int i) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzJ(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzy(int i) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzK(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzz(int i) {
        zzcbq zzcbqVar = this.zzi;
        if (zzcbqVar != null) {
            zzcbqVar.zzM(i);
        }
    }

    public zzccr(Context context, zzcca zzccaVar, zzcbz zzcbzVar, boolean z, boolean z2, zzcby zzcbyVar, @Nullable zzdsc zzdscVar) {
        super(context);
        this.zzm = 1;
        this.zzc = zzcbzVar;
        this.zzd = zzccaVar;
        this.zzo = z;
        this.zze = zzcbyVar;
        zzccaVar.zza(this);
        this.zzf = zzdscVar;
    }

    private static String zzT(String str, Exception exc) {
        return str + "/" + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // com.google.android.gms.internal.ads.zzcbf, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.zzt;
        if (f != 0.0f && this.zzn == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzcbx zzcbxVar = this.zzn;
        if (zzcbxVar != null) {
            zzcbxVar.zzc(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzo();
        zzcbx zzcbxVar = this.zzn;
        if (zzcbxVar != null) {
            zzcbxVar.zze();
            this.zzn = null;
        }
        if (this.zzi != null) {
            zzX();
            Surface surface = this.zzh;
            if (surface != null) {
                surface.release();
            }
            this.zzh = null;
            zzZ(null, true);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccj
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzG(this.zza);
            }
        });
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final int zza() {
        if (zzac()) {
            return (int) this.zzi.zzy();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final int zzc() {
        if (zzac()) {
            return (int) this.zzi.zzz();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcbp
    public final void zzk(String str, Exception exc) {
        final String strZzT = zzT(str, exc);
        String strConcat = "ExoPlayerAdapter error: ".concat(strZzT);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
        this.zzl = true;
        if (this.zze.zza) {
            zzX();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcco
            @Override // java.lang.Runnable
            public final void run() {
                zzccr.zzI(this.zza, strZzT);
            }
        });
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "AdExoPlayerView.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzo() {
        if (zzac()) {
            if (this.zze.zza) {
                zzX();
            }
            this.zzi.zzO(false);
            this.zzd.zze();
            this.zzb.zzc();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccm
                @Override // java.lang.Runnable
                public final void run() {
                    zzccr.zzN(this.zza);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzp() {
        if (zzac()) {
            if (this.zze.zza) {
                zzU();
            }
            this.zzi.zzO(true);
            this.zzd.zzc();
            this.zzb.zzb();
            this.zza.zzb();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccf
                @Override // java.lang.Runnable
                public final void run() {
                    zzccr.zzJ(this.zza);
                }
            });
            return;
        }
        this.zzq = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzq(int i) {
        if (zzac()) {
            this.zzi.zzI(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbf
    public final void zzt() {
        if (zzad()) {
            this.zzi.zzU();
            zzY();
        }
        zzcca zzccaVar = this.zzd;
        zzccaVar.zze();
        this.zzb.zzc();
        zzccaVar.zzd();
    }
}
