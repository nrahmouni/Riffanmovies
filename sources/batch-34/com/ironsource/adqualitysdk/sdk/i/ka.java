package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.zb;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ka {

    public static class d implements InvocationHandler {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f223 = 1;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f224;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f225 = {281, 278, 289, 258, 294, 293, 284, 287, 253, 288, zb.T, 157, 196, 198, 201, 199, 196, 161, 167, 209, 201, 197, 193, 198, 190, 181, 189, 155, 157, 195, 200, 205, 205, 198, 159, 164, 203, 203, 205, 182, 128, 279, 302, 300, 300, 261, 256, 295, 302, 302, 297, 292, 254, 258, 294, 298, 303, 296, 293, 293, 295, 274, 233, 135, 271, 275, 274, 29, 'O', 'i', 'k', 'n', 'l', 'i', 'F', 'w', 260, 283, 281, 281, 242, 236, 271, 277, 285, 279, 276, 275, 236, 237, 276, 283, 283, 274, 267, 275, 279, 277, 279, 240, 233, 274, 277, 278, '5', 'g', 'b', 'a', 'g', 'l', 'f', 'R', 'S', 'd', 'l', 'j', 'i', 'p', 'i', 'd', 'T', '\\', 'l', 'f'};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private Object f226;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private e f227;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static Object[] m268(Object[] objArr) {
            if (objArr != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    int length = objArr.length;
                    int i = 0;
                    while (true) {
                        if ((i < length ? (char) 22 : (char) 16) != 22) {
                            return arrayList.toArray();
                        }
                        int i2 = f224 + 81;
                        f223 = i2 % 128;
                        int i3 = i2 % 2;
                        Object obj = objArr[i];
                        if ((Proxy.isProxyClass(obj.getClass()) ? 'W' : '\b') != 'W') {
                            arrayList.add(obj);
                        } else {
                            int i4 = f223 + 79;
                            f224 = i4 % 128;
                            int i5 = i4 % 2;
                            arrayList.add(Proxy.getInvocationHandler(obj));
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    kb.m280(m270(true, new int[]{0, 10, 173, 9}, null).intern(), m270(false, new int[]{75, 29, 169, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000").intern(), th, true);
                }
            }
            return objArr;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private Object m269() {
            int i = f223;
            int i2 = i + 43;
            f224 = i2 % 128;
            int i3 = i2 % 2;
            Object obj = this.f226;
            int i4 = i + 91;
            f224 = i4 % 128;
            int i5 = i4 % 2;
            return obj;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0034 */
        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private Object m266(Method method) {
            int i = f223;
            int i2 = i + 123;
            f224 = i2 % 128;
            int i3 = i2 % 2;
            byte b = 0;
            if (method != null) {
                int i4 = i + 73;
                f224 = i4 % 128;
                char c = i4 % 2 != 0 ? (char) 14 : '5';
                String name = method.getName();
                if (c == 14) {
                    name.hashCode();
                    throw null;
                }
                if (name.hashCode() == 1622498214) {
                    if ((name.equals(m270(true, new int[]{104, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern()) ? (char) 24 : (char) 2) != 24) {
                        b = -1;
                    } else {
                        int i5 = f223 + 67;
                        f224 = i5 % 128;
                        int i6 = i5 % 2;
                    }
                } else {
                    b = -1;
                }
                if (b == 0) {
                    return m269();
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m270(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (h.ﾒ) {
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = iArr[2];
                int i4 = iArr[3];
                char[] cArr = new char[i2];
                System.arraycopy(f225, i, cArr, 0, i2);
                if (bArr != null) {
                    char[] cArr2 = new char[i2];
                    h.ﾇ = 0;
                    char c = 0;
                    while (true) {
                        int i5 = h.ﾇ;
                        if (i5 >= i2) {
                            break;
                        }
                        if (bArr[i5] == 1) {
                            cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                        } else {
                            cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                        }
                        c = cArr2[i5];
                        h.ﾇ = i5 + 1;
                    }
                    cArr = cArr2;
                }
                if (i4 > 0) {
                    char[] cArr3 = new char[i2];
                    System.arraycopy(cArr, 0, cArr3, 0, i2);
                    int i6 = i2 - i4;
                    System.arraycopy(cArr3, 0, cArr, i6, i4);
                    System.arraycopy(cArr3, i4, cArr, 0, i6);
                }
                if (z) {
                    char[] cArr4 = new char[i2];
                    h.ﾇ = 0;
                    while (true) {
                        int i7 = h.ﾇ;
                        if (i7 >= i2) {
                            break;
                        }
                        cArr4[i7] = cArr[(i2 - i7) - 1];
                        h.ﾇ = i7 + 1;
                    }
                    cArr = cArr4;
                }
                if (i3 > 0) {
                    h.ﾇ = 0;
                    while (true) {
                        int i9 = h.ﾇ;
                        if (i9 >= i2) {
                            break;
                        }
                        cArr[i9] = (char) (cArr[i9] - iArr[2]);
                        h.ﾇ = i9 + 1;
                    }
                }
                str2 = new String(cArr);
            }
            return str2;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            int i = f223 + 97;
            f224 = i % 128;
            if (i % 2 != 0) {
                m267(method);
                throw null;
            }
            if (m267(method)) {
                try {
                    return m266(method);
                } catch (Throwable th) {
                    String strIntern = m270(true, new int[]{0, 10, 173, 9}, null).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m270(true, new int[]{10, 30, 91, 0}, "\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern());
                    sb.append(method.getName());
                    kb.m280(strIntern, sb.toString(), th, true);
                    return null;
                }
            }
            try {
                this.f227.m271(obj, method, objArr);
            } catch (Throwable th2) {
                String strIntern2 = m270(true, new int[]{0, 10, 173, 9}, null).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m270(false, new int[]{40, 23, 188, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000").intern());
                Object obj2 = this.f226;
                sb2.append(obj2 != null ? obj2.toString() : m270(false, new int[]{63, 4, 162, 1}, "\u0000\u0000\u0001\u0001").intern());
                sb2.append(m270(true, new int[]{67, 8, 0, 0}, "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001").intern());
                sb2.append(method.getName());
                kb.m280(strIntern2, sb2.toString(), th2, true);
            }
            Object obj3 = this.f226;
            if (!(obj3 == null)) {
                int i2 = f224 + 67;
                f223 = i2 % 128;
                int i3 = i2 % 2;
                return method.invoke(obj3, objArr);
            }
            if (Object.class.equals(method.getDeclaringClass())) {
                Object objInvoke = method.invoke(this, m268(objArr));
                int i4 = f223 + 125;
                f224 = i4 % 128;
                int i5 = i4 % 2;
                return objInvoke;
            }
            int i6 = f224 + 3;
            f223 = i6 % 128;
            if ((i6 % 2 == 0 ? (char) 27 : (char) 4) == 4) {
                return null;
            }
            throw null;
        }

        public d(Object obj, e eVar) {
            this.f226 = obj;
            this.f227 = eVar;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static boolean m267(Method method) {
            String name = method.getName();
            byte b = -1;
            if (name.hashCode() == 1622498214) {
                if (!(!name.equals(m270(true, new int[]{104, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern()))) {
                    int i = f223 + 85;
                    f224 = i % 128;
                    int i2 = i % 2;
                    b = 0;
                }
            }
            if (b == 0) {
                return true;
            }
            int i3 = f224 + 23;
            f223 = i3 % 128;
            if ((i3 % 2 == 0 ? '\"' : (char) 28) == 28) {
                return false;
            }
            throw null;
        }
    }

    public interface e {
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        void m271(Object obj, Method method, Object[] objArr);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m264(Object obj) {
        return obj != null && Proxy.isProxyClass(obj.getClass()) && (obj instanceof hg);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m265(Class<?> cls, Object obj, e eVar) {
        return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls, hg.class}, new d(obj, eVar));
    }
}
