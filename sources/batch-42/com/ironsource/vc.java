package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class vc implements Callable<bb> {
    private static final String d = "FileWorkerThread";
    private static final String e = "X-Android-Protocols";
    private static final String f = "http/1.1,h2";
    private final ab a;
    private final String b;
    private long c;

    public vc(ab abVar, String str, long j) {
        this.a = abVar;
        this.b = str;
        this.c = j;
    }

    public int a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public bb call() throws Throwable {
        int i;
        if (this.c == 0) {
            this.c = 1L;
        }
        bb bbVarA = null;
        for (int i2 = 0; i2 < this.c; i2++) {
            bbVarA = a(this.a.e(), i2, this.a.a(), this.a.c(), this.a.f());
            int iB = bbVarA.b();
            if (iB != 1008 && iB != 1009) {
                break;
            }
        }
        if (bbVarA != null && bbVarA.a() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            String str = File.separator;
            sb.append(str);
            sb.append(this.a.b().getName());
            String string = sb.toString();
            String str2 = this.a.d() + str + "tmp_" + this.a.b().getName();
            try {
                if (a(bbVarA.a(), str2) == 0) {
                    bbVarA.a(dr.a.f);
                } else if (!a(str2, string)) {
                    bbVarA.a(1014);
                }
            } catch (FileNotFoundException e2) {
                n9.d().a(e2);
                i = 1018;
                bbVarA.a(i);
            } catch (Error e3) {
                n9.d().a(e3);
                if (!TextUtils.isEmpty(e3.getMessage())) {
                    Logger.i(d, e3.getMessage());
                }
                i = 1019;
                bbVarA.a(i);
            } catch (Exception e4) {
                n9.d().a(e4);
                if (!TextUtils.isEmpty(e4.getMessage())) {
                    Logger.i(d, e4.getMessage());
                }
                bbVarA.a(1009);
            }
        }
        return bbVarA;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0106 */
    public bb a(String str, int i, int i2, int i3, boolean z) throws Throwable {
        Throwable th;
        Exception e2;
        HttpURLConnection httpURLConnection;
        URISyntaxException e3;
        SocketTimeoutException e4;
        MalformedURLException e5;
        Error e6;
        FileNotFoundException e7;
        bb bbVar = new bb();
        if (TextUtils.isEmpty(str)) {
            bbVar.a(str);
            bbVar.a(1007);
            return bbVar;
        }
        InputStream inputStreamUrlConnectionGetInputStream = null;
        int iHttpUrlConnectionGetResponseCode = 0;
        try {
            try {
                try {
                    try {
                        URL url = new URL(str);
                        url.toURI();
                        httpURLConnection = (HttpURLConnection) url.openConnection();
                        try {
                            httpURLConnection.setRequestMethod(mn.a);
                            if (z) {
                                try {
                                    httpURLConnection.setRequestProperty(e, f);
                                } catch (IllegalStateException e8) {
                                    n9.d().a(e8);
                                }
                            }
                            httpURLConnection.setConnectTimeout(i2);
                            httpURLConnection.setReadTimeout(i3);
                            httpURLConnection.connect();
                            iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                            if (iHttpUrlConnectionGetResponseCode < 200 || iHttpUrlConnectionGetResponseCode >= 400) {
                                Logger.i(d, " RESPONSE CODE: " + iHttpUrlConnectionGetResponseCode + " URL: " + str + " ATTEMPT: " + i);
                                iHttpUrlConnectionGetResponseCode = 1011;
                            } else {
                                inputStreamUrlConnectionGetInputStream = IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                                bbVar.a(a(inputStreamUrlConnectionGetInputStream));
                            }
                            if (inputStreamUrlConnectionGetInputStream != null) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                        } catch (FileNotFoundException e9) {
                            e7 = e9;
                            n9.d().a(e7);
                            i = 1018;
                            if (0 != 0) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection != null) {
                                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            }
                            bbVar.a(str);
                            bbVar.a(i);
                            return bbVar;
                        } catch (Error e10) {
                            e6 = e10;
                            n9.d().a(e6);
                            iHttpUrlConnectionGetResponseCode = 1019;
                            if (!TextUtils.isEmpty(e6.getMessage())) {
                                Logger.i(d, e6.getMessage());
                            }
                            if (0 != 0) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection != null) {
                            }
                            bbVar.a(str);
                            bbVar.a(iHttpUrlConnectionGetResponseCode);
                            return bbVar;
                        } catch (MalformedURLException e11) {
                            e5 = e11;
                            n9.d().a(e5);
                            i = 1004;
                            if (0 != 0) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection != null) {
                                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            }
                            bbVar.a(str);
                            bbVar.a(i);
                            return bbVar;
                        } catch (SocketTimeoutException e12) {
                            e4 = e12;
                            n9.d().a(e4);
                            i = 1008;
                            if (0 != 0) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection != null) {
                                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            }
                            bbVar.a(str);
                            bbVar.a(i);
                            return bbVar;
                        } catch (URISyntaxException e13) {
                            e3 = e13;
                            n9.d().a(e3);
                            i = dr.a.i;
                            if (0 != 0) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection != null) {
                                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            }
                            bbVar.a(str);
                            bbVar.a(i);
                            return bbVar;
                        } catch (Exception e14) {
                            e2 = e14;
                            n9.d().a(e2);
                            if (!TextUtils.isEmpty(e2.getMessage())) {
                                Logger.i(d, e2.getMessage());
                            }
                            i = 1009;
                            if (0 != 0) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection != null) {
                                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            }
                            bbVar.a(str);
                            bbVar.a(i);
                            return bbVar;
                        }
                    } catch (Throwable th2) {
                        n9.d().a(th2);
                        IronLog.INTERNAL.error(th2.toString());
                        bbVar.a(str);
                        bbVar.a(i);
                    }
                } catch (Throwable th3) {
                    n9.d().a(th3);
                    IronLog.INTERNAL.error(th3.toString());
                }
            } catch (FileNotFoundException e15) {
                e7 = e15;
                httpURLConnection = null;
            } catch (Error e16) {
                e6 = e16;
                httpURLConnection = null;
            } catch (MalformedURLException e17) {
                e5 = e17;
                httpURLConnection = null;
            } catch (SocketTimeoutException e18) {
                e4 = e18;
                httpURLConnection = null;
            } catch (URISyntaxException e19) {
                e3 = e19;
                httpURLConnection = null;
            } catch (Exception e20) {
                e2 = e20;
                httpURLConnection = null;
            } catch (Throwable th4) {
                th = th4;
                try {
                    if (0 != 0) {
                        inputStreamUrlConnectionGetInputStream.close();
                    }
                    if (0 != 0) {
                        IronSourceNetworkBridge.httpUrlConnectionDisconnect(null);
                    }
                } catch (Throwable th5) {
                    n9.d().a(th5);
                    IronLog.INTERNAL.error(th5.toString());
                }
                bbVar.a(str);
                bbVar.a(0);
                throw th;
            }
            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            bbVar.a(str);
            bbVar.a(iHttpUrlConnectionGetResponseCode);
            return bbVar;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public boolean a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    public byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }
}
