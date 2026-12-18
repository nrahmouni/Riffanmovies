package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzgw extends zzgc implements zzhe {
    private final boolean zza;
    private final int zzb;
    private final int zzc;

    @Nullable
    private final String zzd;

    @Nullable
    private final zzhd zze;
    private final zzhd zzf;

    @Nullable
    private zzgo zzg;

    @Nullable
    private HttpURLConnection zzh;

    @Nullable
    private InputStream zzi;
    private boolean zzj;
    private int zzk;
    private long zzl;
    private long zzm;

    public /* synthetic */ zzgw(String str, int i, int i2, boolean z, boolean z2, zzhd zzhdVar, zzfvf zzfvfVar, boolean z3, zzgv zzgvVar) {
        super(true);
        this.zzd = str;
        this.zzb = i;
        this.zzc = i2;
        this.zza = z;
        this.zze = zzhdVar;
        this.zzf = new zzhd();
    }

    private final URL zzl(URL url, @Nullable String str, zzgo zzgoVar) throws zzha {
        if (str == null) {
            throw new zzha("Null location redirect", zzgoVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new zzha("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), zzgoVar, 2001, 1);
            }
            if (this.zza || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new zzha("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", zzgoVar, 2001, 1);
        } catch (MalformedURLException e) {
            throw new zzha(e, zzgoVar, 2001, 1);
        }
    }

    public final int zza(byte[] bArr, int i, int i2) throws zzha {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.zzl;
            if (j != -1) {
                long j2 = j - this.zzm;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            InputStream inputStream = this.zzi;
            String str = zzex.zza;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                return -1;
            }
            this.zzm += (long) i3;
            zzg(i3);
            return i3;
        } catch (IOException e) {
            zzgo zzgoVar = this.zzg;
            String str2 = zzex.zza;
            throw zzha.zza(e, zzgoVar, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzd() throws zzha {
        try {
            InputStream inputStream = this.zzi;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    zzgo zzgoVar = this.zzg;
                    String str = zzex.zza;
                    throw new zzha(e, zzgoVar, 2000, 3);
                }
            }
            this.zzi = null;
            zzm();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
            this.zzh = null;
            this.zzg = null;
        } catch (Throwable th) {
            this.zzi = null;
            zzm();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
            this.zzh = null;
            this.zzg = null;
            throw th;
        }
    }

    private final void zzm() {
        HttpURLConnection httpURLConnection = this.zzh;
        if (httpURLConnection != null) {
            try {
                AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            } catch (Exception e) {
                zzea.zzd("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b6 */
    @Override // com.google.android.gms.internal.ads.zzgj
    public final long zzb(zzgo zzgoVar) throws zzha {
        IOException e;
        int i;
        HttpURLConnection httpURLConnectionZzk;
        byte[] bArrZzb;
        long j;
        this.zzg = zzgoVar;
        this.zzm = 0L;
        this.zzl = 0L;
        zzi(zzgoVar);
        try {
            URL url = new URL(zzgoVar.zza.toString());
            long j2 = zzgoVar.zze;
            long j3 = zzgoVar.zzf;
            boolean zZzb = zzgoVar.zzb(1);
            try {
                if (this.zza) {
                    URL urlZzl = url;
                    i = 0;
                    while (true) {
                        int i2 = i + 1;
                        try {
                            if (i > 20) {
                                i = 1;
                                throw new zzha(new NoRouteToHostException("Too many redirects: " + i2), zzgoVar, 2001, 1);
                            }
                            long j4 = j3;
                            long j5 = j2;
                            URL url2 = urlZzl;
                            HttpURLConnection httpURLConnectionZzk2 = zzk(urlZzl, 1, null, j2, j3, zZzb, false, zzgoVar.zzd);
                            int iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionZzk2);
                            String headerField = httpURLConnectionZzk2.getHeaderField("Location");
                            if (iHttpUrlConnectionGetResponseCode != 300 && iHttpUrlConnectionGetResponseCode != 301 && iHttpUrlConnectionGetResponseCode != 302 && iHttpUrlConnectionGetResponseCode != 303 && iHttpUrlConnectionGetResponseCode != 307 && iHttpUrlConnectionGetResponseCode != 308) {
                                httpURLConnectionZzk = httpURLConnectionZzk2;
                                break;
                            }
                            AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionZzk2);
                            urlZzl = zzl(url2, headerField, zzgoVar);
                            i = i2;
                            j3 = j4;
                            j2 = j5;
                        } catch (IOException e2) {
                            e = e2;
                            zzm();
                            throw zzha.zza(e, zzgoVar, i);
                        }
                    }
                } else {
                    httpURLConnectionZzk = zzk(url, 1, null, j2, j3, zZzb, true, zzgoVar.zzd);
                }
                this.zzh = httpURLConnectionZzk;
                this.zzk = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionZzk);
                String responseMessage = httpURLConnectionZzk.getResponseMessage();
                int i3 = this.zzk;
                if (i3 < 200 || i3 > 299) {
                    Map<String, List<String>> headerFields = httpURLConnectionZzk.getHeaderFields();
                    if (this.zzk == 416) {
                        if (zzgoVar.zze == zzhf.zzb(httpURLConnectionZzk.getHeaderField("Content-Range"))) {
                            this.zzj = true;
                            zzj(zzgoVar);
                            long j6 = zzgoVar.zzf;
                            if (j6 != -1) {
                                return j6;
                            }
                            return 0L;
                        }
                    }
                    InputStream errorStream = httpURLConnectionZzk.getErrorStream();
                    try {
                        bArrZzb = errorStream != null ? zzgav.zzb(errorStream) : zzex.zzb;
                    } catch (IOException unused) {
                        bArrZzb = zzex.zzb;
                    }
                    byte[] bArr = bArrZzb;
                    zzm();
                    throw new zzhc(this.zzk, responseMessage, this.zzk == 416 ? new zzgk(2008) : null, headerFields, zzgoVar, bArr);
                }
                httpURLConnectionZzk.getContentType();
                if (this.zzk == 200) {
                    j = zzgoVar.zze;
                    if (j == 0) {
                        j = 0;
                    }
                } else {
                    j = 0;
                }
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionZzk.getHeaderField("Content-Encoding"));
                if (zEqualsIgnoreCase) {
                    this.zzl = zzgoVar.zzf;
                } else {
                    long j7 = zzgoVar.zzf;
                    if (j7 != -1) {
                        this.zzl = j7;
                    } else {
                        long jZza = zzhf.zza(httpURLConnectionZzk.getHeaderField("Content-Length"), httpURLConnectionZzk.getHeaderField("Content-Range"));
                        this.zzl = jZza != -1 ? jZza - j : -1L;
                    }
                }
                try {
                    this.zzi = AdMobNetworkBridge.urlConnectionGetInputStream(httpURLConnectionZzk);
                    if (zEqualsIgnoreCase) {
                        this.zzi = new GZIPInputStream(this.zzi);
                    }
                    this.zzj = true;
                    zzj(zzgoVar);
                    if (j != 0) {
                        try {
                            byte[] bArr2 = new byte[4096];
                            while (j > 0) {
                                int iMin = (int) Math.min(j, 4096L);
                                InputStream inputStream = this.zzi;
                                String str = zzex.zza;
                                int i4 = inputStream.read(bArr2, 0, iMin);
                                if (Thread.currentThread().isInterrupted()) {
                                    throw new zzha(new InterruptedIOException(), zzgoVar, 2000, 1);
                                }
                                if (i4 == -1) {
                                    throw new zzha(zzgoVar, 2008, 1);
                                }
                                j -= (long) i4;
                                zzg(i4);
                            }
                        } catch (IOException e3) {
                            zzm();
                            if (e3 instanceof zzha) {
                                throw ((zzha) e3);
                            }
                            throw new zzha(e3, zzgoVar, 2000, 1);
                        }
                    }
                    return this.zzl;
                } catch (IOException e4) {
                    zzm();
                    throw new zzha(e4, zzgoVar, 2000, 1);
                }
            } catch (IOException e5) {
                e = e5;
                i = 1;
            }
        } catch (IOException e6) {
            e = e6;
            i = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    @Nullable
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzh;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        zzgo zzgoVar = this.zzg;
        if (zzgoVar != null) {
            return zzgoVar.zza;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgc, com.google.android.gms.internal.ads.zzgj
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzh;
        return httpURLConnection == null ? zzfyi.zzd() : new zzgu(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073 */
    private final HttpURLConnection zzk(URL url, int i, @Nullable byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        StringBuilder sb;
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.zzb);
        httpURLConnection.setReadTimeout(this.zzc);
        HashMap map2 = new HashMap();
        map2.putAll(this.zze.zza());
        map2.putAll(this.zzf.zza());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j == 0) {
            if (j2 == -1) {
                string = null;
            } else {
                j = 0;
                sb = new StringBuilder();
                sb.append("bytes=");
                sb.append(j);
                sb.append("-");
                if (j2 != -1) {
                    sb.append((j + j2) - 1);
                }
                string = sb.toString();
            }
        } else {
            sb = new StringBuilder();
            sb.append("bytes=");
            sb.append(j);
            sb.append("-");
            if (j2 != -1) {
                sb.append((j + j2) - 1);
            }
            string = sb.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.zzd;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        if (true != z) {
            str = "identity";
        } else {
            str = "gzip";
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", str);
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(false);
        int i2 = zzgo.zzh;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }
}
