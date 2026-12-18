package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l5 implements Runnable {
    public final Oc a;
    public final Rc b;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        while (true) {
            Rc rc = this.b;
            if (i > rc.y) {
                return;
            }
            m9 m9VarB = rc.b();
            if (this.b.A.get()) {
                return;
            }
            if (m9VarB.b()) {
                wh.p.f("l5", "TAG");
                i9 i9Var = m9VarB.c;
                if (i == this.b.y) {
                    this.a.a(i9Var);
                    return;
                }
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(m9VarB.a());
                    if (wh.p.b(JSONObject.class, JSONObject.class)) {
                        this.a.a(jSONObject);
                        return;
                    } else {
                        this.a.a(new U5().a(jSONObject, JSONObject.class));
                        return;
                    }
                } catch (Exception e) {
                    wh.p.f("l5", "TAG");
                    if (i == this.b.y) {
                        Oc oc = this.a;
                        c4 c4Var = c4.l;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Exception while parsing the response";
                        }
                        oc.a(new i9(c4Var, message));
                        return;
                    }
                }
            }
            try {
                Thread.sleep(this.b.z * 1000);
            } catch (InterruptedException unused) {
                wh.p.f("l5", "TAG");
            }
            if (this.b.A.get()) {
                return;
            } else {
                i++;
            }
        }
    }

    public l5(Oc oc, Rc rc) {
        wh.p.g(rc, "request");
        this.a = oc;
        this.b = rc;
    }
}
