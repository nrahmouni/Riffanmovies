package org.fourthline.cling.model.message;

import java.io.UnsupportedEncodingException;
import ll.d;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class UpnpMessage<O extends d> {
    public int a;
    public int b;
    public O c;
    public ll.c d;
    public Object e;
    public BodyType f;

    public enum BodyType {
        STRING,
        BYTES
    }

    public UpnpMessage(UpnpMessage<O> upnpMessage) {
        this.a = 1;
        this.b = 0;
        this.d = new ll.c();
        this.f = BodyType.STRING;
        this.c = (O) upnpMessage.k();
        this.d = upnpMessage.j();
        this.e = upnpMessage.e();
        this.f = upnpMessage.g();
        this.a = upnpMessage.l();
        this.b = upnpMessage.m();
    }

    public void b(String str) {
        this.f = BodyType.STRING;
        this.e = str;
    }

    public Object e() {
        return this.e;
    }

    public BodyType g() {
        return this.f;
    }

    public ll.c j() {
        return this.d;
    }

    public O k() {
        return this.c;
    }

    public int l() {
        return this.a;
    }

    public int m() {
        return this.b;
    }

    public void r(BodyType bodyType, Object obj) {
        this.f = bodyType;
        this.e = obj;
    }

    public void s(byte[] bArr) throws UnsupportedEncodingException {
        r(BodyType.STRING, new String(bArr, h() != null ? h() : "UTF-8"));
    }

    public void t(ll.c cVar) {
        this.d = cVar;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") " + k().toString();
    }

    public boolean c() {
        if (n() && g().equals(BodyType.STRING) && d().length() > 0) {
            return true;
        }
        return false;
    }

    public String d() {
        try {
            if (!n()) {
                return null;
            }
            if (g().equals(BodyType.STRING)) {
                String str = (String) e();
                if (str.charAt(0) == 65279) {
                    return str.substring(1);
                }
                return str;
            }
            return new String((byte[]) e(), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] f() {
        try {
            if (!n()) {
                return null;
            }
            if (g().equals(BodyType.STRING)) {
                return d().getBytes();
            }
            return (byte[]) e();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String h() {
        pl.d dVarI = i();
        if (dVarI != null) {
            return (String) ((om.c) dVarI.b()).b().get("charset");
        }
        return null;
    }

    public pl.d i() {
        return (pl.d) j().r(UpnpHeader.Type.CONTENT_TYPE, pl.d.class);
    }

    public boolean n() {
        if (e() != null) {
            return true;
        }
        return false;
    }

    public boolean o() {
        if (j().q(UpnpHeader.Type.HOST) != null) {
            return true;
        }
        return false;
    }

    public boolean p() {
        pl.d dVarI = i();
        if (dVarI == null || dVarI.f()) {
            return true;
        }
        return false;
    }

    public boolean q() {
        pl.d dVarI = i();
        if (dVarI != null && dVarI.g()) {
            return true;
        }
        return false;
    }

    public UpnpMessage(O o) {
        this.a = 1;
        this.b = 0;
        this.d = new ll.c();
        this.f = BodyType.STRING;
        this.c = o;
    }

    public UpnpMessage(O o, BodyType bodyType, Object obj) {
        this.a = 1;
        this.b = 0;
        this.d = new ll.c();
        BodyType bodyType2 = BodyType.STRING;
        this.c = o;
        this.f = bodyType;
        this.e = obj;
    }
}
