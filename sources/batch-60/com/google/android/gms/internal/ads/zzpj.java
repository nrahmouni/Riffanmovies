package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzpj {

    @VisibleForTesting
    public static final zzfyi zzb;
    private final SparseArray zzd = new SparseArray();
    private final int zze;
    public static final zzpj zza = new zzpj(zzfyf.zzo(zzpi.zza));

    @SuppressLint({"InlinedApi"})
    private static final zzfyf zzc = zzfyf.zzq(2, 5, 6);

    /* JADX WARN: Code duplicated, block: B:22:0x0047 */
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzpj)) {
            return false;
        }
        zzpj zzpjVar = (zzpj) obj;
        SparseArray sparseArray = this.zzd;
        SparseArray sparseArray2 = zzpjVar.zzd;
        String str = zzex.zza;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i = 0; i < size; i++) {
                    if (Objects.equals(sparseArray.valueAt(i), sparseArray2.get(sparseArray.keyAt(i)))) {
                    }
                }
                if (this.zze == zzpjVar.zze) {
                    return true;
                }
            }
        } else if (i.a(sparseArray, sparseArray2)) {
            if (this.zze == zzpjVar.zze) {
                return true;
            }
        }
        return false;
    }

    static {
        zzfyh zzfyhVar = new zzfyh();
        zzfyhVar.zza(5, 6);
        zzfyhVar.zza(17, 6);
        zzfyhVar.zza(7, 6);
        zzfyhVar.zza(30, 10);
        zzfyhVar.zza(18, 6);
        zzfyhVar.zza(6, 8);
        zzfyhVar.zza(8, 8);
        zzfyhVar.zza(14, 8);
        zzb = zzfyhVar.zzc();
    }

    @SuppressLint({"UnprotectedReceiver"})
    public static zzpj zzc(Context context, zze zzeVar, @Nullable zzpp zzppVar) {
        return zzd(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzeVar, zzppVar);
    }

    private static zzfyf zze(@Nullable int[] iArr, int i) {
        int i2 = zzfyf.zzd;
        zzfyc zzfycVar = new zzfyc();
        for (int i3 : iArr) {
            zzfycVar.zzf(new zzpi(i3, i));
        }
        return zzfycVar.zzi();
    }

    private static boolean zzf() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    public final int hashCode() {
        int iA;
        String str = zzex.zza;
        int i = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.zzd;
        if (i >= 31) {
            iA = j.a(sparseArray);
        } else {
            int iKeyAt = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
            }
            iA = iKeyAt;
        }
        return this.zze + (iA * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.zze + ", audioProfiles=" + this.zzd.toString() + "]";
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e */
    /* JADX WARN: Code duplicated, block: B:14:0x0036 */
    /* JADX WARN: Code duplicated, block: B:15:0x0038 */
    /* JADX WARN: Code duplicated, block: B:16:0x003a */
    /* JADX WARN: Code duplicated, block: B:18:0x003e */
    /* JADX WARN: Code duplicated, block: B:52:0x0099 */
    @Nullable
    public final Pair zzb(zzz zzzVar, zze zzeVar) {
        String str = zzzVar.zzo;
        str.getClass();
        int iZza = zzay.zza(str, zzzVar.zzk);
        if (!zzb.containsKey(Integer.valueOf(iZza))) {
            return null;
        }
        int i = 6;
        if (iZza != 18) {
            if (iZza != 8) {
                if (iZza == 30 && !zzex.zzH(this.zzd, 30)) {
                    iZza = 7;
                }
            } else if (zzex.zzH(this.zzd, 8)) {
                iZza = 8;
                if (iZza == 30) {
                    iZza = 7;
                }
            } else {
                iZza = 7;
            }
        } else if (zzex.zzH(this.zzd, 18)) {
            iZza = 18;
            if (iZza != 8) {
                if (iZza == 30) {
                    iZza = 7;
                }
            } else if (zzex.zzH(this.zzd, 8)) {
                iZza = 8;
                if (iZza == 30) {
                    iZza = 7;
                }
            } else {
                iZza = 7;
            }
        } else {
            iZza = 6;
        }
        SparseArray sparseArray = this.zzd;
        if (!zzex.zzH(sparseArray, iZza)) {
            return null;
        }
        zzpi zzpiVar = (zzpi) sparseArray.get(iZza);
        zzpiVar.getClass();
        int iZza2 = zzzVar.zzG;
        if (iZza2 == -1 || iZza == 18) {
            int i2 = zzzVar.zzH;
            if (i2 == -1) {
                i2 = 48000;
            }
            iZza2 = zzpiVar.zza(i2, zzeVar);
        } else if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!zzpiVar.zzb(iZza2)) {
                return null;
            }
        } else if (iZza2 > 10) {
            return null;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 28) {
            i = iZza2;
        } else if (iZza2 == 7) {
            i = 8;
        } else if (iZza2 != 3 && iZza2 != 4 && iZza2 != 5) {
            i = iZza2;
        }
        if (i3 <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        int iZzi = zzex.zzi(i);
        if (iZzi != 0) {
            return Pair.create(Integer.valueOf(iZza), Integer.valueOf(iZzi));
        }
        return null;
    }

    private zzpj(List list) {
        for (int i = 0; i < list.size(); i++) {
            zzpi zzpiVar = (zzpi) list.get(i);
            this.zzd.put(zzpiVar.zzb, zzpiVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.zzd.size(); i2++) {
            iMax = Math.max(iMax, ((zzpi) this.zzd.valueAt(i2)).zzc);
        }
        this.zze = iMax;
    }

    @Nullable
    public static Uri zza() {
        if (zzf()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    @SuppressLint({"InlinedApi"})
    public static zzpj zzd(Context context, @Nullable Intent intent, zze zzeVar, @Nullable zzpp zzppVar) {
        AudioDeviceInfo[] devices;
        boolean z;
        AudioManager audioManagerZzc = zzcj.zzc(context);
        zzpp zzppVar2 = null;
        if (zzppVar == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    List<AudioDeviceInfo> audioDevicesForAttributes = audioManagerZzc.getAudioDevicesForAttributes(zzeVar.zza().zza);
                    if (!audioDevicesForAttributes.isEmpty()) {
                        zzppVar2 = new zzpp(audioDevicesForAttributes.get(0));
                    }
                } catch (RuntimeException unused) {
                }
            }
            zzppVar = zzppVar2;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && (zzex.zzN(context) || zzex.zzJ(context))) {
            List<AudioProfile> directProfilesForAttributes = audioManagerZzc.getDirectProfilesForAttributes(zzeVar.zza().zza);
            HashMap map = new HashMap();
            map.put(2, new HashSet(zzgbi.zzh(new int[]{12})));
            for (int i2 = 0; i2 < directProfilesForAttributes.size(); i2++) {
                AudioProfile audioProfile = directProfilesForAttributes.get(i2);
                if (audioProfile.getEncapsulationType() != 1) {
                    int format = audioProfile.getFormat();
                    if (zzex.zzK(format) || zzb.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(zzgbi.zzh(audioProfile.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(zzgbi.zzh(audioProfile.getChannelMasks())));
                        }
                    }
                }
            }
            int i3 = zzfyf.zzd;
            zzfyc zzfycVar = new zzfyc();
            for (Map.Entry entry : map.entrySet()) {
                zzfycVar.zzf(new zzpi(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new zzpj(zzfycVar.zzi());
        }
        if (zzppVar == null) {
            devices = audioManagerZzc.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[]{zzppVar.zza};
        }
        zzfyj zzfyjVar = new zzfyj();
        zzfyjVar.zzg(new Integer[]{8, 7});
        if (i >= 31) {
            zzfyjVar.zzg(new Integer[]{26, 27});
        }
        if (i >= 33) {
            zzfyjVar.zzf(30);
        }
        zzfyk zzfykVarZzi = zzfyjVar.zzi();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (zzfykVarZzi.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return zza;
            }
        }
        zzfyj zzfyjVar2 = new zzfyj();
        zzfyjVar2.zzf(2);
        if (Build.VERSION.SDK_INT >= 29 && (zzex.zzN(context) || zzex.zzJ(context))) {
            int i4 = zzfyf.zzd;
            zzfyc zzfycVar2 = new zzfyc();
            zzgal zzgalVarZze = zzb.zzi().zze();
            while (zzgalVarZze.hasNext()) {
                int iIntValue = ((Integer) zzgalVarZze.next()).intValue();
                if (Build.VERSION.SDK_INT >= zzex.zzh(iIntValue) && h.a(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), zzeVar.zza().zza)) {
                    zzfycVar2.zzf(Integer.valueOf(iIntValue));
                }
            }
            zzfycVar2.zzf(2);
            zzfyjVar2.zzh(zzfycVar2.zzi());
            return new zzpj(zze(zzgbi.zzi(zzfyjVar2.zzi()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        if (Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((z || zzf()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zzfyjVar2.zzh(zzc);
        }
        if (intent != null && !z && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 1) {
            int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
            if (intArrayExtra != null) {
                zzfyjVar2.zzh(zzgbi.zzh(intArrayExtra));
            }
            return new zzpj(zze(zzgbi.zzi(zzfyjVar2.zzi()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
        }
        return new zzpj(zze(zzgbi.zzi(zzfyjVar2.zzi()), 10));
    }
}
