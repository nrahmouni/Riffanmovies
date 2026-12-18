package org.eclipse.jetty.util.security;

import java.io.Serializable;
import java.security.MessageDigest;
import tk.p;
import vk.b;
import vk.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class Credential implements Serializable {
    public static final c a = b.a(Credential.class);
    private static final long serialVersionUID = -7760551052768181572L;

    public static class Crypt extends Credential {
        public static final String __TYPE = "CRYPT:";
        private static final long serialVersionUID = -2027792997664744210L;
        private final String _cooked;

        public static String crypt(String str, String str2) {
            return __TYPE + xk.c.a(str2, str);
        }

        @Override // org.eclipse.jetty.util.security.Credential
        public boolean check(Object obj) {
            if (obj instanceof char[]) {
                obj = new String((char[]) obj);
            }
            if (!(obj instanceof String) && !(obj instanceof Password)) {
                Credential.a.g("Can't check " + obj.getClass() + " against CRYPT", new Object[0]);
            }
            String string = obj.toString();
            String str = this._cooked;
            return str.equals(xk.c.a(string, str));
        }

        public Crypt(String str) {
            this._cooked = str.startsWith(__TYPE) ? str.substring(6) : str;
        }
    }

    public static class MD5 extends Credential {
        public static final String __TYPE = "MD5:";
        public static final Object __md5Lock = new Object();
        public static MessageDigest b = null;
        private static final long serialVersionUID = 5533846540822684240L;
        private final byte[] _digest;

        public static String digest(String str) {
            byte[] bArrDigest;
            try {
                synchronized (__md5Lock) {
                    if (b == null) {
                        try {
                            b = MessageDigest.getInstance("MD5");
                        } catch (Exception e) {
                            Credential.a.e(e);
                            return null;
                        }
                    }
                    b.reset();
                    b.update(str.getBytes("ISO-8859-1"));
                    bArrDigest = b.digest();
                }
                return __TYPE + p.j(bArrDigest, 16);
            } catch (Exception e2) {
                Credential.a.e(e2);
                return null;
            }
        }

        @Override // org.eclipse.jetty.util.security.Credential
        public boolean check(Object obj) {
            byte[] bArrDigest;
            try {
                if (obj instanceof char[]) {
                    obj = new String((char[]) obj);
                }
                if (!(obj instanceof Password) && !(obj instanceof String)) {
                    if (!(obj instanceof MD5)) {
                        if (obj instanceof Credential) {
                            return ((Credential) obj).check(this);
                        }
                        Credential.a.g("Can't check " + obj.getClass() + " against MD5", new Object[0]);
                        return false;
                    }
                    MD5 md5 = (MD5) obj;
                    if (this._digest.length != md5._digest.length) {
                        return false;
                    }
                    int i = 0;
                    while (true) {
                        byte[] bArr = this._digest;
                        if (i >= bArr.length) {
                            return true;
                        }
                        if (bArr[i] != md5._digest[i]) {
                            return false;
                        }
                        i++;
                    }
                }
                synchronized (__md5Lock) {
                    if (b == null) {
                        b = MessageDigest.getInstance("MD5");
                    }
                    b.reset();
                    b.update(obj.toString().getBytes("ISO-8859-1"));
                    bArrDigest = b.digest();
                }
                if (bArrDigest != null && bArrDigest.length == this._digest.length) {
                    for (int i2 = 0; i2 < bArrDigest.length; i2++) {
                        if (bArrDigest[i2] != this._digest[i2]) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            } catch (Exception e) {
                Credential.a.e(e);
                return false;
            }
        }

        public byte[] getDigest() {
            return this._digest;
        }

        public MD5(String str) {
            this._digest = p.d(str.startsWith(__TYPE) ? str.substring(4) : str, 16);
        }
    }

    public abstract boolean check(Object obj);

    public static Credential getCredential(String str) {
        if (str.startsWith(Crypt.__TYPE)) {
            return new Crypt(str);
        }
        return str.startsWith(MD5.__TYPE) ? new MD5(str) : new Password(str);
    }
}
