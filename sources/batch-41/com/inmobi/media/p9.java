package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p9 implements J2 {
    public static boolean a;

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (config instanceof AdConfig) {
            a = ((AdConfig) config).getSkipNetworkValidationFeatureEnabled();
        }
    }

    static {
        LinkedHashMap linkedHashMap = K2.a;
        a = ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getSkipNetworkValidationFeatureEnabled();
    }

    public static c4 a(ConnectivityManager connectivityManager, boolean z) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
            wh.p.f("p9", "TAG");
            networkCapabilities.toString();
            if (!networkCapabilities.hasCapability(12)) {
                return c4.p;
            }
            if ((a && !z) || networkCapabilities.hasCapability(16)) {
                return null;
            }
            AdConfig.CustomNetworkValidation customNetworkValidation = m3.a;
            wh.p.g(activeNetwork, "network");
            AdConfig.CustomNetworkValidation customNetworkValidation2 = m3.a;
            if (!(customNetworkValidation2 != null ? customNetworkValidation2.getEnabled() : false)) {
                return c4.p;
            }
            m3.a(activeNetwork);
            if (m3.c) {
                return null;
            }
            return c4.t;
        }
        return c4.p;
    }

    public static c4 a(boolean z) {
        c4 c4VarA;
        Context contextD = Kb.d();
        if (contextD != null) {
            try {
                Object systemService = contextD.getSystemService("connectivity");
                wh.p.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                c4VarA = a((ConnectivityManager) systemService, z);
            } catch (Exception unused) {
                wh.p.f("p9", "TAG");
                c4VarA = c4.r;
            }
            if (c4VarA != null) {
                return c4VarA;
            }
            Context contextD2 = Kb.d();
            boolean zIsDeviceIdleMode = false;
            if (contextD2 != null) {
                try {
                    Object systemService2 = contextD2.getSystemService("power");
                    PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                    if (powerManager != null) {
                        zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
                    }
                } catch (Exception unused2) {
                    wh.p.f("p9", "TAG");
                }
            }
            if (zIsDeviceIdleMode) {
                return c4.o;
            }
            return null;
        }
        return c4.n;
    }

    public static String a(String str, Map map) {
        String strEncode;
        String strEncode2;
        wh.p.g(str, "delimiter");
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (sb.length() > 0) {
                    sb.append(str);
                }
                wh.v vVar = wh.v.a;
                Locale locale = Locale.US;
                try {
                    strEncode = URLEncoder.encode(str2, "UTF-8");
                    wh.p.f(strEncode, "encode(...)");
                } catch (UnsupportedEncodingException unused) {
                    strEncode = "";
                }
                try {
                    strEncode2 = URLEncoder.encode(str3, "UTF-8");
                    wh.p.f(strEncode2, "encode(...)");
                } catch (UnsupportedEncodingException unused2) {
                    strEncode2 = "";
                }
                String str4 = String.format(locale, "%s=%s", Arrays.copyOf(new Object[]{strEncode, strEncode2}, 2));
                wh.p.f(str4, "format(locale, format, *args)");
                sb.append(str4);
            }
        }
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public static void a(HashMap map) {
        if (map != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    String str = (String) entry.getValue();
                    int length = str.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    if (str.subSequence(i, length + 1).toString().length() > 0 && entry.getKey() != null) {
                        String str2 = (String) entry.getKey();
                        int length2 = str2.length() - 1;
                        int i2 = 0;
                        boolean z3 = false;
                        while (i2 <= length2) {
                            boolean z4 = wh.p.i(str2.charAt(!z3 ? i2 : length2), 32) <= 0;
                            if (z3) {
                                if (!z4) {
                                    break;
                                } else {
                                    length2--;
                                }
                            } else if (z4) {
                                i2++;
                            } else {
                                z3 = true;
                            }
                        }
                        if (str2.subSequence(i2, length2 + 1).toString().length() > 0) {
                            String str3 = (String) entry.getKey();
                            int length3 = str3.length() - 1;
                            int i3 = 0;
                            boolean z5 = false;
                            while (i3 <= length3) {
                                boolean z6 = wh.p.i(str3.charAt(!z5 ? i3 : length3), 32) <= 0;
                                if (z5) {
                                    if (!z6) {
                                        break;
                                    } else {
                                        length3--;
                                    }
                                } else if (z6) {
                                    i3++;
                                } else {
                                    z5 = true;
                                }
                            }
                            String strA = i7.a(length3, 1, str3, i3);
                            String str4 = (String) entry.getValue();
                            int length4 = str4.length() - 1;
                            int i4 = 0;
                            boolean z7 = false;
                            while (i4 <= length4) {
                                boolean z8 = wh.p.i(str4.charAt(!z7 ? i4 : length4), 32) <= 0;
                                if (z7) {
                                    if (!z8) {
                                        break;
                                    } else {
                                        length4--;
                                    }
                                } else if (z8) {
                                    i4++;
                                } else {
                                    z7 = true;
                                }
                            }
                            map2.put(strA, i7.a(length4, 1, str4, i4));
                        }
                    }
                }
            }
            map.clear();
            map.putAll(map2);
        }
    }

    public static HashMap a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    wh.p.d(next);
                    String string = jSONObject.getString(next);
                    wh.p.f(string, "getString(...)");
                    map.put(next, string);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    public static String a(String str, HashMap map) {
        wh.p.g(str, "url");
        if (map == null || map.isEmpty()) {
            return str;
        }
        String strK = str;
        for (Map.Entry entry : map.entrySet()) {
            strK = fi.y.K(strK, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
        }
        return strK;
    }

    public static byte[] a(byte[] bArr) throws Throwable {
        Throwable th;
        IOException e;
        GZIPInputStream gZIPInputStream;
        wh.p.g(bArr, "compressedData");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream2 = null;
        try {
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    bArr = a((InputStream) gZIPInputStream);
                } catch (IOException e2) {
                    e = e2;
                    gZIPInputStream2 = gZIPInputStream;
                    I6.a((byte) 2, "p9", "Failed to decompress response", e);
                    gZIPInputStream = gZIPInputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    gZIPInputStream2 = gZIPInputStream;
                    a((Closeable) byteArrayInputStream);
                    a((Closeable) gZIPInputStream2);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
            a((Closeable) byteArrayInputStream);
            a((Closeable) gZIPInputStream);
            return bArr;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static byte[] a(InputStream inputStream) {
        wh.p.g(inputStream, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                ih.s sVar = ih.s.a;
                if (-1 != i) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    wh.p.d(byteArray);
                    a(byteArrayOutputStream);
                    return byteArray;
                }
            } catch (Throwable th) {
                a(byteArrayOutputStream);
                throw th;
            }
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        try {
            a((Closeable) (httpURLConnection != null ? InMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection) : null));
            a((Closeable) (httpURLConnection != null ? httpURLConnection.getErrorStream() : null));
            if (httpURLConnection != null) {
                InMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            }
        } catch (Error | Exception unused) {
        }
    }

    public static final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException | Error | Exception unused) {
            }
        }
    }
}
