package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketException;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcdw extends zzgc implements zzhe {
    private static final Pattern zza = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private static final AtomicReference zzb = new AtomicReference();
    private final SSLSocketFactory zzc;
    private final int zzd;
    private final int zze;
    private final String zzf;
    private final zzhd zzg;
    private zzgo zzh;
    private HttpURLConnection zzi;
    private InputStream zzj;
    private boolean zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private int zzq;
    private final Set zzr;

    public zzcdw(String str, zzhj zzhjVar, int i, int i2, int i3) {
        super(true);
        this.zzc = new zzcdv(this);
        this.zzr = new HashSet();
        zzdd.zzc(str);
        this.zzf = str;
        this.zzg = new zzhd();
        this.zzd = i;
        this.zze = i2;
        this.zzq = i3;
        if (zzhjVar != null) {
            zzf(zzhjVar);
        }
    }

    public final void zzd() throws zzha {
        try {
            InputStream inputStream = this.zzj;
            if (inputStream != null) {
                String str = zzex.zza;
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new zzha(e, this.zzh, 2000, 3);
                }
            }
            this.zzj = null;
            zzn();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
            this.zzr.clear();
        } catch (Throwable th) {
            this.zzj = null;
            zzn();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
            this.zzr.clear();
            throw th;
        }
    }

    private final void zzn() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection != null) {
            try {
                AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            } catch (Exception e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unexpected error while disconnecting", e);
            }
            this.zzi = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075 */
    /* JADX WARN: Code duplicated, block: B:31:0x007b */
    /* JADX WARN: Code duplicated, block: B:32:0x007c */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 */
    public final int zza(byte[] bArr, int i, int i2) throws zzha {
        int i3;
        try {
            if (this.zzo != this.zzm) {
                AtomicReference atomicReference = zzb;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j = this.zzo;
                    long j2 = this.zzm;
                    if (j == j2) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int i4 = this.zzj.read(bArr2, 0, (int) Math.min(j2 - j, bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i4 == -1) {
                        throw new EOFException();
                    }
                    this.zzo += (long) i4;
                    zzg(i4);
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.zzn;
            if (j3 != -1) {
                long j4 = j3 - this.zzp;
                if (j4 != 0) {
                    i2 = (int) Math.min(i2, j4);
                    i3 = this.zzj.read(bArr, i, i2);
                    if (i3 == -1) {
                        this.zzp += (long) i3;
                        zzg(i3);
                        return i3;
                    }
                    if (this.zzn == -1) {
                        throw new EOFException();
                    }
                }
            } else {
                i3 = this.zzj.read(bArr, i, i2);
                if (i3 == -1) {
                    this.zzp += (long) i3;
                    zzg(i3);
                    return i3;
                }
                if (this.zzn == -1) {
                    throw new EOFException();
                }
            }
            return -1;
        } catch (IOException e) {
            throw new zzha(e, this.zzh, 2000, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097 */
    /* JADX WARN: Code duplicated, block: B:49:0x0102 */
    public final long zzb(zzgo zzgoVar) throws zzha {
        long j;
        long jMax;
        String string;
        this.zzh = zzgoVar;
        long j2 = 0;
        this.zzp = 0L;
        this.zzo = 0L;
        try {
            URL url = new URL(zzgoVar.zza.toString());
            long j3 = zzgoVar.zze;
            long j4 = zzgoVar.zzf;
            boolean zZzb = zzgoVar.zzb(1);
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i > 20) {
                    throw new NoRouteToHostException("Too many redirects: " + i2);
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.zzc);
                }
                httpURLConnection.setConnectTimeout(this.zzd);
                httpURLConnection.setReadTimeout(this.zze);
                for (Map.Entry entry : this.zzg.zza().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (j3 != j2) {
                    j2 = j3;
                    string = "bytes=" + j2 + "-";
                    if (j4 != -1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        sb.append((j2 + j4) - 1);
                        string = sb.toString();
                    }
                    httpURLConnection.setRequestProperty("Range", string);
                } else if (j4 != -1) {
                    string = "bytes=" + j2 + "-";
                    if (j4 != -1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string);
                        sb2.append((j2 + j4) - 1);
                        string = sb2.toString();
                    }
                    httpURLConnection.setRequestProperty("Range", string);
                }
                httpURLConnection.setRequestProperty("User-Agent", this.zzf);
                if (!zZzb) {
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                }
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                int iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                if (iHttpUrlConnectionGetResponseCode != 300 && iHttpUrlConnectionGetResponseCode != 301 && iHttpUrlConnectionGetResponseCode != 302 && iHttpUrlConnectionGetResponseCode != 303 && iHttpUrlConnectionGetResponseCode != 307 && iHttpUrlConnectionGetResponseCode != 308) {
                    this.zzi = httpURLConnection;
                    try {
                        int iHttpUrlConnectionGetResponseCode2 = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                        this.zzl = iHttpUrlConnectionGetResponseCode2;
                        if (iHttpUrlConnectionGetResponseCode2 < 200 || iHttpUrlConnectionGetResponseCode2 > 299) {
                            Map<String, List<String>> headerFields = this.zzi.getHeaderFields();
                            zzn();
                            zzhc zzhcVar = new zzhc(this.zzl, null, null, headerFields, zzgoVar, zzex.zzb);
                            if (this.zzl != 416) {
                                throw zzhcVar;
                            }
                            zzhcVar.initCause(new zzgk(2008));
                            throw zzhcVar;
                        }
                        if (iHttpUrlConnectionGetResponseCode2 == 200) {
                            j = zzgoVar.zze;
                            if (j == 0) {
                                j = 0;
                            }
                        } else {
                            j = 0;
                        }
                        this.zzm = j;
                        if (zzgoVar.zzb(1)) {
                            this.zzn = zzgoVar.zzf;
                        } else {
                            long j5 = zzgoVar.zzf;
                            if (j5 != -1) {
                                this.zzn = j5;
                            } else {
                                HttpURLConnection httpURLConnection2 = this.zzi;
                                String headerField = httpURLConnection2.getHeaderField("Content-Length");
                                if (TextUtils.isEmpty(headerField)) {
                                    jMax = -1;
                                } else {
                                    try {
                                        jMax = Long.parseLong(headerField);
                                    } catch (NumberFormatException unused) {
                                        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Unexpected Content-Length [" + headerField + "]");
                                        jMax = -1;
                                    }
                                }
                                String headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                                if (!TextUtils.isEmpty(headerField2)) {
                                    Matcher matcher = zza.matcher(headerField2);
                                    if (matcher.find()) {
                                        try {
                                            long j6 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                            if (jMax < 0) {
                                                jMax = j6;
                                            } else if (jMax != j6) {
                                                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzj("Inconsistent headers [" + headerField + "] [" + headerField2 + "]");
                                                jMax = Math.max(jMax, j6);
                                            }
                                        } catch (NumberFormatException unused2) {
                                            int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unexpected Content-Range [" + headerField2 + "]");
                                        }
                                    }
                                }
                                this.zzn = jMax != -1 ? jMax - this.zzm : -1L;
                            }
                        }
                        try {
                            this.zzj = AdMobNetworkBridge.urlConnectionGetInputStream(this.zzi);
                            this.zzk = true;
                            zzj(zzgoVar);
                            return this.zzn;
                        } catch (IOException e) {
                            zzn();
                            throw new zzha(e, zzgoVar, 2000, 1);
                        }
                    } catch (IOException e2) {
                        zzn();
                        throw new zzha("Unable to connect to ".concat(String.valueOf(zzgoVar.zza.toString())), e2, zzgoVar, 2000, 1);
                    }
                }
                String headerField3 = httpURLConnection.getHeaderField("Location");
                AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                if (headerField3 == null) {
                    throw new ProtocolException("Null location redirect");
                }
                URL url2 = new URL(url, headerField3);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                    throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                }
                url = url2;
                i = i2;
                j2 = 0;
            }
        } catch (IOException e3) {
            throw new zzha("Unable to connect to ".concat(String.valueOf(zzgoVar.zza.toString())), e3, zzgoVar, 2000, 1);
        }
    }

    @Nullable
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Nullable
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final void zzm(int i) {
        this.zzq = i;
        for (Socket socket : this.zzr) {
            if (!socket.isClosed()) {
                try {
                    socket.setReceiveBufferSize(this.zzq);
                } catch (SocketException e) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to update receive buffer size.", e);
                }
            }
        }
    }
}
