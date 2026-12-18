package com.yk.e.net;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.yk.e.util.AES256;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.LogUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class NetRequest {
    public static final String TYPE_UNKNOWN_HOST = "HostException";
    private static String tag = "NetRequest";
    public NetCallBack netCallBack;
    public JSONObject object;
    public String url;
    public String requestMethod = "POST";
    public Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.yk.e.net.NetRequest.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            NetCallBack netCallBack = NetRequest.this.netCallBack;
            if (netCallBack == null) {
                return false;
            }
            netCallBack.execute(message.obj + "");
            return false;
        }
    });

    public interface NetCallBack {
        void execute(String str);
    }

    public NetRequest(String str) {
        this.url = "";
        this.url = str;
    }

    public static String getDataString(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        try {
            return new String(jSONObject.toString().getBytes("UTF-8"));
        } catch (Exception e2) {
            LogUtil.printException(e2);
            return "";
        }
    }

    private String is2String(InputStream inputStream) {
        String strDecode = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    strDecode = AES256.decode(Constant.AesKey, sb.toString().trim(), Constant.AesIv.getBytes("utf-8"));
                    bufferedReader.close();
                    return strDecode;
                }
                sb.append(line);
            }
        } catch (Exception | OutOfMemoryError unused) {
            return strDecode;
        }
    }

    private static boolean isWifiProxy() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = "-1";
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    private void showLog(String str) {
        AdLog.i(tag, str);
    }

    public void execute() {
        new Thread(new Runnable() { // from class: com.yk.e.net.NetRequest.2
            @Override // java.lang.Runnable
            public void run() {
                String strPostData = NetRequest.this.requestMethod.equals("POST") ? NetRequest.this.postData(0) : NetRequest.this.getData();
                Message messageObtainMessage = NetRequest.this.handler.obtainMessage();
                messageObtainMessage.obj = strPostData;
                messageObtainMessage.sendToTarget();
            }
        }).start();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a */
    public String getData() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Exception e2;
        String strIs2String = "";
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                getDataString(this.object);
                httpURLConnection = (HttpURLConnection) new URL(this.url).openConnection();
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setReadTimeout(5000);
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setRequestProperty("User-Agent", Constant.userAgent);
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        strIs2String = is2String(inputStream);
                        inputStream.close();
                    }
                } catch (Exception e3) {
                    e2 = e3;
                    LogUtil.printException(e2);
                    if (httpURLConnection != null) {
                    }
                    showLog("result = " + strIs2String);
                    return strIs2String;
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e4) {
            httpURLConnection = null;
            e2 = e4;
        } catch (Throwable th3) {
            th = th3;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
        showLog("result = " + strIs2String);
        return strIs2String;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00de */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec */
    /* JADX WARN: Code duplicated, block: B:55:0x0111 */
    /* JADX WARN: Code duplicated, block: B:57:0x0119 */
    /* JADX WARN: Code duplicated, block: B:59:0x011d */
    /* JADX WARN: Code duplicated, block: B:60:0x011f */
    public String postData(int i) throws Throwable {
        Exception exc;
        Throwable e2;
        Throwable th;
        int i2;
        int responseCode;
        Exception e3;
        String dataString = TYPE_UNKNOWN_HOST;
        dataString = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i3 = 0;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                dataString = getDataString(this.object);
                try {
                    String strEncode = AES256.encode(Constant.AesKey, dataString, Constant.AesIv.getBytes("utf-8"));
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(this.url).openConnection();
                    try {
                        try {
                            httpURLConnection2.setRequestMethod("POST");
                            httpURLConnection2.setReadTimeout(5000);
                            httpURLConnection2.setConnectTimeout(5000);
                            httpURLConnection2.setUseCaches(false);
                            httpURLConnection2.setDoInput(true);
                            httpURLConnection2.setDoOutput(true);
                            OutputStream outputStream = httpURLConnection2.getOutputStream();
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                            bufferedWriter.append((CharSequence) strEncode);
                            bufferedWriter.flush();
                            bufferedWriter.close();
                            outputStream.close();
                            responseCode = httpURLConnection2.getResponseCode();
                            try {
                                if (responseCode == 200) {
                                    InputStream inputStream = httpURLConnection2.getInputStream();
                                    dataString = is2String(inputStream);
                                    inputStream.close();
                                    dataString = dataString;
                                } else if (responseCode >= 400) {
                                    AdLog.e(tag, "postData HostException, responseCode = " + responseCode);
                                } else {
                                    dataString = dataString;
                                }
                                httpURLConnection2.disconnect();
                            } catch (ConnectException e4) {
                                e2 = e4;
                                i3 = responseCode;
                                dataString = dataString;
                                httpURLConnection = httpURLConnection2;
                                AdLog.e(tag, "postData HostException, msg = " + e2.getMessage(), e2);
                                if (i < 3) {
                                    String strPostData = postData(i + 1);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return strPostData;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                dataString = dataString;
                                responseCode = i3;
                            } catch (UnknownHostException e7) {
                                e2 = e7;
                                i3 = responseCode;
                                dataString = dataString;
                                httpURLConnection = httpURLConnection2;
                                AdLog.e(tag, "postData HostException, msg = " + e2.getMessage(), e2);
                                if (i < 3) {
                                    String strPostData2 = postData(i + 1);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return strPostData2;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                dataString = dataString;
                                responseCode = i3;
                            } catch (Exception e8) {
                                dataString = "";
                                dataString = dataString;
                                exc = e8;
                                i2 = responseCode;
                                httpURLConnection = httpURLConnection2;
                                AdLog.e(tag, String.format("postData error, url = %s, msg = %s", this.url, exc.getMessage()));
                                if (i < 3) {
                                    String strPostData3 = postData(i + 1);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return strPostData3;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                responseCode = i2;
                                dataString = dataString;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (ConnectException e9) {
                        e2 = e9;
                    } catch (UnknownHostException e10) {
                        e2 = e10;
                    } catch (Exception e11) {
                        e3 = e11;
                        httpURLConnection = httpURLConnection2;
                        exc = e3;
                        i2 = 0;
                        AdLog.e(tag, String.format("postData error, url = %s, msg = %s", this.url, exc.getMessage()));
                        if (i < 3) {
                            String strPostData4 = postData(i + 1);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return strPostData4;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        responseCode = i2;
                        dataString = dataString;
                        showLog("url = " + this.url + "\nparams = " + dataString + "\nresponseCode = " + responseCode + "\nresult = " + dataString + "\ncostTime = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                        return dataString;
                    }
                } catch (ConnectException e12) {
                    e2 = e12;
                    dataString = dataString;
                    AdLog.e(tag, "postData HostException, msg = " + e2.getMessage(), e2);
                    if (i < 3) {
                        String strPostData5 = postData(i + 1);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return strPostData5;
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    dataString = dataString;
                    responseCode = i3;
                    showLog("url = " + this.url + "\nparams = " + dataString + "\nresponseCode = " + responseCode + "\nresult = " + dataString + "\ncostTime = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                    return dataString;
                } catch (UnknownHostException e13) {
                    e2 = e13;
                    dataString = dataString;
                    AdLog.e(tag, "postData HostException, msg = " + e2.getMessage(), e2);
                    if (i < 3) {
                        String strPostData6 = postData(i + 1);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return strPostData6;
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    dataString = dataString;
                    responseCode = i3;
                    showLog("url = " + this.url + "\nparams = " + dataString + "\nresponseCode = " + responseCode + "\nresult = " + dataString + "\ncostTime = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                    return dataString;
                } catch (Exception e14) {
                    e3 = e14;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (ConnectException e15) {
            e2 = e15;
        } catch (UnknownHostException e16) {
            e2 = e16;
        } catch (Exception e17) {
            exc = e17;
            dataString = "";
        }
        showLog("url = " + this.url + "\nparams = " + dataString + "\nresponseCode = " + responseCode + "\nresult = " + dataString + "\ncostTime = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return dataString;
    }

    public NetRequest(String str, JSONObject jSONObject, NetCallBack netCallBack) {
        this.url = "";
        this.url = str;
        this.object = jSONObject;
        this.netCallBack = netCallBack;
    }
}
