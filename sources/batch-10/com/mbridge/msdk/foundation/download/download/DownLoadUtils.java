package com.mbridge.msdk.foundation.download.download;

import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y0;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DownLoadUtils {
    private static final int DOWNLOAD_CONNECTION_TIME_OUT = 20000;
    private static final int DOWNLOAD_READ_TIME_OUT = 30000;
    public static final String END_TAG = "<mbridgeloadend></mbridgeloadend>";
    private static final String TAG = "DownLoadUtils";

    public static void getSourceCodeFromNetUrl(final String str, final H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source, final boolean z) {
        try {
            if (!y0.a(str) && URLUtil.isNetworkUrl(str)) {
                DownloadTask.getInstance().runTask(new a() { // from class: com.mbridge.msdk.foundation.download.download.DownLoadUtils.1
                    public void cancelTask() {
                    }

                    public void pauseTask(boolean z2) {
                    }

                    /* JADX WARN: Code duplicated, block: B:100:0x0164 */
                    /* JADX WARN: Code duplicated, block: B:104:0x016c */
                    /* JADX WARN: Code duplicated, block: B:56:0x00e6 */
                    /* JADX WARN: Code duplicated, block: B:60:0x00ee */
                    /* JADX WARN: Code duplicated, block: B:64:0x00fb */
                    /* JADX WARN: Code duplicated, block: B:72:0x010e */
                    /* JADX WARN: Code duplicated, block: B:73:0x0110 */
                    /* JADX WARN: Code duplicated, block: B:82:0x012e */
                    /* JADX WARN: Code duplicated, block: B:84:0x0132 */
                    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0132, please report this as an issue */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
                    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
                    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
                    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
                    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
                     */
                    public void runTask() throws Throwable {
                        Throwable th;
                        ByteArrayOutputStream byteArrayOutputStream;
                        Exception e;
                        InputStream inputStreamUrlConnectionGetInputStream;
                        String str2;
                        String message;
                        H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source2;
                        boolean z2;
                        boolean z3 = false;
                        InputStream inputStream = null;
                        byte[] byteArray = null;
                        try {
                            try {
                                H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source3 = iOnDownLoadH5Source;
                                if (iOnDownLoadH5Source3 != null) {
                                    iOnDownLoadH5Source3.onStart();
                                }
                                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                                httpsURLConnection.setHostnameVerifier(new MBridgeHostnameVerifier(str));
                                httpsURLConnection.setReadTimeout(DownLoadUtils.DOWNLOAD_READ_TIME_OUT);
                                httpsURLConnection.setConnectTimeout(DownLoadUtils.DOWNLOAD_CONNECTION_TIME_OUT);
                                int iHttpUrlConnectionGetResponseCode = MintegralNetworkBridge.httpUrlConnectionGetResponseCode(httpsURLConnection);
                                o0.a(DownLoadUtils.TAG, "response code " + iHttpUrlConnectionGetResponseCode);
                                if (iHttpUrlConnectionGetResponseCode == 200) {
                                    inputStreamUrlConnectionGetInputStream = MintegralNetworkBridge.urlConnectionGetInputStream(httpsURLConnection);
                                    try {
                                        byte[] bArr = new byte[6144];
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        while (true) {
                                            try {
                                                try {
                                                    int i = inputStreamUrlConnectionGetInputStream.read(bArr);
                                                    if (i == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream.write(bArr, 0, i);
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    try {
                                                        if (inputStreamUrlConnectionGetInputStream != null) {
                                                            inputStreamUrlConnectionGetInputStream.close();
                                                        }
                                                        if (byteArrayOutputStream != null) {
                                                            byteArrayOutputStream.close();
                                                        }
                                                    } catch (Exception e2) {
                                                        e2.printStackTrace();
                                                        e2.getMessage();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                byteArray = null;
                                            }
                                        }
                                        if (byteArrayOutputStream.toByteArray() != null) {
                                            byteArray = byteArrayOutputStream.toByteArray();
                                            try {
                                                str2 = !z ? new String(byteArray) : null;
                                            } catch (Exception e4) {
                                                e = e4;
                                                str2 = null;
                                                message = e.getMessage();
                                                o0.b(DownLoadUtils.TAG, "getStringFromUrl failed " + e.getLocalizedMessage());
                                                try {
                                                    if (inputStreamUrlConnectionGetInputStream != null) {
                                                        inputStreamUrlConnectionGetInputStream.close();
                                                    }
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                } catch (Exception e5) {
                                                    e5.printStackTrace();
                                                    message = e5.getMessage();
                                                }
                                                try {
                                                    if (!z3) {
                                                        if (z3) {
                                                            iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                            if (iOnDownLoadH5Source2 != null) {
                                                                iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                            }
                                                        } else {
                                                            iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                            if (iOnDownLoadH5Source2 != null) {
                                                                iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                            }
                                                        }
                                                    } else if (z3) {
                                                        iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                        if (iOnDownLoadH5Source2 != null) {
                                                            iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                        }
                                                    } else {
                                                        iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                        if (iOnDownLoadH5Source2 != null) {
                                                            iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    if (MBridgeConstans.DEBUG) {
                                                        th3.printStackTrace();
                                                    }
                                                    H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source4 = iOnDownLoadH5Source;
                                                    if (iOnDownLoadH5Source4 != null) {
                                                        try {
                                                            iOnDownLoadH5Source4.onFailed(th3.getMessage());
                                                        } catch (Exception e6) {
                                                            e6.printStackTrace();
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            byteArray = null;
                                            str2 = null;
                                        }
                                        z2 = true;
                                        message = "";
                                    } catch (Exception e7) {
                                        e = e7;
                                        byteArrayOutputStream = null;
                                        str2 = null;
                                        message = e.getMessage();
                                        o0.b(DownLoadUtils.TAG, "getStringFromUrl failed " + e.getLocalizedMessage());
                                        try {
                                            if (inputStreamUrlConnectionGetInputStream != null) {
                                                inputStreamUrlConnectionGetInputStream.close();
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                        } catch (Exception e8) {
                                            e8.printStackTrace();
                                            message = e8.getMessage();
                                        }
                                        try {
                                            if (!z3) {
                                                if (z3) {
                                                    iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                    if (iOnDownLoadH5Source2 != null) {
                                                        iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                    }
                                                } else {
                                                    iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                    if (iOnDownLoadH5Source2 != null) {
                                                        iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                    }
                                                }
                                            } else if (z3) {
                                                iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                if (iOnDownLoadH5Source2 != null) {
                                                    iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                }
                                            } else {
                                                iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                                if (iOnDownLoadH5Source2 != null) {
                                                    iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            if (MBridgeConstans.DEBUG) {
                                                th4.printStackTrace();
                                            }
                                            H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source5 = iOnDownLoadH5Source;
                                            if (iOnDownLoadH5Source5 != null) {
                                                try {
                                                    iOnDownLoadH5Source5.onFailed(th4.getMessage());
                                                } catch (Exception e9) {
                                                    e9.printStackTrace();
                                                }
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        byteArrayOutputStream = null;
                                        inputStream = inputStreamUrlConnectionGetInputStream;
                                        inputStreamUrlConnectionGetInputStream = inputStream;
                                        try {
                                            if (inputStreamUrlConnectionGetInputStream != null) {
                                                inputStreamUrlConnectionGetInputStream.close();
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                        } catch (Exception e10) {
                                            e10.printStackTrace();
                                            e10.getMessage();
                                        }
                                        throw th;
                                    }
                                } else {
                                    message = "responseCode is " + iHttpUrlConnectionGetResponseCode;
                                    z2 = false;
                                    inputStreamUrlConnectionGetInputStream = null;
                                    byteArray = null;
                                    byteArrayOutputStream = null;
                                    str2 = null;
                                }
                                try {
                                    MintegralNetworkBridge.httpUrlConnectionDisconnect(httpsURLConnection);
                                    try {
                                        if (inputStreamUrlConnectionGetInputStream != null) {
                                            inputStreamUrlConnectionGetInputStream.close();
                                        }
                                        if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                        z3 = z2;
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                        message = e11.getMessage();
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    message = e.getMessage();
                                    o0.b(DownLoadUtils.TAG, "getStringFromUrl failed " + e.getLocalizedMessage());
                                    try {
                                        if (inputStreamUrlConnectionGetInputStream != null) {
                                            inputStreamUrlConnectionGetInputStream.close();
                                        }
                                        if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                        message = e13.getMessage();
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            inputStreamUrlConnectionGetInputStream = null;
                        } catch (Throwable th7) {
                            th = th7;
                            byteArrayOutputStream = null;
                            inputStreamUrlConnectionGetInputStream = inputStream;
                            try {
                                if (inputStreamUrlConnectionGetInputStream != null) {
                                    inputStreamUrlConnectionGetInputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (Exception e15) {
                                e15.printStackTrace();
                                e15.getMessage();
                            }
                            throw th;
                        }
                        try {
                            if (!z3 && z && byteArray != null && byteArray.length > 0) {
                                iOnDownLoadH5Source.onSuccess(null, byteArray, str);
                            } else if (z3 || !y0.b(str2) || str2.length() <= 0 || !str2.contains(DownLoadUtils.END_TAG)) {
                                iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                if (iOnDownLoadH5Source2 != null) {
                                    iOnDownLoadH5Source2.onFailed("content write failed:" + message);
                                }
                            } else {
                                H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source6 = iOnDownLoadH5Source;
                                if (iOnDownLoadH5Source6 != null) {
                                    iOnDownLoadH5Source6.onSuccess(str2, byteArray, str);
                                }
                            }
                        } catch (Throwable th8) {
                            if (MBridgeConstans.DEBUG) {
                                th8.printStackTrace();
                            }
                            H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source7 = iOnDownLoadH5Source;
                            if (iOnDownLoadH5Source7 != null) {
                                try {
                                    iOnDownLoadH5Source7.onFailed(th8.getMessage());
                                } catch (Exception e16) {
                                    e16.printStackTrace();
                                }
                            }
                        }
                    }
                });
                return;
            }
            if (iOnDownLoadH5Source != null) {
                iOnDownLoadH5Source.onFailed("url is error");
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
