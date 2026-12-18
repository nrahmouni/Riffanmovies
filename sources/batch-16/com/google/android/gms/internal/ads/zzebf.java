package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzebf {
    private final zzbca zza;
    private final Context zzb;
    private final zzeak zzc;
    private final VersionInfoParcel zzd;

    public zzebf(Context context, VersionInfoParcel versionInfoParcel, zzbca zzbcaVar, zzeak zzeakVar) {
        this.zzb = context;
        this.zzd = versionInfoParcel;
        this.zza = zzbcaVar;
        this.zzc = zzeakVar;
    }

    public static /* synthetic */ Void zza(zzebf zzebfVar, boolean z, SQLiteDatabase sQLiteDatabase) {
        if (z) {
            zzebfVar.zzb.deleteDatabase("OfflineUpload.db");
        } else {
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(zzbch.zzaf.zza.zzx(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
                } catch (zzgzk e) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to deserialize proto from offline signals database:");
                    com.google.android.gms.ads.internal.util.client.zzo.zzg(e.getMessage());
                }
            }
            cursorQuery.close();
            Context context = zzebfVar.zzb;
            zzbch.zzaf.zzc zzcVarZzi = zzbch.zzaf.zzi();
            zzcVarZzi.zzv(context.getPackageName());
            zzcVarZzi.zzy(Build.MODEL);
            zzcVarZzi.zzA(zzeaz.zza(sQLiteDatabase, 0));
            zzcVarZzi.zzh(arrayList);
            zzcVarZzi.zzE(zzeaz.zza(sQLiteDatabase, 1));
            zzcVarZzi.zzx(zzeaz.zza(sQLiteDatabase, 3));
            zzcVarZzi.zzF(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
            zzcVarZzi.zzB(zzeaz.zzb(sQLiteDatabase, 2));
            final zzbch.zzaf zzafVar = (zzbch.zzaf) zzcVarZzi.zzbn();
            int size = arrayList.size();
            long jZze = 0;
            for (int i2 = 0; i2 < size; i2++) {
                zzbch.zzaf.zza zzaVar = (zzbch.zzaf.zza) arrayList.get(i2);
                if (zzaVar.zzk() == zzbch$zzq.ENUM_TRUE && zzaVar.zze() > jZze) {
                    jZze = zzaVar.zze();
                }
            }
            if (jZze != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, Long.valueOf(jZze));
                sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
            }
            zzbca zzbcaVar = zzebfVar.zza;
            zzbcaVar.zzb(new zzbbz() { // from class: com.google.android.gms.internal.ads.zzebd
                public final void zza(zzbch.zzt.zza zzaVar2) {
                    zzaVar2.zzW(zzafVar);
                }
            });
            VersionInfoParcel versionInfoParcel = zzebfVar.zzd;
            zzbch.zzar.zza zzaVarZzd = zzbch.zzar.zzd();
            zzaVarZzd.zzg(versionInfoParcel.buddyApkVersion);
            zzaVarZzd.zzi(versionInfoParcel.clientJarVersion);
            zzaVarZzd.zzh(true == versionInfoParcel.isClientJar ? 0 : 2);
            final zzbch.zzar zzarVar = (zzbch.zzar) zzaVarZzd.zzbn();
            zzbcaVar.zzb(new zzbbz() { // from class: com.google.android.gms.internal.ads.zzebe
                public final void zza(zzbch.zzt.zza zzaVar2) {
                    zzbch.zzm.zza zzaVar3 = (zzbch.zzm.zza) zzaVar2.zzg().zzbc();
                    zzaVar3.zzw(zzarVar);
                    zzaVar2.zzK(zzaVar3);
                }
            });
            zzbcaVar.zzc(10004);
            zzeaz.zze(sQLiteDatabase);
        }
        return null;
    }

    public final void zzb(final boolean z) {
        try {
            this.zzc.zza(new zzffw() { // from class: com.google.android.gms.internal.ads.zzebc
                public final Object zza(Object obj) {
                    zzebf.zza(this.zza, z, (SQLiteDatabase) obj);
                    return null;
                }
            });
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error in offline signals database startup: ".concat(strValueOf));
        }
    }
}
