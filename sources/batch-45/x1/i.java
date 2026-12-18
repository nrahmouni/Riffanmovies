package x1;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import jh.l;
import kotlin.text.Regex;
import o1.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class i {
    public static final i a = new i();

    public static final File a() {
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            File file = new File(t.l().getFilesDir(), "facebook_ml/");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, i.class);
            return null;
        }
    }

    public static final Map<String, a> c(File file) {
        Throwable th;
        Map<String, a> map;
        Map<String, a> map2 = null;
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            p.g(file, "file");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int iAvailable = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                byte[] bArr = new byte[iAvailable];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                if (iAvailable < 4) {
                    return null;
                }
                int i = 0;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i2 = byteBufferWrap.getInt();
                int i3 = i2 + 4;
                if (iAvailable < i3) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(new String(bArr, 4, i2, fi.c.b));
                JSONArray jSONArrayNames = jSONObject.names();
                int length = jSONArrayNames.length();
                String[] strArr = new String[length];
                int i4 = length - 1;
                if (i4 >= 0) {
                    int i5 = 0;
                    while (true) {
                        int i6 = i5 + 1;
                        strArr[i5] = jSONArrayNames.getString(i5);
                        if (i6 > i4) {
                            break;
                        }
                        i5 = i6;
                    }
                }
                l.o(strArr);
                HashMap map3 = new HashMap();
                int i7 = 0;
                while (i7 < length) {
                    String str = strArr[i7];
                    i7++;
                    if (str != null) {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        int length2 = jSONArray.length();
                        int[] iArr = new int[length2];
                        int i8 = length2 - 1;
                        int i9 = 1;
                        try {
                            if (i8 >= 0) {
                                while (true) {
                                    int i10 = i + 1;
                                    int i11 = jSONArray.getInt(i);
                                    iArr[i] = i11;
                                    i9 *= i11;
                                    if (i10 > i8) {
                                        break;
                                    }
                                    i = i10;
                                }
                            }
                            int i12 = i9 * 4;
                            int i13 = i3 + i12;
                            if (i13 > iAvailable) {
                                return null;
                            }
                            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i3, i12);
                            byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                            a aVar = new a(iArr);
                            byteBufferWrap2.asFloatBuffer().get(aVar.a(), 0, i9);
                            map3.put(str, aVar);
                            i3 = i13;
                            i = 0;
                            map2 = null;
                        } catch (Exception unused) {
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            map = null;
                            g2.a.b(th, i.class);
                            return map;
                        }
                    }
                }
                return map3;
            } catch (Exception unused2) {
                return map2;
            }
        } catch (Throwable th3) {
            th = th3;
            map = map2;
        }
    }

    public final String b(String str) {
        int i;
        boolean z;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            p.g(str, "str");
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (p.i(str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            Object[] array = new Regex("\\s+").split(str.subSequence(i2, length + 1).toString(), 0).toArray(new String[0]);
            if (array != null) {
                String strJoin = TextUtils.join(" ", (String[]) array);
                p.f(strJoin, "join(\" \", strArray)");
                return strJoin;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final int[] d(String str, int i) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            p.g(str, "texts");
            int[] iArr = new int[i];
            String strB = b(str);
            Charset charsetForName = Charset.forName("UTF-8");
            p.f(charsetForName, "forName(\"UTF-8\")");
            if (strB != null) {
                byte[] bytes = strB.getBytes(charsetForName);
                p.f(bytes, "(this as java.lang.String).getBytes(charset)");
                if (i > 0) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        if (i2 < bytes.length) {
                            iArr[i2] = bytes[i2] & 255;
                        } else {
                            iArr[i2] = 0;
                        }
                        if (i3 >= i) {
                            break;
                        }
                        i2 = i3;
                    }
                }
                return iArr;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
