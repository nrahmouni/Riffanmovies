package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.safedk.android.internal.partials.AdMobFilesBridge;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcdo extends zzcdl {
    public static final /* synthetic */ int zzd = 0;
    private static final Set zze = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzf = new DecimalFormat("#,###");
    private File zzg;
    private boolean zzh;

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzf() {
        this.zzh = true;
    }

    private final File zza(File file) {
        return new File(zzfqk.zza(zzfqj.zza(), this.zzg, String.valueOf(file.getName()).concat(".done")));
    }

    /* JADX WARN: Code duplicated, block: B:163:0x03d5 */
    /* JADX WARN: Code duplicated, block: B:167:0x03e5 */
    /* JADX WARN: Code duplicated, block: B:168:0x0401 */
    /* JADX WARN: Instruction removed from duplicated block: B:167:0x03e5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:168:0x0401, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcdl
    public final boolean zzt(final String str) {
        int i;
        Throwable e;
        String str2;
        String str3;
        FileOutputStream fileOutputStream;
        int i2;
        int iHttpUrlConnectionGetResponseCode;
        String str4;
        boolean zDelete;
        FileOutputStream fileOutputStream2 = null;
        if (this.zzg == null) {
            zzg(str, null, "noCacheDir", null);
            return false;
        }
        do {
            File file = this.zzg;
            if (file == null) {
                i = 0;
            } else {
                i = 0;
                for (File file2 : file.listFiles()) {
                    if (!file2.getName().endsWith(".done")) {
                        i++;
                    }
                }
            }
            if (i <= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzr)).intValue()) {
                File file3 = new File(zzfqk.zza(zzfqj.zza(), this.zzg, com.google.android.gms.ads.internal.util.client.zzf.zzk(str)));
                File fileZza = zza(file3);
                if (file3.isFile() && fileZza.isFile()) {
                    int length = (int) file3.length();
                    String strValueOf = String.valueOf(str);
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zze("Stream cache hit at ".concat(strValueOf));
                    zzh(str, file3.getAbsolutePath(), length);
                    return true;
                }
                String strValueOf2 = String.valueOf(this.zzg.getAbsolutePath());
                String strValueOf3 = String.valueOf(str);
                Set set = zze;
                String strConcat = strValueOf2.concat(strValueOf3);
                synchronized (set) {
                    if (set.contains(strConcat)) {
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache already in progress at " + str);
                        zzg(str, file3.getAbsolutePath(), "inProgress", null);
                        return false;
                    }
                    set.add(strConcat);
                    String str5 = "error";
                    try {
                        HttpURLConnection httpURLConnectionZzn = zzfqw.zza().zzn(new zzfrh() { // from class: com.google.android.gms.internal.ads.zzcdn
                            public final URLConnection zza() throws IOException {
                                int i5 = zzcdo.zzd;
                                com.google.android.gms.ads.internal.zzv.zzy();
                                int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzP)).intValue();
                                URL url = new URL(str);
                                int i6 = 0;
                                while (true) {
                                    i6++;
                                    if (i6 > 20) {
                                        throw new IOException("Too many redirects (20)");
                                    }
                                    int i7 = zzfqr.zzb;
                                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                                    uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
                                    uRLConnectionOpenConnection.setReadTimeout(iIntValue);
                                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                                        throw new IOException("Invalid protocol.");
                                    }
                                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                    com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                                    zzlVar.zzc(httpURLConnection, null);
                                    httpURLConnection.setInstanceFollowRedirects(false);
                                    int iHttpUrlConnectionGetResponseCode2 = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                                    zzlVar.zze(httpURLConnection, iHttpUrlConnectionGetResponseCode2);
                                    if (iHttpUrlConnectionGetResponseCode2 / 100 != 3) {
                                        return httpURLConnection;
                                    }
                                    String headerField = httpURLConnection.getHeaderField("Location");
                                    if (headerField == null) {
                                        throw new IOException("Missing Location header in redirect");
                                    }
                                    URL url2 = new URL(url, headerField);
                                    String protocol = url2.getProtocol();
                                    if (protocol == null) {
                                        throw new IOException("Protocol is null");
                                    }
                                    if (!protocol.equals("http") && !protocol.equals("https")) {
                                        throw new IOException("Unsupported scheme: ".concat(protocol));
                                    }
                                    String strConcat2 = "Redirecting to ".concat(headerField);
                                    int i8 = com.google.android.gms.ads.internal.util.zze.zza;
                                    com.google.android.gms.ads.internal.util.client.zzo.zze(strConcat2);
                                    AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                    url = url2;
                                }
                            }
                        }, 265, -1);
                        if (!(httpURLConnectionZzn instanceof HttpURLConnection) || (iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionZzn)) < 400) {
                            int contentLength = httpURLConnectionZzn.getContentLength();
                            if (contentLength < 0) {
                                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache aborted, missing content-length header at " + str);
                                zzg(str, file3.getAbsolutePath(), "contentLengthMissing", null);
                                set.remove(strConcat);
                                return false;
                            }
                            DecimalFormat decimalFormat = zzf;
                            String str6 = decimalFormat.format(contentLength);
                            int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzs)).intValue();
                            if (contentLength > iIntValue) {
                                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzj("Content length " + str6 + " exceeds limit at " + str);
                                zzg(str, file3.getAbsolutePath(), "sizeExceeded", "File too big for full file cache. Size: " + str6);
                                set.remove(strConcat);
                                return false;
                            }
                            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zze("Caching " + str6 + " bytes from " + str);
                            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(AdMobNetworkBridge.urlConnectionGetInputStream(httpURLConnectionZzn));
                            FileOutputStream fileOutputStreamFileOutputStreamCtor = AdMobFilesBridge.fileOutputStreamCtor(file3);
                            try {
                                FileChannel channel = fileOutputStreamFileOutputStreamCtor.getChannel();
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                Clock clockZzD = com.google.android.gms.ads.internal.zzv.zzD();
                                long jCurrentTimeMillis = clockZzD.currentTimeMillis();
                                com.google.android.gms.ads.internal.util.zzbx zzbxVar = new com.google.android.gms.ads.internal.util.zzbx(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzO)).longValue());
                                zzbct zzbctVar = zzbdc.zzN;
                                zzbda zzbdaVarZzc = com.google.android.gms.ads.internal.client.zzbd.zzc();
                                long jLongValue = ((Long) zzbdaVarZzc.zzb(zzbctVar)).longValue();
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                int i8 = 0;
                                while (true) {
                                    try {
                                        int i9 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                        try {
                                            try {
                                                if (i9 >= 0) {
                                                    int i10 = i8 + i9;
                                                    try {
                                                        try {
                                                            if (i10 > iIntValue) {
                                                                String str7 = "File too big for full file cache. Size: " + Integer.toString(i10);
                                                                throw new IOException("stream cache file size limit exceeded");
                                                            }
                                                            try {
                                                                byteBufferAllocate.flip();
                                                                while (channel.write(byteBufferAllocate) > 0) {
                                                                }
                                                                byteBufferAllocate.clear();
                                                                if (clockZzD.currentTimeMillis() - jCurrentTimeMillis > 1000 * jLongValue) {
                                                                    String str8 = "Timeout exceeded. Limit: " + Long.toString(jLongValue) + " sec";
                                                                    throw new IOException("stream cache time limit exceeded");
                                                                }
                                                                ByteBuffer byteBuffer = byteBufferAllocate;
                                                                if (this.zzh) {
                                                                    throw new IOException("abort requested");
                                                                }
                                                                if (zzbxVar.zzb()) {
                                                                    i2 = i10;
                                                                    com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdf(this, str, file3.getAbsolutePath(), i2, contentLength, false));
                                                                } else {
                                                                    i2 = i10;
                                                                }
                                                                decimalFormat = decimalFormat;
                                                                byteBufferAllocate = byteBuffer;
                                                                iIntValue = iIntValue;
                                                                zzbxVar = zzbxVar;
                                                                str5 = str5;
                                                                channel = channel;
                                                                i8 = i2;
                                                                readableByteChannelNewChannel = readableByteChannelNewChannel;
                                                                strConcat = strConcat;
                                                                contentLength = contentLength;
                                                            } catch (IOException | RuntimeException e2) {
                                                                e = e2;
                                                                str5 = str5;
                                                                str2 = strConcat;
                                                            }
                                                        } catch (IOException | RuntimeException e3) {
                                                            e = e3;
                                                            fileOutputStream2 = fileOutputStream;
                                                            str2 = strConcat;
                                                        }
                                                    } catch (IOException | RuntimeException e4) {
                                                        e = e4;
                                                        str3 = zzbdaVarZzc;
                                                        fileOutputStream2 = fileOutputStream;
                                                        str2 = strConcat;
                                                    }
                                                } else {
                                                    strConcat = strConcat;
                                                    str5 = str5;
                                                    DecimalFormat decimalFormat2 = decimalFormat;
                                                    fileOutputStream.close();
                                                    if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3)) {
                                                        com.google.android.gms.ads.internal.util.client.zzo.zze("Preloaded " + decimalFormat2.format(i8) + " bytes from " + str);
                                                    }
                                                    file3.setReadable(true, false);
                                                    if (fileZza.isFile()) {
                                                        fileZza.setLastModified(System.currentTimeMillis());
                                                    } else {
                                                        try {
                                                            fileZza.createNewFile();
                                                        } catch (IOException unused) {
                                                        }
                                                    }
                                                    zzh(str, file3.getAbsolutePath(), i8);
                                                    str2 = strConcat;
                                                    try {
                                                        zze.remove(str2);
                                                        return true;
                                                    } catch (IOException e5) {
                                                        e = e5;
                                                    } catch (RuntimeException e6) {
                                                        e = e6;
                                                    }
                                                }
                                            } catch (IOException e7) {
                                                e = e7;
                                                str2 = strConcat;
                                            }
                                        } catch (RuntimeException e8) {
                                            e = e8;
                                            str2 = strConcat;
                                        }
                                    } catch (IOException e9) {
                                        e = e9;
                                        str2 = strConcat;
                                        str5 = str5;
                                    } catch (RuntimeException e10) {
                                        e = e10;
                                        str2 = strConcat;
                                        str5 = str5;
                                    }
                                    fileOutputStream2 = fileOutputStream;
                                    str5 = str5;
                                    str3 = 0;
                                }
                            } catch (IOException | RuntimeException e11) {
                                e = e11;
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                            }
                        } else {
                            str5 = "badUrl";
                            try {
                                String str9 = "HTTP request failed. Code: " + Integer.toString(iHttpUrlConnectionGetResponseCode);
                                try {
                                    throw new IOException("HTTP status code " + iHttpUrlConnectionGetResponseCode + " at " + str);
                                } catch (IOException | RuntimeException e12) {
                                    e = e12;
                                    str4 = str9;
                                    str2 = strConcat;
                                    str3 = str4;
                                    if (e instanceof RuntimeException) {
                                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoStreamFullFileCache.preload");
                                    }
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException | NullPointerException unused2) {
                                    }
                                    if (this.zzh) {
                                        int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Preload aborted for URL \"" + str + "\"");
                                    } else {
                                        int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzk("Preload failed for URL \"" + str + "\"", e);
                                    }
                                    if (file3.exists()) {
                                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                                    }
                                    zzg(str, file3.getAbsolutePath(), str5, str3);
                                    zze.remove(str2);
                                    return false;
                                }
                            } catch (IOException | RuntimeException e13) {
                                e = e13;
                                str4 = null;
                            }
                        }
                    } catch (IOException | RuntimeException e14) {
                        e = e14;
                        str2 = strConcat;
                        str5 = "error";
                        str3 = 0;
                        fileOutputStream2 = null;
                    }
                    if (e instanceof RuntimeException) {
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoStreamFullFileCache.preload");
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException | NullPointerException unused3) {
                    }
                    if (this.zzh) {
                        int i13 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Preload aborted for URL \"" + str + "\"");
                    } else {
                        int i14 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzk("Preload failed for URL \"" + str + "\"", e);
                    }
                    if (file3.exists() && !file3.delete()) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                    }
                    zzg(str, file3.getAbsolutePath(), str5, str3);
                    zze.remove(str2);
                    return false;
                }
            }
            File file4 = this.zzg;
            if (file4 == null) {
                break;
            }
            long j = Long.MAX_VALUE;
            File file5 = null;
            for (File file6 : file4.listFiles()) {
                if (!file6.getName().endsWith(".done")) {
                    long jLastModified = file6.lastModified();
                    if (jLastModified < j) {
                        file5 = file6;
                        j = jLastModified;
                    }
                }
            }
            if (file5 != null) {
                zDelete = file5.delete();
                File fileZza2 = zza(file5);
                if (fileZza2.isFile()) {
                    zDelete &= fileZza2.delete();
                }
            } else {
                zDelete = false;
            }
        } while (zDelete);
        int i15 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to expire stream cache");
        zzg(str, null, "expireFailed", null);
        return false;
    }

    public zzcdo(zzcbz zzcbzVar) {
        super(zzcbzVar);
        File cacheDir = this.zza.getCacheDir();
        if (cacheDir == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(zzfqk.zza(zzfqj.zza(), cacheDir, "admobVideoStreams"));
        this.zzg = file;
        if (!file.isDirectory() && !this.zzg.mkdirs()) {
            String strValueOf = String.valueOf(this.zzg.getAbsolutePath());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not create preload cache directory at ".concat(strValueOf));
            this.zzg = null;
            return;
        }
        if (this.zzg.setReadable(true, false) && this.zzg.setExecutable(true, false)) {
            return;
        }
        String strValueOf2 = String.valueOf(this.zzg.getAbsolutePath());
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not set cache file permissions at ".concat(strValueOf2));
        this.zzg = null;
    }
}
