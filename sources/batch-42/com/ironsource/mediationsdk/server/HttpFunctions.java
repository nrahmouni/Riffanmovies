package com.ironsource.mediationsdk.server;

import android.text.TextUtils;
import com.ironsource.bf;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.n9;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Deprecated
public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";
    private static final int a = 15000;
    private static final String b = "GET";
    private static final String c = "POST";
    private static final String d = "UTF-8";
    private static final String e = "Bad Request - 400";
    private static final ExecutorService f = Executors.newSingleThreadExecutor();

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ bf c;

        public a(String str, String str2, bf bfVar) {
            this.a = str;
            this.b = str2;
            this.c = bfVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Throwable th;
            HttpURLConnection httpURLConnectionB;
            OutputStream outputStreamUrlConnectionGetOutputStream;
            Exception e;
            try {
                try {
                    httpURLConnectionB = HttpFunctions.b(this.a);
                    try {
                        outputStreamUrlConnectionGetOutputStream = IronSourceNetworkBridge.urlConnectionGetOutputStream(httpURLConnectionB);
                        try {
                            HttpFunctions.b(this.b, outputStreamUrlConnectionGetOutputStream);
                            int iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionB);
                            boolean z = iHttpUrlConnectionGetResponseCode == 200;
                            if (!z) {
                                IronLog.INTERNAL.error("invalid response code " + iHttpUrlConnectionGetResponseCode + " sending request");
                            }
                            this.c.a(z);
                        } catch (Exception e2) {
                            e = e2;
                            n9.d().a(e);
                            IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                            this.c.a(false);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        outputStreamUrlConnectionGetOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        outputStreamUrlConnectionGetOutputStream = null;
                        HttpFunctions.b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e = e4;
                httpURLConnectionB = null;
                outputStreamUrlConnectionGetOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnectionB = null;
                outputStreamUrlConnectionGetOutputStream = null;
            }
            HttpFunctions.b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, null);
        }
    }

    private static String a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpURLConnection b(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(a);
        httpURLConnection.setConnectTimeout(a);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(OutputStream outputStream, HttpURLConnection httpURLConnection, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error("exception while closing output stream " + e2.getMessage());
            }
        }
        if (httpURLConnection != null) {
            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e3) {
                n9.d().a(e3);
                IronLog.INTERNAL.error("exception while closing reader " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, d));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    public static String getStringFromURL(String str) throws Exception {
        return getStringFromURL(str, null);
    }

    public static String getStringFromURL(String str, p.c cVar) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        Exception e2;
        Exception e3;
        BufferedReader bufferedReader2;
        Throwable th2;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(a);
                httpURLConnection.setConnectTimeout(a);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                if (IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection) == 400) {
                    if (cVar != null) {
                        cVar.a(e);
                    }
                    b(null, httpURLConnection, null);
                    return null;
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection)));
                try {
                    String strA = a(bufferedReader2);
                    b(null, httpURLConnection, bufferedReader2);
                    return strA;
                } catch (Exception e4) {
                    e3 = e4;
                    try {
                        n9.d().a(e3);
                        b(null, httpURLConnection, bufferedReader2);
                        return null;
                    } catch (Throwable th3) {
                        bufferedReader = bufferedReader2;
                        th = th3;
                        BufferedReader bufferedReader3 = bufferedReader;
                        th2 = th;
                        bufferedReader2 = bufferedReader3;
                        b(null, httpURLConnection, bufferedReader2);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    b(null, httpURLConnection, bufferedReader2);
                    throw th2;
                }
            } catch (Exception e5) {
                e2 = e5;
                e3 = e2;
                bufferedReader2 = null;
                try {
                    n9.d().a(e3);
                    b(null, httpURLConnection, bufferedReader2);
                    return null;
                } catch (Throwable th5) {
                    bufferedReader = bufferedReader2;
                    th = th5;
                    BufferedReader bufferedReader4 = bufferedReader;
                    th2 = th;
                    bufferedReader2 = bufferedReader4;
                    b(null, httpURLConnection, bufferedReader2);
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
                BufferedReader bufferedReader5 = bufferedReader;
                th2 = th;
                bufferedReader2 = bufferedReader5;
                b(null, httpURLConnection, bufferedReader2);
                throw th2;
            }
        } catch (Exception e6) {
            e2 = e6;
            httpURLConnection = null;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            bufferedReader = null;
        }
    }

    public static String sendPostRequest(String str, String str2, p.c cVar) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        OutputStream outputStreamUrlConnectionGetOutputStream;
        Exception e2;
        HttpURLConnection httpURLConnectionB;
        Exception e3;
        BufferedReader bufferedReader2;
        Throwable th2;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionB = b(str);
            try {
                httpURLConnectionB.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                outputStreamUrlConnectionGetOutputStream = IronSourceNetworkBridge.urlConnectionGetOutputStream(httpURLConnectionB);
                try {
                    b(str2, outputStreamUrlConnectionGetOutputStream);
                    int iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionB);
                    if (!(iHttpUrlConnectionGetResponseCode == 200)) {
                        if (iHttpUrlConnectionGetResponseCode == 400 && cVar != null) {
                            cVar.a(e);
                        }
                        b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, null);
                        return null;
                    }
                    bufferedReader2 = new BufferedReader(new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnectionB)));
                    try {
                        String strA = a(bufferedReader2);
                        b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                        return strA;
                    } catch (Exception e4) {
                        e3 = e4;
                        try {
                            n9.d().a(e3);
                            IronLog.INTERNAL.error("exception while sending request " + e3.getMessage());
                            b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                            return null;
                        } catch (Throwable th3) {
                            httpURLConnection = httpURLConnectionB;
                            bufferedReader = bufferedReader2;
                            th = th3;
                            th2 = th;
                            bufferedReader2 = bufferedReader;
                            httpURLConnectionB = httpURLConnection;
                            b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                        throw th2;
                    }
                } catch (Exception e5) {
                    e2 = e5;
                    e3 = e2;
                    bufferedReader2 = null;
                    try {
                        n9.d().a(e3);
                        IronLog.INTERNAL.error("exception while sending request " + e3.getMessage());
                        b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                        return null;
                    } catch (Throwable th5) {
                        httpURLConnection = httpURLConnectionB;
                        bufferedReader = bufferedReader2;
                        th = th5;
                        th2 = th;
                        bufferedReader2 = bufferedReader;
                        httpURLConnectionB = httpURLConnection;
                        b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                        throw th2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection = httpURLConnectionB;
                    bufferedReader = null;
                    th2 = th;
                    bufferedReader2 = bufferedReader;
                    httpURLConnectionB = httpURLConnection;
                    b(outputStreamUrlConnectionGetOutputStream, httpURLConnectionB, bufferedReader2);
                    throw th2;
                }
            } catch (Exception e6) {
                e2 = e6;
                outputStreamUrlConnectionGetOutputStream = null;
            } catch (Throwable th7) {
                th = th7;
                outputStreamUrlConnectionGetOutputStream = null;
                httpURLConnection = httpURLConnectionB;
                bufferedReader = null;
            }
        } catch (Exception e7) {
            e2 = e7;
            httpURLConnectionB = null;
            outputStreamUrlConnectionGetOutputStream = null;
        } catch (Throwable th8) {
            th = th8;
            bufferedReader = null;
            outputStreamUrlConnectionGetOutputStream = null;
        }
    }

    public static void sendPostRequest(String str, String str2, bf bfVar) {
        f.submit(new a(str, str2, bfVar));
    }
}
