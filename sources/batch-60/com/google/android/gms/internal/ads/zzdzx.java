package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.IOUtils;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdzx implements zzffw {
    public final Context zza;
    public final String zzb;

    public zzdzx(Context context, String str, zzbvw zzbvwVar, int i) {
        this.zza = context;
        this.zzb = str;
    }

    /* JADX INFO: renamed from: zzb, reason: from bridge method before code generation */
    public final zzdzw zza(zzdzv zzdzvVar) throws zzdwe {
        return zzc(zzdzvVar.zza, zzdzvVar.zzb, zzdzvVar.zzc, zzdzvVar.zzd, zzdzvVar.zze, com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime());
    }

    public final zzdzw zzc(String str, int i, Map map, byte[] bArr, String str2, long j) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        zzdwe e;
        URL url;
        Throwable th2;
        Throwable th3;
        try {
            zzdzw zzdzwVar = new zzdzw();
            String str3 = this.zzb;
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("SDK version: " + str3);
            com.google.android.gms.ads.internal.util.client.zzo.zze("AdRequestServiceImpl: Sending request: " + str);
            URL url2 = new URL(str);
            HashMap map2 = new HashMap();
            int i3 = 0;
            while (true) {
                try {
                    int i4 = zzfqr.zzb;
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) url2.openConnection();
                    try {
                        httpURLConnection = httpURLConnection2;
                        try {
                            com.google.android.gms.ads.internal.zzv.zzr().zzg(this.zza, str3, false, httpURLConnection2, false, i);
                            for (Map.Entry entry : map.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                httpURLConnection.setRequestProperty("Content-Type", str2);
                            }
                            Closeable closeable = null;
                            com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                            try {
                                zzlVar.zzc(httpURLConnection, bArr);
                            } catch (Throwable th4) {
                                com.google.android.gms.ads.internal.util.client.zzo.zzh("Network request logging failed.", th4);
                                com.google.android.gms.ads.internal.zzv.zzp().zzv(th4, "HttpRequestFunction.logAdRequest");
                            }
                            int length = bArr.length;
                            if (length > 0) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setFixedLengthStreamingMode(length);
                                try {
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(AdMobNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
                                    try {
                                        bufferedOutputStream.write(bArr);
                                        IOUtils.closeQuietly(bufferedOutputStream);
                                    } catch (Throwable th5) {
                                        th3 = th5;
                                        closeable = bufferedOutputStream;
                                        IOUtils.closeQuietly(closeable);
                                        throw th3;
                                    }
                                } catch (Throwable th6) {
                                    th3 = th6;
                                }
                            }
                            int iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                            for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                                String key = entry2.getKey();
                                List<String> value = entry2.getValue();
                                if (map2.containsKey(key)) {
                                    ((List) map2.get(key)).addAll(value);
                                } else {
                                    map2.put(key, new ArrayList(value));
                                }
                            }
                            zzlVar.zze(httpURLConnection, iHttpUrlConnectionGetResponseCode);
                            zzdzwVar.zza = iHttpUrlConnectionGetResponseCode;
                            zzdzwVar.zzb = map2;
                            zzdzwVar.zzc = "";
                            if (iHttpUrlConnectionGetResponseCode >= 200 && iHttpUrlConnectionGetResponseCode < 300) {
                                try {
                                    InputStreamReader inputStreamReader = new InputStreamReader(AdMobNetworkBridge.urlConnectionGetInputStream(httpURLConnection));
                                    try {
                                        com.google.android.gms.ads.internal.zzv.zzr();
                                        StringBuilder sb = new StringBuilder(8192);
                                        char[] cArr = new char[2048];
                                        while (true) {
                                            int i5 = inputStreamReader.read(cArr);
                                            if (i5 == -1) {
                                                break;
                                            }
                                            sb.append(cArr, 0, i5);
                                        }
                                        String string = sb.toString();
                                        IOUtils.closeQuietly(inputStreamReader);
                                        zzlVar.zzg(string);
                                        zzdzwVar.zzc = string;
                                        if (TextUtils.isEmpty(string)) {
                                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfK)).booleanValue()) {
                                                throw new zzdwe(3);
                                            }
                                        }
                                        zzdzwVar.zzd = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - j;
                                        break;
                                    } catch (Throwable th7) {
                                        th2 = th7;
                                        closeable = inputStreamReader;
                                        IOUtils.closeQuietly(closeable);
                                        throw th2;
                                    }
                                } catch (Throwable th8) {
                                    th2 = th8;
                                }
                            } else {
                                if (iHttpUrlConnectionGetResponseCode < 300 || iHttpUrlConnectionGetResponseCode >= 400) {
                                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Received error HTTP response code: " + iHttpUrlConnectionGetResponseCode);
                                    throw new zzdwe(1, "Received error HTTP response code: " + iHttpUrlConnectionGetResponseCode);
                                }
                                String headerField = httpURLConnection.getHeaderField("Location");
                                if (TextUtils.isEmpty(headerField)) {
                                    com.google.android.gms.ads.internal.util.client.zzo.zzj("No location header to follow redirect.");
                                    throw new zzdwe(1, "No location header to follow redirect");
                                }
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhZ)).booleanValue()) {
                                    try {
                                        url = new URI(headerField).toURL();
                                    } catch (URISyntaxException e2) {
                                        throw new zzdwe(1, e2.getMessage(), e2);
                                    }
                                } else {
                                    url = new URL(headerField);
                                }
                                int i6 = i3 + 1;
                                if (i6 > ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzft)).intValue()) {
                                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Too many redirects.");
                                    throw new zzdwe(1, "Too many redirects");
                                }
                                AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                url2 = url;
                                i3 = i6;
                            }
                        } catch (zzdwe e3) {
                            e = e3;
                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziA)).booleanValue()) {
                                throw e;
                            }
                            zzdzwVar.zzd = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - j;
                        }
                    } catch (zzdwe e4) {
                        e = e4;
                        httpURLConnection = httpURLConnection2;
                    } catch (Throwable th9) {
                        th = th9;
                        httpURLConnection = httpURLConnection2;
                        AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        throw th;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            }
            AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            return zzdzwVar;
        } catch (IOException e5) {
            String strValueOf = String.valueOf(e5.getMessage());
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            String strConcat = "Error while connecting to ad server: ".concat(strValueOf);
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
            throw new zzdwe(1, strConcat, e5);
        }
    }
}
