package com.inmobi.media;

import android.os.Message;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class P2 implements Runnable {
    public final E2 a;
    public final Q2 b;
    public final Q2 c;

    public final boolean a(Q2 q2, int i, LinkedHashMap linkedHashMap) throws InterruptedException {
        if (i <= q2.z) {
            Thread.sleep(q2.A * 1000);
            return false;
        }
        Iterator it = q2.y.entrySet().iterator();
        while (it.hasNext()) {
            S2 s2 = (S2) linkedHashMap.get((String) ((Map.Entry) it.next()).getKey());
            if (s2 != null) {
                E2 e2 = this.a;
                wh.p.g(s2, "response");
                Message messageObtain = Message.obtain();
                messageObtain.what = 6;
                messageObtain.obj = s2;
                e2.sendMessage(messageObtain);
            }
        }
        return true;
    }

    public P2(E2 e2, Q2 q2, Q2 q3) {
        wh.p.g(e2, "callback");
        wh.p.g(q2, "request");
        this.a = e2;
        this.b = q2;
        this.c = q3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (InterruptedException unused) {
            wh.p.f("P2", "TAG");
        }
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        List list;
        String str;
        Q2 q2;
        int i = 0;
        int i2 = 0;
        do {
            Q2 q3 = this.b;
            if (i2 > q3.z) {
                break;
            }
            wh.p.g(q3, "mRequest");
            W2 w2 = new W2(q3, q3.b());
            linkedHashMap = w2.c;
            if (w2.a() && (q2 = this.c) != null) {
                while (i <= q2.z) {
                    wh.p.g(q2, "mRequest");
                    W2 w3 = new W2(q2, q2.b());
                    LinkedHashMap linkedHashMap2 = w3.c;
                    if (!w3.a()) {
                        a(q2, linkedHashMap2);
                        if (q2.y.isEmpty()) {
                            break;
                        }
                        i++;
                        if (a(q2, i, linkedHashMap2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                E2 e2 = this.a;
                String str2 = q2.B;
                wh.p.g(str2, "accountId");
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = str2;
                e2.sendMessage(messageObtain);
                return;
            }
            if (this.b.C) {
                E2 e3 = this.a;
                Map map = w2.a.e;
                Object u2 = (map == null || (list = (List) map.get("cip")) == null || (str = (String) jh.b0.X(list)) == null) ? T2.a : new U2(str);
                wh.p.g(u2, "ipAddress");
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 7;
                messageObtain2.obj = u2;
                e3.sendMessage(messageObtain2);
            }
            a(this.b, linkedHashMap);
            if (this.b.y.isEmpty()) {
                break;
            } else {
                i2++;
            }
        } while (!a(this.b, i2, linkedHashMap));
        E2 e4 = this.a;
        String str3 = this.b.B;
        wh.p.g(str3, "accountId");
        Message messageObtain3 = Message.obtain();
        messageObtain3.what = 4;
        messageObtain3.obj = str3;
        e4.sendMessage(messageObtain3);
    }

    public final void a(Q2 q2, LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            S2 s2 = (S2) entry.getValue();
            String str = (String) entry.getKey();
            if (s2.c == null) {
                E2 e2 = this.a;
                wh.p.g(s2, "response");
                Message messageObtain = Message.obtain();
                messageObtain.what = 6;
                messageObtain.obj = s2;
                e2.sendMessage(messageObtain);
                q2.getClass();
                wh.p.g(str, "configType");
                q2.y.remove(str);
            }
        }
    }
}
