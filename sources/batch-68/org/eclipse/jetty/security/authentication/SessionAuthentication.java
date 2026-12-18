package org.eclipse.jetty.security.authentication;

import hh.e;
import hh.f;
import hh.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import lk.g;
import lk.k;
import nk.d;
import nk.v;
import vk.b;
import vk.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class SessionAuthentication implements d.h, Serializable, f, h {
    public static final String __J_AUTHENTICATED = "org.eclipse.jetty.security.UserIdentity";
    public static final c c = b.a(SessionAuthentication.class);
    private static final long serialVersionUID = -4643200685888258706L;
    private final Object _credentials;
    private final String _method;
    private final String _name;
    public transient v a;
    public transient e b;

    public void sessionWillPassivate(HttpSessionEvent httpSessionEvent) {
    }

    public String getAuthMethod() {
        return this._method;
    }

    public v getUserIdentity() {
        return this.a;
    }

    public boolean isUserInRole(v.a aVar, String str) {
        return this.a.a(str, aVar);
    }

    public void logout() {
        e eVar = this.b;
        if (eVar != null && eVar.getAttribute(__J_AUTHENTICATED) != null) {
            this.b.removeAttribute(__J_AUTHENTICATED);
        }
        t();
    }

    public void sessionDidActivate(HttpSessionEvent httpSessionEvent) {
        if (this.b == null) {
            this.b = httpSessionEvent.getSession();
        }
    }

    public String toString() {
        return "Session" + super.toString();
    }

    public void valueBound(HttpSessionBindingEvent httpSessionBindingEvent) {
        if (this.b == null) {
            this.b = httpSessionBindingEvent.getSession();
        }
    }

    public SessionAuthentication(String str, v vVar, Object obj) {
        this._method = str;
        this.a = vVar;
        this._name = vVar.b().getName();
        this._credentials = obj;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        k kVarI0 = k.I0();
        if (kVarI0 != null) {
            g gVarT = kVarI0.T();
            if (gVarT != null) {
                this.a = gVarT.d(this._name, this._credentials);
                c.i("Deserialized and relogged in {}", new Object[]{this});
                return;
            }
            throw new IllegalStateException("!LoginService");
        }
        throw new IllegalStateException("!SecurityHandler");
    }

    public final void t() {
        k kVarI0 = k.I0();
        if (kVarI0 != null) {
            kVarI0.L0(this);
        }
        e eVar = this.b;
        if (eVar != null) {
            eVar.removeAttribute("org.eclipse.jetty.security.sessionKnownOnlytoAuthenticated");
        }
    }

    public void valueUnbound(HttpSessionBindingEvent httpSessionBindingEvent) {
        t();
    }
}
