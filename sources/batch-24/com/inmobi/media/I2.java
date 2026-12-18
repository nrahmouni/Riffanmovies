package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class I2 {
    public static void a() {
        if (K2.c.getAndSet(true)) {
            return;
        }
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        b();
        a("root", Kb.b(), null);
    }

    public static void b() {
        ArrayList arrayList = new ArrayList();
        M2 m2 = (M2) K2.f.getValue();
        m2.getClass();
        for (Config config : jh.b0.T(R1.a(m2, null, null, null, null, null, null, 63))) {
            ConcurrentHashMap concurrentHashMap = K2.e;
            wh.p.g(config, "<this>");
            HashMap map = y3.a;
            Config config2 = (Config) concurrentHashMap.put(y3.b(config.getAccountId$media_release(), config.getType()), config);
            if (config2 == null || config2.getLastUpdateTimeStamp() != config.getLastUpdateTimeStamp()) {
                wh.p.g(config, "<this>");
                arrayList.add(y3.b(config.getAccountId$media_release(), config.getType()));
            }
        }
        ((E2) K2.b.getValue()).post(new z6.f0(arrayList));
    }

    public static final void a(List list) {
        wh.p.g(list, "$changedConfigKeys");
        try {
            wh.p.f(K2.f(), "access$getTAG$cp(...)");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Config config = (Config) K2.e.get((String) it.next());
                if (config != null) {
                    b(config);
                }
            }
        } catch (Exception unused) {
            wh.p.f(K2.f(), "access$getTAG$cp(...)");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0082 */
    public static Config a(String str, String str2, J2 j2) {
        Config config;
        wh.p.g(str, "type");
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        Objects.toString(j2);
        Config configA = y3.a(str2, str);
        if (str2 == null) {
            wh.p.f(K2.f(), "access$getTAG$cp(...)");
            return configA;
        }
        Message messageObtainMessage = ((E2) K2.b.getValue()).obtainMessage();
        wh.p.f(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = new O2(configA, j2);
        ((E2) K2.b.getValue()).sendMessage(messageObtainMessage);
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        Objects.toString(configA);
        String accountId$media_release = configA.getAccountId$media_release();
        if (accountId$media_release != null) {
            String type = configA.getType();
            wh.p.f(K2.f(), "access$getTAG$cp(...)");
            ConcurrentHashMap concurrentHashMap = K2.e;
            wh.p.g(type, "<this>");
            config = (Config) concurrentHashMap.get(y3.b(accountId$media_release, type));
            if (config != null) {
                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                config.getLastUpdateTimeStamp();
            } else {
                config = null;
            }
        } else {
            config = null;
        }
        return config == null ? configA : config;
    }

    public static void b(Config config) {
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        ArrayList arrayList = (ArrayList) K2.a.get(config);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            wh.p.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                wh.p.f(next, "next(...)");
                if (((WeakReference) next).get() == null) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList2 = (ArrayList) K2.a.get(config);
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                J2 j2 = (J2) ((WeakReference) it2.next()).get();
                if (j2 != null) {
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    j2.getClass().toString();
                    j2.a(config);
                }
            }
        }
    }

    public static Config a(String str, String str2) {
        wh.p.g(str, "accountId");
        wh.p.g(str2, "type");
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        ConcurrentHashMap concurrentHashMap = K2.e;
        wh.p.g(str2, "<this>");
        Config config = (Config) concurrentHashMap.get(y3.b(str, str2));
        Config config2 = null;
        if (config != null) {
            wh.p.f(K2.f(), "access$getTAG$cp(...)");
            config.getLastUpdateTimeStamp();
        } else {
            config = null;
        }
        if (config != null) {
            return config;
        }
        M2 m2 = (M2) K2.f.getValue();
        m2.getClass();
        wh.p.g(str2, "type");
        Config config3 = (Config) m2.b("account_id=? AND config_type=?", new String[]{str, str2});
        if (config3 != null) {
            wh.p.f(K2.f(), "access$getTAG$cp(...)");
            config3.toString();
            if (y2.a(config3.getAccountId$media_release()) && config3.getType().length() > 0) {
                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                wh.p.g(config3, "<this>");
                concurrentHashMap.put(y3.b(config3.getAccountId$media_release(), config3.getType()), config3);
                b(config3);
            }
            config2 = config3;
        }
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        if (config2 != null) {
            config2.getLastUpdateTimeStamp();
        }
        return config2;
    }

    public static Config a(String str) {
        wh.p.g(str, "accountId");
        wh.p.g("root", "type");
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        Config configA = a(str, "root");
        return configA == null ? y3.a(str, "root") : configA;
    }

    public static void a(Config config) {
        wh.p.f(K2.f(), "access$getTAG$cp(...)");
        Message messageObtainMessage = ((E2) K2.b.getValue()).obtainMessage();
        wh.p.f(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = config;
        ((E2) K2.b.getValue()).sendMessage(messageObtainMessage);
    }
}
