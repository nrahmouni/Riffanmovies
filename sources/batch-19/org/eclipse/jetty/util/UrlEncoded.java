package org.eclipse.jetty.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Map;
import tk.g;
import tk.j;
import tk.o;
import tk.p;
import tk.r;
import tk.s;
import vk.b;
import vk.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class UrlEncoded extends MultiMap implements Cloneable {
    public static final c a = b.a(UrlEncoded.class);
    public static final String ENCODING = System.getProperty("org.eclipse.jetty.util.UrlEncoding.charset", "UTF-8");

    public UrlEncoded(UrlEncoded urlEncoded) {
        super(urlEncoded);
    }

    public static void decode88591To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        synchronized (multiMap) {
            StringBuffer stringBuffer = new StringBuffer();
            Object string = null;
            int i6 = 0;
            while (true) {
                int i7 = inputStream.read();
                if (i7 >= 0) {
                    char c = (char) i7;
                    if (c == '%') {
                        int i8 = inputStream.read();
                        if (117 == i8) {
                            int i9 = inputStream.read();
                            if (i9 >= 0 && (i4 = inputStream.read()) >= 0 && (i5 = inputStream.read()) >= 0) {
                                stringBuffer.append(Character.toChars((p.c(i8) << 12) + (p.c(i9) << 8) + (p.c(i4) << 4) + p.c(i5)));
                            }
                        } else if (i8 >= 0 && (i3 = inputStream.read()) >= 0) {
                            stringBuffer.append((char) ((p.c(i8) << 4) + p.c(i3)));
                        }
                    } else if (c == '&') {
                        String string2 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                        stringBuffer.setLength(0);
                        if (string != null) {
                            multiMap.add(string, string2);
                        } else if (string2 != null && string2.length() > 0) {
                            multiMap.add(string2, "");
                        }
                        if (i2 > 0 && multiMap.size() > i2) {
                            throw new IllegalStateException(String.format("Form with too many keys [%d > %d]", Integer.valueOf(multiMap.size()), Integer.valueOf(i2)));
                        }
                        string = null;
                    } else if (c == '+') {
                        stringBuffer.append(' ');
                    } else if (c == '=' && string == null) {
                        string = stringBuffer.toString();
                        stringBuffer.setLength(0);
                    } else {
                        stringBuffer.append(c);
                    }
                    if (i >= 0 && (i6 = i6 + 1) > i) {
                        throw new IllegalStateException("Form too large");
                    }
                } else if (string != null) {
                    Object string3 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                    stringBuffer.setLength(0);
                    multiMap.add(string, string3);
                } else if (stringBuffer.length() > 0) {
                    multiMap.add(stringBuffer.toString(), "");
                }
            }
        }
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2) {
        decodeTo(str, multiMap, str2, -1);
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap) {
        decodeUtf8To(bArr, i, i2, multiMap, new s());
    }

    public static String encodeString(String str) {
        return encodeString(str, ENCODING);
    }

    public void decode(String str) {
        decodeTo(str, this, ENCODING, -1);
    }

    public String encode() {
        return encode(ENCODING, false);
    }

    public UrlEncoded() {
        super(6);
    }

    public static String decodeString(String str, int i, int i2, String str2) {
        Utf8Appendable.NotUtf8Exception e;
        NumberFormatException e2;
        int i3;
        NumberFormatException e3;
        int i4;
        r rVar = null;
        StringBuffer stringBuffer = null;
        char c = ' ';
        char c2 = '%';
        char c3 = '+';
        char c4 = 255;
        if (str2 == null || o.d(str2)) {
            int i5 = 0;
            while (i5 < i2) {
                int i6 = i + i5;
                char cCharAt = str.charAt(i6);
                if (cCharAt < 0 || cCharAt > 255) {
                    if (rVar == null) {
                        rVar = new r(i2);
                        rVar.h().append((CharSequence) str, i, i6 + 1);
                    } else {
                        rVar.h().append(cCharAt);
                    }
                } else if (cCharAt == '+') {
                    if (rVar == null) {
                        rVar = new r(i2);
                        rVar.h().append((CharSequence) str, i, i6);
                    }
                    rVar.h().append(' ');
                } else if (cCharAt == '%') {
                    if (rVar == null) {
                        rVar = new r(i2);
                        rVar.h().append((CharSequence) str, i, i6);
                    }
                    r rVar2 = rVar;
                    int i7 = i5 + 2;
                    if (i7 < i2) {
                        int i8 = i6 + 1;
                        try {
                            if ('u' == str.charAt(i8)) {
                                i5 += 5;
                                if (i5 < i2) {
                                    rVar2.h().append(new String(Character.toChars(p.e(str, i6 + 2, 4, 16))));
                                } else {
                                    try {
                                        rVar2.h().append((char) 65533);
                                        i5 = i2;
                                    } catch (NumberFormatException e4) {
                                        e2 = e4;
                                        i5 = i2;
                                        a.a(e2);
                                        rVar2.h().append((char) 65533);
                                    } catch (Utf8Appendable.NotUtf8Exception e5) {
                                        e = e5;
                                        i5 = i2;
                                        c cVar = a;
                                        cVar.g(e.toString(), new Object[0]);
                                        cVar.a(e);
                                    }
                                }
                            } else {
                                try {
                                    rVar2.a((byte) p.e(str, i8, 2, 16));
                                    i5 = i7;
                                } catch (NumberFormatException e6) {
                                    e2 = e6;
                                    i5 = i7;
                                    a.a(e2);
                                    rVar2.h().append((char) 65533);
                                } catch (Utf8Appendable.NotUtf8Exception e7) {
                                    e = e7;
                                    i5 = i7;
                                    c cVar2 = a;
                                    cVar2.g(e.toString(), new Object[0]);
                                    cVar2.a(e);
                                }
                            }
                        } catch (NumberFormatException e8) {
                            e2 = e8;
                        } catch (Utf8Appendable.NotUtf8Exception e9) {
                            e = e9;
                        }
                    } else {
                        rVar2.h().append((char) 65533);
                        i5 = i2;
                    }
                    rVar = rVar2;
                } else if (rVar != null) {
                    rVar.h().append(cCharAt);
                }
                i5++;
            }
            if (rVar == null) {
                return (i == 0 && str.length() == i2) ? str : str.substring(i, i + i2);
            }
            return rVar.g();
        }
        int i9 = 0;
        while (i9 < i2) {
            try {
                int i10 = i + i9;
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 < 0 || cCharAt2 > c4) {
                    if (stringBuffer == null) {
                        stringBuffer = new StringBuffer(i2);
                        stringBuffer.append((CharSequence) str, i, i10 + 1);
                    } else {
                        stringBuffer.append(cCharAt2);
                    }
                } else if (cCharAt2 == c3) {
                    if (stringBuffer == null) {
                        stringBuffer = new StringBuffer(i2);
                        stringBuffer.append((CharSequence) str, i, i10);
                    }
                    stringBuffer.append(c);
                } else if (cCharAt2 == c2) {
                    if (stringBuffer == null) {
                        stringBuffer = new StringBuffer(i2);
                        stringBuffer.append((CharSequence) str, i, i10);
                    }
                    StringBuffer stringBuffer2 = stringBuffer;
                    byte[] bArr = new byte[i2];
                    int length = 0;
                    while (cCharAt2 >= 0 && cCharAt2 <= c4) {
                        if (cCharAt2 != c2) {
                            if (cCharAt2 == '+') {
                                i3 = length + 1;
                                bArr[length] = 32;
                            } else {
                                i3 = length + 1;
                                bArr[length] = (byte) cCharAt2;
                            }
                            i9++;
                            length = i3;
                        } else if (i9 + 2 < i2) {
                            int i11 = i + i9;
                            int i12 = i11 + 1;
                            try {
                                if ('u' == str.charAt(i12)) {
                                    i4 = i9 + 6;
                                    if (i4 < i2) {
                                        try {
                                            byte[] bytes = new String(Character.toChars(p.e(str, i11 + 2, 4, 16))).getBytes(str2);
                                            System.arraycopy(bytes, 0, bArr, length, bytes.length);
                                            length += bytes.length;
                                        } catch (NumberFormatException e10) {
                                            e3 = e10;
                                            i9 = i4;
                                            a.h(e3);
                                            i3 = length + 1;
                                            bArr[length] = 63;
                                            length = i3;
                                        }
                                    } else {
                                        int i13 = length + 1;
                                        try {
                                            bArr[length] = 63;
                                            length = i13;
                                            i4 = i2;
                                        } catch (NumberFormatException e11) {
                                            e3 = e11;
                                            length = i13;
                                            a.h(e3);
                                            i3 = length + 1;
                                            bArr[length] = 63;
                                            length = i3;
                                        }
                                    }
                                } else {
                                    i9 += 3;
                                    bArr[length] = (byte) p.e(str, i12, 2, 16);
                                    length++;
                                    i4 = i9;
                                }
                                i9 = i4;
                            } catch (NumberFormatException e12) {
                                e3 = e12;
                            }
                        } else {
                            bArr[length] = 63;
                            length++;
                            i9 = i2;
                        }
                        if (i9 >= i2) {
                            break;
                        }
                        cCharAt2 = str.charAt(i + i9);
                        c2 = '%';
                        c4 = 255;
                    }
                    i9--;
                    stringBuffer2.append(new String(bArr, 0, length, str2));
                    stringBuffer = stringBuffer2;
                } else if (stringBuffer != null) {
                    stringBuffer.append(cCharAt2);
                }
                i9++;
                c = ' ';
                c2 = '%';
                c3 = '+';
                c4 = 255;
            } catch (UnsupportedEncodingException e13) {
                throw new RuntimeException(e13);
            }
        }
        if (stringBuffer == null) {
            return (i == 0 && str.length() == i2) ? str : str.substring(i, i + i2);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0094 */
    public static void decodeTo(String str, MultiMap multiMap, String str2, int i) {
        String strDecodeString;
        String strDecodeString2;
        if (str2 == null) {
            str2 = ENCODING;
        }
        synchronized (multiMap) {
            int i2 = -1;
            String strDecodeString3 = null;
            boolean z = false;
            for (int i3 = 0; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == '%') {
                    z = true;
                } else {
                    if (cCharAt == '&') {
                        int i4 = (i3 - i2) - 1;
                        if (i4 == 0) {
                            strDecodeString2 = "";
                        } else {
                            int i5 = i2 + 1;
                            strDecodeString2 = z ? decodeString(str, i5, i4, str2) : str.substring(i5, i3);
                        }
                        if (strDecodeString3 != null) {
                            multiMap.add(strDecodeString3, strDecodeString2);
                        } else if (strDecodeString2 != null && strDecodeString2.length() > 0) {
                            multiMap.add(strDecodeString2, "");
                        }
                        if (i > 0 && multiMap.size() > i) {
                            throw new IllegalStateException(String.format("Form with too many keys [%d > %d]", Integer.valueOf(multiMap.size()), Integer.valueOf(i)));
                        }
                        strDecodeString3 = null;
                    } else if (cCharAt == '+') {
                        z = true;
                    } else if (cCharAt == '=' && strDecodeString3 == null) {
                        strDecodeString3 = z ? decodeString(str, i2 + 1, (i3 - i2) - 1, str2) : str.substring(i2 + 1, i3);
                    }
                    z = false;
                    i2 = i3;
                }
            }
            if (strDecodeString3 != null) {
                int length = (str.length() - i2) - 1;
                if (length == 0) {
                    strDecodeString = "";
                } else {
                    int i6 = i2 + 1;
                    strDecodeString = z ? decodeString(str, i6, length, str2) : str.substring(i6);
                }
                multiMap.add(strDecodeString3, strDecodeString);
            } else if (i2 < str.length()) {
                String strDecodeString4 = z ? decodeString(str, i2 + 1, (str.length() - i2) - 1, str2) : str.substring(i2 + 1);
                if (strDecodeString4 != null && strDecodeString4.length() > 0) {
                    multiMap.add(strDecodeString4, "");
                }
            }
        }
    }

    public static void decodeUtf16To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-16");
        StringWriter stringWriter = new StringWriter(8192);
        j.e(inputStreamReader, stringWriter, i);
        decodeTo(stringWriter.getBuffer().toString(), multiMap, "UTF-16", i2);
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap, s sVar) {
        Utf8Appendable.NotUtf8Exception e;
        synchronized (multiMap) {
            int i3 = i2 + i;
            String string = null;
            while (i < i3) {
                try {
                    byte b = bArr[i];
                    char c = (char) (b & 255);
                    try {
                        if (c != '%') {
                            if (c == '&') {
                                String string2 = sVar.i() == 0 ? "" : sVar.toString();
                                sVar.f();
                                if (string != null) {
                                    multiMap.add(string, string2);
                                } else if (string2 != null && string2.length() > 0) {
                                    multiMap.add(string2, "");
                                }
                                string = null;
                            } else if (c == '+') {
                                sVar.a((byte) 32);
                            } else if (c != '=') {
                                sVar.a(b);
                            } else if (string != null) {
                                sVar.a(b);
                            } else {
                                string = sVar.toString();
                                sVar.f();
                            }
                        } else if (i + 2 < i3) {
                            int i4 = 117;
                            int i5 = i + 1;
                            byte b2 = bArr[i5];
                            try {
                                try {
                                    if (117 != b2) {
                                        i4 = i5 + 1;
                                        sVar.a((byte) ((p.b(b2) << 4) + p.b(bArr[i4])));
                                        i = i4;
                                    } else if (i5 + 4 < i3) {
                                        StringBuilder sbH = sVar.h();
                                        int i6 = i5 + 1;
                                        int iB = p.b(bArr[i6]) << 12;
                                        int i7 = i6 + 1;
                                        int iB2 = iB + (p.b(bArr[i7]) << 8);
                                        int i8 = i7 + 1;
                                        int iB3 = iB2 + (p.b(bArr[i8]) << 4);
                                        i4 = i8 + 1;
                                        sbH.append(Character.toChars(iB3 + p.b(bArr[i4])));
                                        i = i4;
                                    } else {
                                        sVar.h().append((char) 65533);
                                        i = i3;
                                    }
                                } catch (Utf8Appendable.NotUtf8Exception e2) {
                                    e = e2;
                                    i = i5;
                                    c cVar = a;
                                    cVar.g(e.toString(), new Object[0]);
                                    cVar.a(e);
                                }
                            } catch (Utf8Appendable.NotUtf8Exception e3) {
                                int i9 = i4;
                                e = e3;
                                i = i9;
                                c cVar2 = a;
                                cVar2.g(e.toString(), new Object[0]);
                                cVar2.a(e);
                            }
                        } else {
                            sVar.h().append((char) 65533);
                            i = i3;
                        }
                    } catch (Utf8Appendable.NotUtf8Exception e4) {
                        e = e4;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (string != null) {
                String strG = sVar.i() == 0 ? "" : sVar.g();
                sVar.f();
                multiMap.add(string, strG);
            } else if (sVar.i() > 0) {
                multiMap.add(sVar.g(), "");
            }
        }
    }

    public static String encodeString(String str, String str2) {
        byte[] bytes;
        int i;
        if (str2 == null) {
            str2 = ENCODING;
        }
        try {
            bytes = str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        byte[] bArr = new byte[bytes.length * 3];
        boolean z = true;
        int i2 = 0;
        for (byte b : bytes) {
            if (b == 32) {
                bArr[i2] = 43;
                i2++;
                z = false;
            } else if ((b < 97 || b > 122) && ((b < 65 || b > 90) && (b < 48 || b > 57))) {
                int i3 = i2 + 1;
                bArr[i2] = 37;
                byte b2 = (byte) ((b & 240) >> 4);
                if (b2 >= 10) {
                    i = i3 + 1;
                    bArr[i3] = (byte) ((b2 + 65) - 10);
                } else {
                    i = i3 + 1;
                    bArr[i3] = (byte) (b2 + 48);
                }
                byte b3 = (byte) (b & 15);
                if (b3 >= 10) {
                    i2 = i + 1;
                    bArr[i] = (byte) ((b3 + 65) - 10);
                } else {
                    i2 = i + 1;
                    bArr[i] = (byte) (b3 + 48);
                }
                z = false;
            } else {
                bArr[i2] = b;
                i2++;
            }
        }
        if (z) {
            return str;
        }
        try {
            return new String(bArr, 0, i2, str2);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr, 0, i2);
        }
    }

    public Object clone() {
        return new UrlEncoded(this);
    }

    public void decode(String str, String str2) {
        decodeTo(str, this, str2, -1);
    }

    public String encode(String str) {
        return encode(str, false);
    }

    public UrlEncoded(String str) {
        super(6);
        decode(str, ENCODING);
    }

    public synchronized String encode(String str, boolean z) {
        return encode(this, str, z);
    }

    public static String encode(MultiMap multiMap, String str, boolean z) {
        if (str == null) {
            str = ENCODING;
        }
        StringBuilder sb = new StringBuilder(128);
        Iterator it = multiMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            int size = LazyList.size(value);
            if (size == 0) {
                sb.append(encodeString(string, str));
                if (z) {
                    sb.append('=');
                }
            } else {
                for (int i = 0; i < size; i++) {
                    if (i > 0) {
                        sb.append('&');
                    }
                    Object obj = LazyList.get(value, i);
                    sb.append(encodeString(string, str));
                    if (obj != null) {
                        String string2 = obj.toString();
                        if (string2.length() > 0) {
                            sb.append('=');
                            sb.append(encodeString(string2, str));
                        } else if (z) {
                            sb.append('=');
                        }
                    } else if (z) {
                        sb.append('=');
                    }
                }
            }
            if (it.hasNext()) {
                sb.append('&');
            }
        }
        return sb.toString();
    }

    public UrlEncoded(String str, String str2) {
        super(6);
        decode(str, str2);
    }

    public static void decodeTo(InputStream inputStream, MultiMap multiMap, String str, int i, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        if (str == null) {
            str = ENCODING;
        }
        if ("UTF-8".equalsIgnoreCase(str)) {
            decodeUtf8To(inputStream, multiMap, i, i2);
            return;
        }
        if ("ISO-8859-1".equals(str)) {
            decode88591To(inputStream, multiMap, i, i2);
            return;
        }
        if ("UTF-16".equalsIgnoreCase(str)) {
            decodeUtf16To(inputStream, multiMap, i, i2);
            return;
        }
        synchronized (multiMap) {
            g gVar = new g();
            Object string = null;
            int i6 = 0;
            while (true) {
                int i7 = inputStream.read();
                if (i7 > 0) {
                    char c = (char) i7;
                    if (c == '%') {
                        int i8 = inputStream.read();
                        if (117 == i8) {
                            int i9 = inputStream.read();
                            if (i9 >= 0 && (i4 = inputStream.read()) >= 0 && (i5 = inputStream.read()) >= 0) {
                                gVar.write(new String(Character.toChars((p.c(i8) << 12) + (p.c(i9) << 8) + (p.c(i4) << 4) + p.c(i5))).getBytes(str));
                            }
                        } else if (i8 >= 0 && (i3 = inputStream.read()) >= 0) {
                            gVar.write((p.c(i8) << 4) + p.c(i3));
                        }
                    } else if (c == '&') {
                        String string2 = gVar.size() == 0 ? "" : gVar.toString(str);
                        gVar.e(0);
                        if (string != null) {
                            multiMap.add(string, string2);
                        } else if (string2 != null && string2.length() > 0) {
                            multiMap.add(string2, "");
                        }
                        if (i2 > 0 && multiMap.size() > i2) {
                            throw new IllegalStateException(String.format("Form with too many keys [%d > %d]", Integer.valueOf(multiMap.size()), Integer.valueOf(i2)));
                        }
                        string = null;
                    } else if (c == '+') {
                        gVar.write(32);
                    } else if (c != '=' || string != null) {
                        gVar.write(i7);
                    } else {
                        string = gVar.size() == 0 ? "" : gVar.toString(str);
                        gVar.e(0);
                    }
                    i6++;
                    if (i >= 0 && i6 > i) {
                        throw new IllegalStateException("Form too large");
                    }
                } else {
                    int size = gVar.size();
                    if (string != null) {
                        Object string3 = size == 0 ? "" : gVar.toString(str);
                        gVar.e(0);
                        multiMap.add(string, string3);
                    } else if (size > 0) {
                        multiMap.add(gVar.toString(str), "");
                    }
                }
            }
        }
    }

    public static void decodeUtf8To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        Utf8Appendable.NotUtf8Exception e;
        int i3;
        int i4;
        int i5;
        synchronized (multiMap) {
            s sVar = new s();
            Object string = null;
            int i6 = 0;
            while (true) {
                int i7 = inputStream.read();
                if (i7 >= 0) {
                    char c = (char) i7;
                    try {
                        if (c == '%') {
                            int i8 = inputStream.read();
                            if (117 == i8) {
                                int i9 = inputStream.read();
                                if (i9 >= 0 && (i4 = inputStream.read()) >= 0 && (i5 = inputStream.read()) >= 0) {
                                    sVar.h().append(Character.toChars((p.c(i8) << 12) + (p.c(i9) << 8) + (p.c(i4) << 4) + p.c(i5)));
                                }
                            } else if (i8 >= 0 && (i3 = inputStream.read()) >= 0) {
                                sVar.a((byte) ((p.c(i8) << 4) + p.c(i3)));
                            }
                        } else if (c == '&') {
                            String string2 = sVar.i() == 0 ? "" : sVar.toString();
                            sVar.f();
                            if (string != null) {
                                multiMap.add(string, string2);
                            } else if (string2 != null && string2.length() > 0) {
                                multiMap.add(string2, "");
                            }
                            if (i2 > 0) {
                                try {
                                    if (multiMap.size() > i2) {
                                        throw new IllegalStateException(String.format("Form with too many keys [%d > %d]", Integer.valueOf(multiMap.size()), Integer.valueOf(i2)));
                                    }
                                } catch (Utf8Appendable.NotUtf8Exception e2) {
                                    e = e2;
                                    string = null;
                                    c cVar = a;
                                    cVar.g(e.toString(), new Object[0]);
                                    cVar.a(e);
                                }
                            }
                            string = null;
                        } else if (c == '+') {
                            sVar.a((byte) 32);
                        } else if (c != '=') {
                            sVar.a((byte) i7);
                        } else if (string != null) {
                            sVar.a((byte) i7);
                        } else {
                            string = sVar.toString();
                            sVar.f();
                        }
                    } catch (Utf8Appendable.NotUtf8Exception e3) {
                        e = e3;
                    }
                    if (i >= 0 && (i6 = i6 + 1) > i) {
                        throw new IllegalStateException("Form too large");
                    }
                } else if (string != null) {
                    Object string3 = sVar.i() == 0 ? "" : sVar.toString();
                    sVar.f();
                    multiMap.add(string, string3);
                } else if (sVar.i() > 0) {
                    multiMap.add(sVar.toString(), "");
                }
            }
        }
    }
}
