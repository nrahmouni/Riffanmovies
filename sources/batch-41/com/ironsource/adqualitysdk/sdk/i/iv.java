package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class iv {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f309 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f311 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f312 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f314 = 95;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f316 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f313 = {173, 196, 211, 180, 200, 203, 210, 198, 217, 207};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f310 = (char) 7;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f315 = {'E', 'r', 'o', ' ', 's', 'e', 'n', 'd', 'i', 'g', 'p', 't', 'q', 'u', ':', 'U', 'T', 'F', '-', '8', 'C', 'c', 'P', 'O', 'S', 'y', 'a', 'l', '/', 'j', ';', 'h', '=', 'f', 'G', ',', '\"', '}', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'Q', 'R', 'V', 'W'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static iu m241(JSONObject jSONObject, String str) {
        int i = f311 + 61;
        f309 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            HttpURLConnection httpURLConnectionM246 = m246(str);
            byte[] bArrM243 = m243(httpURLConnectionM246, jSONObject);
            long j = ju.ｋ();
            m247(httpURLConnectionM246, bArrM243);
            String strM249 = m249(httpURLConnectionM246);
            int iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionM246);
            String responseMessage = httpURLConnectionM246.getResponseMessage();
            if ((iHttpUrlConnectionGetResponseCode >= 400 ? '>' : 'D') == '>') {
                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionM246);
            }
            iu iuVar = new iu(strM249, iHttpUrlConnectionGetResponseCode, responseMessage, ju.ｋ() - j);
            int i3 = f311 + 7;
            f309 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 == 0 ? '7' : '&') == '&') {
                return iuVar;
            }
            int i4 = 80 / 0;
            return iuVar;
        } catch (Throwable th) {
            String strIntern = m242(null, null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m252((byte) (View.MeasureSpec.getMode(0) + 121), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0006\u0000\r\r\u0001\n\u0002\t\u0003\u000b\u0012\u0004\u0002\f\u0013\f\u0006\u000b\u0012\u0011\u0000", TextUtils.indexOf((CharSequence) "", '0') + 29).intern());
            sb.append(th.getLocalizedMessage());
            n.ﻛ(strIntern, sb.toString(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m247(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.connect();
        DataOutputStream dataOutputStream = new DataOutputStream(IronSourceNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
        m250(dataOutputStream);
        int i = f309 + 7;
        f311 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m249(HttpURLConnection httpURLConnection) {
        Throwable th;
        InputStream inputStreamUrlConnectionGetInputStream;
        BufferedReader bufferedReader;
        String string = null;
        try {
            inputStreamUrlConnectionGetInputStream = IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStreamUrlConnectionGetInputStream));
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if ((line != null ? (char) 24 : 'W') != 24) {
                            break;
                        }
                        int i = f311 + 125;
                        f309 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i2 = i % 2;
                        if (!(stringBuffer.length() <= 0)) {
                            stringBuffer.append('\r');
                            int i3 = f311 + 83;
                            f309 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                            int i4 = i3 % 2;
                        }
                        stringBuffer.append(line);
                        int i5 = f311 + 105;
                        f309 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i6 = i5 % 2;
                    }
                    string = stringBuffer.toString();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        n.ﻛ(m242(null, null, 126 - TextUtils.lastIndexOf("", '0'), "\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081").intern(), m252((byte) (ViewConfiguration.getPressedStateDuration() >> 16), "\u0001\u0002\u0002\u0003\u0002\u0004\f\u0002tt\r\u0001\n\u0002\u0002\u0006\u0003\u000b\u0003\u0000\u0005\u0006", 23 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), th);
                    } finally {
                        m250(inputStreamUrlConnectionGetInputStream);
                        m250(bufferedReader);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamUrlConnectionGetInputStream = null;
            bufferedReader = null;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m253(iu iuVar) {
        int i = f309 + 3;
        f311 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 != 0 ? 'W' : '3') != '3') {
            int i2 = 23 / 0;
            if (iuVar == null) {
                return null;
            }
        } else {
            if (iuVar == null) {
                return null;
            }
        }
        String strM236 = iuVar.m236();
        int i3 = f311 + 11;
        f309 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strM236;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static HttpURLConnection m244(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(m252((byte) (119 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), "\u001c\u0006Ë", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 3).intern());
        int i = f311 + 97;
        f309 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i % 2 == 0)) {
            return httpURLConnection;
        }
        int i2 = 5 / 0;
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m252(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f315;
            char c = f310;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static HttpURLConnection m246(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(m252((byte) (105 - ExpandableListView.getPackedPositionChild(0L)), "\u0017\u0018\u0017\u0011", 4 - KeyEvent.getDeadChar(0, 0)).intern());
        httpURLConnection.setRequestProperty(m252((byte) (ViewConfiguration.getPressedStateDuration() >> 16), "\u0010\u0006\u0004\r\u0006\u0000\u0012\u0019\u0012\u0017\f\u0003", TextUtils.lastIndexOf("", '0', 0) + 13).intern(), m252((byte) (99 - TextUtils.indexOf("", "", 0)), "\u0018\f\r\u0018\u0007\u0016\u0019\f\t\u0001\u0000\" \u0001\u0003\u0000\u001f\u0002\u0018\u001c\u0016\u0005\u0005\u0006\u0012'\u0007\f \u0013\u009b", (ViewConfiguration.getFadingEdgeLength() >> 16) + 31).intern());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setReadTimeout(60000);
        int i = f309 + 123;
        f311 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 != 0 ? 'a' : '*') == '*') {
            return httpURLConnection;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static iu m240(String str) {
        HttpURLConnection httpURLConnectionM244;
        long j;
        String strM249;
        int iHttpUrlConnectionGetResponseCode;
        String responseMessage;
        int i = f309 + 119;
        f311 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 != 0 ? (char) 5 : (char) 15) != 15) {
                httpURLConnectionM244 = m244(str);
                j = ju.ｋ();
                strM249 = m249(httpURLConnectionM244);
                iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionM244);
                responseMessage = httpURLConnectionM244.getResponseMessage();
                if (iHttpUrlConnectionGetResponseCode >= 22809) {
                    int i2 = f311 + 21;
                    f309 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i3 = i2 % 2;
                    IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionM244);
                }
            } else {
                httpURLConnectionM244 = m244(str);
                j = ju.ｋ();
                strM249 = m249(httpURLConnectionM244);
                iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionM244);
                responseMessage = httpURLConnectionM244.getResponseMessage();
                if (!(iHttpUrlConnectionGetResponseCode < 400)) {
                    int i4 = f311 + 21;
                    f309 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i5 = i4 % 2;
                    IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionM244);
                }
            }
            String str2 = responseMessage;
            iu iuVar = new iu(strM249, iHttpUrlConnectionGetResponseCode, str2, ju.ｋ() - j);
            int i6 = f309 + 97;
            f311 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i7 = i6 % 2;
            return iuVar;
        } catch (Throwable th) {
            String strIntern = m242(null, null, 127 - (ViewConfiguration.getTouchSlop() >> 8), "\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m252((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 50), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0006\u0000\r\r\u0001\n\u0002\f\u0002\n\u0004\u0002\u0006\r\u0007\u0006\u0005\u0007\u0012R", MotionEvent.axisFromString("") + 28).intern());
            sb.append(th.getLocalizedMessage());
            n.ﻛ(strIntern, sb.toString(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] m248(byte[] bArr) throws Throwable {
        Throwable th;
        Exception e;
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bArr);
                    gZIPOutputStream2.flush();
                    gZIPOutputStream2.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    int i = f309 + 51;
                    f311 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i2 = i % 2;
                    return byteArray;
                } catch (Exception e2) {
                    e = e2;
                    gZIPOutputStream = gZIPOutputStream2;
                    throw new RuntimeException(e);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m250(Closeable closeable) {
        int i = f309;
        int i2 = i + 51;
        f311 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i2 % 2 != 0) {
                throw null;
            }
            if (closeable != null) {
                int i3 = i + 7;
                f311 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i3 % 2 == 0) {
                    closeable.close();
                } else {
                    closeable.close();
                    throw null;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m251(String str) {
        int i = f309 + 97;
        f311 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        if (!(str.length() > 256)) {
            return false;
        }
        int i3 = f311 + 21;
        f309 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return true;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m245(JSONObject jSONObject) {
        String string = jSONObject.toString();
        String str = jv.ﻛ(string);
        String strSubstring = string.substring(0, string.lastIndexOf(125));
        StringBuilder sb = new StringBuilder();
        sb.append(strSubstring);
        sb.append(m252((byte) (37 - View.resolveSizeAndState(0, 0, 0)), "$% \u0003#\u000fG", 7 - TextUtils.indexOf("", "", 0, 0)).intern());
        sb.append(str);
        sb.append(m252((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 25), "%&", ExpandableListView.getPackedPositionChild(0L) + 3).intern());
        String string2 = sb.toString();
        int i = f311 + 27;
        f309 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return string2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static byte[] m243(HttpURLConnection httpURLConnection, JSONObject jSONObject) throws Throwable {
        byte[] bArrM248;
        int i = f311 + 25;
        f309 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? '3' : 'Z') != '3') {
            String strM245 = m245(jSONObject);
            bArrM248 = strM245.getBytes(m252((byte) (Color.argb(0, 0, 0, 0) + 94), "\u0010\u0011\u0012\u0013\u0096", 5 - (Process.myTid() >> 22)).intern());
            if (m251(strM245)) {
                int i2 = f309 + 27;
                f311 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
                httpURLConnection.setRequestProperty(m252((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 50), "\u0010\u0006\u0004\r\u0006\u0000\u0012\u0019\u0001\u0000\u0017\u0000\b\t\u0002\r", 16 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m242(null, null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u008a\u0085\u0089\u0088").intern());
                bArrM248 = m248(bArrM248);
            }
        } else {
            String strM246 = m245(jSONObject);
            byte[] bytes = strM246.getBytes(m252((byte) (Color.argb(1, 0, 0, 0) + 64), "\u0010\u0011\u0012\u0013\u0096", Process.myTid() * 75 * 2).intern());
            if (!(m251(strM246))) {
                bArrM248 = bytes;
            } else {
                bArrM248 = bytes;
                int i4 = f309 + 27;
                f311 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i5 = i4 % 2;
                httpURLConnection.setRequestProperty(m252((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 50), "\u0010\u0006\u0004\r\u0006\u0000\u0012\u0019\u0001\u0000\u0017\u0000\b\t\u0002\r", 16 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m242(null, null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u008a\u0085\u0089\u0088").intern());
                bArrM248 = m248(bArrM248);
            }
        }
        int i6 = f311 + 105;
        f309 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i7 = i6 % 2;
        return bArrM248;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m242(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f313;
            int i2 = f314;
            if (f312) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f316) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }
}
