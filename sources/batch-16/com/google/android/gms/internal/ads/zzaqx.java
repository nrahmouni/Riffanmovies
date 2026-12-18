package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.safedk.android.internal.partials.AdMobFilesBridge;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzaqx implements zzapl {
    private final zzaqw zzc;
    private final Map zza = new LinkedHashMap(16, 0.75f, true);
    private long zzb = 0L;
    private final int zzd = 5242880;

    public zzaqx(zzaqw zzaqwVar, int i) {
        this.zzc = zzaqwVar;
    }

    public static void zzk(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public final synchronized zzapk zza(String str) {
        zzaqu zzaquVar = (zzaqu) this.zza.get(str);
        if (zzaquVar == null) {
            return null;
        }
        File fileZzg = zzg(str);
        try {
            zzaqv zzaqvVar = new zzaqv(new BufferedInputStream(new FileInputStream(fileZzg)), fileZzg.length());
            try {
                String str2 = zzaqu.zza(zzaqvVar).zzb;
                if (!TextUtils.equals(str, str2)) {
                    zzaqn.zza("%s: key=%s, found=%s", fileZzg.getAbsolutePath(), str, str2);
                    zzp(str);
                    zzaqvVar.close();
                    return null;
                }
                byte[] bArrZzm = zzm(zzaqvVar, zzaqvVar.zza());
                zzapk zzapkVar = new zzapk();
                zzapkVar.zza = bArrZzm;
                zzapkVar.zzb = zzaquVar.zzc;
                zzapkVar.zzc = zzaquVar.zzd;
                zzapkVar.zzd = zzaquVar.zze;
                zzapkVar.zze = zzaquVar.zzf;
                zzapkVar.zzf = zzaquVar.zzg;
                List<zzapt> list = zzaquVar.zzh;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (zzapt zzaptVar : list) {
                    treeMap.put(zzaptVar.zza(), zzaptVar.zzb());
                }
                zzapkVar.zzg = treeMap;
                zzapkVar.zzh = Collections.unmodifiableList(list);
                zzaqvVar.close();
                return zzapkVar;
            } catch (Throwable th) {
                zzaqvVar.close();
                throw th;
            }
        } catch (IOException e) {
            zzaqn.zza("%s: %s", fileZzg.getAbsolutePath(), e.toString());
            zzi(str);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public final synchronized void zzb() {
        try {
            File fileZza = this.zzc.zza();
            if (fileZza.exists()) {
                File[] fileArrListFiles = fileZza.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        try {
                            long length = file.length();
                            zzaqv zzaqvVar = new zzaqv(new BufferedInputStream(new FileInputStream(file)), length);
                            try {
                                zzaqu zzaquVarZza = zzaqu.zza(zzaqvVar);
                                zzaquVarZza.zza = length;
                                zzo(zzaquVarZza.zzb, zzaquVarZza);
                                zzaqvVar.close();
                            } catch (Throwable th) {
                                zzaqvVar.close();
                                throw th;
                            }
                        } catch (IOException unused) {
                            file.delete();
                        }
                    }
                }
            } else if (!fileZza.mkdirs()) {
                zzaqn.zzb("Unable to create cache dir %s", fileZza.getAbsolutePath());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public final synchronized void zzc(String str, boolean z) {
        zzapk zzapkVarZza = zza(str);
        if (zzapkVarZza != null) {
            zzapkVarZza.zzf = 0L;
            zzapkVarZza.zze = 0L;
            zzd(str, zzapkVarZza);
        }
    }

    public final synchronized void zzi(String str) {
        boolean zDelete = zzg(str).delete();
        zzp(str);
        if (zDelete) {
            return;
        }
        zzaqn.zza("Could not delete cache entry for key=%s, filename=%s", str, zzq(str));
    }

    public zzaqx(File file, int i) {
        this.zzc = new zzaqt(this, file);
    }

    public static void zzj(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    public static void zzl(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        zzk(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    @VisibleForTesting
    public static byte[] zzm(zzaqv zzaqvVar, long j) throws IOException {
        long jZza = zzaqvVar.zza();
        if (j >= 0 && j <= jZza) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(zzaqvVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + jZza);
    }

    private final void zzo(String str, zzaqu zzaquVar) {
        Map map = this.zza;
        if (map.containsKey(str)) {
            this.zzb += zzaquVar.zza - ((zzaqu) map.get(str)).zza;
        } else {
            this.zzb += zzaquVar.zza;
        }
        map.put(str, zzaquVar);
    }

    private final void zzp(String str) {
        zzaqu zzaquVar = (zzaqu) this.zza.remove(str);
        if (zzaquVar != null) {
            this.zzb -= zzaquVar.zza;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public final synchronized void zzd(String str, zzapk zzapkVar) {
        long j = this.zzb;
        int length = zzapkVar.zza.length;
        long j2 = j + ((long) length);
        int i = this.zzd;
        if (j2 <= i || length <= i * 0.9f) {
            File fileZzg = zzg(str);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(AdMobFilesBridge.fileOutputStreamCtor(fileZzg));
                zzaqu zzaquVar = new zzaqu(str, zzapkVar);
                try {
                    zzj(bufferedOutputStream, 538247942);
                    zzl(bufferedOutputStream, zzaquVar.zzb);
                    String str2 = zzaquVar.zzc;
                    if (str2 == null) {
                        str2 = "";
                    }
                    zzl(bufferedOutputStream, str2);
                    zzk(bufferedOutputStream, zzaquVar.zzd);
                    zzk(bufferedOutputStream, zzaquVar.zze);
                    zzk(bufferedOutputStream, zzaquVar.zzf);
                    zzk(bufferedOutputStream, zzaquVar.zzg);
                    List<zzapt> list = zzaquVar.zzh;
                    if (list != null) {
                        zzj(bufferedOutputStream, list.size());
                        for (zzapt zzaptVar : list) {
                            zzl(bufferedOutputStream, zzaptVar.zza());
                            zzl(bufferedOutputStream, zzaptVar.zzb());
                        }
                    } else {
                        zzj(bufferedOutputStream, 0);
                    }
                    bufferedOutputStream.flush();
                    bufferedOutputStream.write(zzapkVar.zza);
                    bufferedOutputStream.close();
                    zzaquVar.zza = fileZzg.length();
                    zzo(str, zzaquVar);
                    long j3 = this.zzb;
                    int i2 = this.zzd;
                    if (j3 >= i2) {
                        boolean z = zzaqn.zzb;
                        if (z) {
                            zzaqn.zzd("Pruning old cache entries.", new Object[0]);
                        }
                        long j4 = this.zzb;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Iterator it = this.zza.entrySet().iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                j4 = j4;
                                break;
                            }
                            zzaqu zzaquVar2 = (zzaqu) ((Map.Entry) it.next()).getValue();
                            String str3 = zzaquVar2.zzb;
                            if (zzg(str3).delete()) {
                                this.zzb -= zzaquVar2.zza;
                            } else {
                                zzaqn.zza("Could not delete cache entry for key=%s, filename=%s", str3, zzq(str3));
                            }
                            it.remove();
                            i3++;
                            if (this.zzb < i2 * 0.9f) {
                                break;
                            } else {
                                j4 = j4;
                            }
                        }
                        if (z) {
                            zzaqn.zzd("pruned %d files, %d bytes, %d ms", Integer.valueOf(i3), Long.valueOf(this.zzb - j4), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        }
                    }
                } catch (IOException e) {
                    zzaqn.zza("%s", e.toString());
                    bufferedOutputStream.close();
                    zzaqn.zza("Failed to write header for %s", fileZzg.getAbsolutePath());
                    throw new IOException();
                }
            } catch (IOException unused) {
                if (!fileZzg.delete()) {
                    zzaqn.zza("Could not clean up file %s", fileZzg.getAbsolutePath());
                }
                if (!this.zzc.zza().exists()) {
                    zzaqn.zza("Re-initializing cache after external clearing.", new Object[0]);
                    this.zza.clear();
                    this.zzb = 0L;
                    zzb();
                }
            }
        }
    }

    public final File zzg(String str) {
        return new File(this.zzc.zza(), zzq(str));
    }

    public static int zze(InputStream inputStream) throws IOException {
        return (zzn(inputStream) << 24) | zzn(inputStream) | (zzn(inputStream) << 8) | (zzn(inputStream) << 16);
    }

    public static long zzf(InputStream inputStream) throws IOException {
        return (((long) zzn(inputStream)) & 255) | ((((long) zzn(inputStream)) & 255) << 8) | ((((long) zzn(inputStream)) & 255) << 16) | ((((long) zzn(inputStream)) & 255) << 24) | ((((long) zzn(inputStream)) & 255) << 32) | ((((long) zzn(inputStream)) & 255) << 40) | ((((long) zzn(inputStream)) & 255) << 48) | ((((long) zzn(inputStream)) & 255) << 56);
    }

    public static String zzh(zzaqv zzaqvVar) throws IOException {
        return new String(zzm(zzaqvVar, zzf(zzaqvVar)), "UTF-8");
    }

    private static int zzn(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    private static final String zzq(String str) {
        int length = str.length() / 2;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }
}
