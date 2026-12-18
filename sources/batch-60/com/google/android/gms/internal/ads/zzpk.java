package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RequiresApi(23)
final class zzpk extends AudioDeviceCallback {
    public final /* synthetic */ zzpo zza;

    public /* synthetic */ zzpk(zzpo zzpoVar, zzpn zzpnVar) {
        this.zza = zzpoVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        zzpo zzpoVar = this.zza;
        zzpoVar.zzj(zzpj.zzc(zzpoVar.zza, zzpoVar.zzh, zzpoVar.zzg));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        zzpo zzpoVar = this.zza;
        zzpp zzppVar = zzpoVar.zzg;
        String str = zzex.zza;
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (Objects.equals(audioDeviceInfo, zzppVar)) {
                zzpoVar.zzg = null;
                break;
            }
        }
        zzpoVar.zzj(zzpj.zzc(zzpoVar.zza, zzpoVar.zzh, zzpoVar.zzg));
    }
}
