package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrors;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class E2 extends Handler {
    public final ArrayList a;
    public final LinkedHashMap b;
    public Map c;
    public ThreadPoolExecutor d;

    /* JADX WARN: Code duplicated, block: B:79:0x02b9 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z;
        Map map;
        Q2 q2;
        boolean zBooleanValue;
        ThreadPoolExecutor threadPoolExecutor;
        wh.p.g(message, "message");
        if (K2.d.get()) {
            ih.s sVar = null;
            ThreadPoolExecutor threadPoolExecutor2 = null;
            ThreadPoolExecutor threadPoolExecutor3 = null;
            ih.s sVar2 = null;
            boolean zBooleanValue2 = false;
            switch (message.what) {
                case 0:
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    Object obj = message.obj;
                    wh.p.e(obj, "null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigFetchInputs");
                    O2 o2 = (O2) obj;
                    Config config = o2.a;
                    J2 j2 = o2.b;
                    if (j2 != null) {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        j2.toString();
                        ArrayList arrayList = (ArrayList) K2.e().get(config);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new WeakReference(j2));
                        K2.e().put(config, arrayList);
                    }
                    if (K2.c.get()) {
                        String accountId$media_release = config.getAccountId$media_release();
                        if (accountId$media_release != null) {
                            String type = config.getType();
                            wh.p.f(K2.f(), "access$getTAG$cp(...)");
                            Config configA = y3.a(accountId$media_release, type);
                            if (((M2) K2.c().getValue()).b("root", accountId$media_release)) {
                                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                I2.a(y3.a(accountId$media_release, "root"));
                            } else {
                                Config configA2 = I2.a(accountId$media_release);
                                wh.p.e(configA2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
                                RootConfig rootConfig = (RootConfig) configA2;
                                long lastUpdateTimeStamp = rootConfig.getLastUpdateTimeStamp();
                                long expiryForType = rootConfig.getExpiryForType(rootConfig.getType());
                                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTimeStamp;
                                long j = AdapterErrors.ADAPTER_ERROR_INTERNAL;
                                Object[] objArr = jCurrentTimeMillis > expiryForType * j;
                                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                if (objArr != false) {
                                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                    I2.a(y3.a(accountId$media_release, "root"));
                                }
                                if (!wh.p.b("root", type)) {
                                    if (((M2) K2.c().getValue()).b(type, accountId$media_release)) {
                                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                        I2.a(configA);
                                    } else {
                                        Config configA3 = I2.a(accountId$media_release, type);
                                        long lastUpdateTimeStamp2 = configA3 != null ? configA3.getLastUpdateTimeStamp() : 0L;
                                        long expiryForType2 = rootConfig.getExpiryForType(type);
                                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                        zBooleanValue2 = System.currentTimeMillis() - lastUpdateTimeStamp2 > expiryForType2 * j;
                                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                        if (zBooleanValue2) {
                                            wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                            I2.a(configA);
                                        }
                                    }
                                }
                            }
                            sVar = ih.s.a;
                        }
                        if (sVar == null) {
                            wh.p.f(K2.f(), "access$getTAG$cp(...)");
                            config.getType();
                        }
                    } else {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        config.getType();
                    }
                    break;
                case 1:
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    Object obj2 = message.obj;
                    wh.p.e(obj2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.Config");
                    Config config2 = (Config) obj2;
                    String accountId$media_release2 = config2.getAccountId$media_release();
                    if (accountId$media_release2 != null) {
                        String type2 = config2.getType();
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        Config configA4 = I2.a(accountId$media_release2);
                        wh.p.e(configA4, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
                        Map map2 = (Map) this.b.get(new F2(((RootConfig) configA4).getUrlForType(type2), accountId$media_release2));
                        if (map2 != null && map2.containsKey(type2)) {
                            zBooleanValue2 = true;
                        }
                        Map map3 = this.c;
                        boolean z2 = (map3 == null || !map3.containsKey(type2)) ? zBooleanValue2 : true;
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        config2.getType();
                        if (z2) {
                            wh.p.f(K2.f(), "access$getTAG$cp(...)");
                            config2.getType();
                        } else {
                            this.a.add(config2);
                            if (!hasMessages(2)) {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 2;
                                messageObtain.obj = accountId$media_release2;
                                sendMessage(messageObtain);
                            }
                        }
                        sVar2 = ih.s.a;
                    }
                    if (sVar2 == null) {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        config2.getType();
                    }
                    break;
                case 2:
                    Object obj3 = message.obj;
                    wh.p.e(obj3, "null cannot be cast to non-null type kotlin.String");
                    Config configA5 = I2.a((String) obj3);
                    wh.p.e(configA5, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    sendEmptyMessageDelayed(3, ((RootConfig) configA5).getWaitTime() * AdapterErrors.ADAPTER_ERROR_INTERNAL);
                    break;
                case 3:
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    for (Config config3 : this.a) {
                        String accountId$media_release3 = config3.getAccountId$media_release();
                        if (accountId$media_release3 != null) {
                            LinkedHashMap linkedHashMap = K2.a;
                            Config configA6 = I2.a(accountId$media_release3);
                            wh.p.e(configA6, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
                            F2 f2 = new F2(((RootConfig) configA6).getUrlForType(config3.getType()), accountId$media_release3);
                            Map map4 = (Map) this.b.get(f2);
                            if (map4 == null) {
                                map4 = new HashMap();
                                this.b.put(f2, map4);
                            }
                            map4.put(config3.getType(), config3);
                        }
                    }
                    this.a.clear();
                    ThreadPoolExecutor threadPoolExecutor4 = this.d;
                    if (threadPoolExecutor4 == null || !threadPoolExecutor4.isShutdown()) {
                        threadPoolExecutor3 = this.d;
                    } else {
                        this.d = null;
                    }
                    if (threadPoolExecutor3 == null) {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        int i = m4.a;
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
                        String strF = K2.f();
                        wh.p.f(strF, "access$getTAG$cp(...)");
                        ThreadPoolExecutor threadPoolExecutor5 = new ThreadPoolExecutor(1, 1, 5L, timeUnit, linkedBlockingDeque, new p5(strF));
                        threadPoolExecutor5.allowCoreThreadTimeOut(true);
                        this.d = threadPoolExecutor5;
                        sendEmptyMessage(4);
                    }
                    break;
                case 4:
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    if (this.b.isEmpty()) {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        sendEmptyMessage(5);
                    } else {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        Map.Entry entry = (Map.Entry) this.b.entrySet().iterator().next();
                        this.c = (Map) entry.getValue();
                        this.b.remove(entry.getKey());
                        F2 f3 = (F2) entry.getKey();
                        Map map5 = this.c;
                        wh.p.d(map5);
                        String str = ((F2) entry.getKey()).b;
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        Objects.toString(f3);
                        Config configA7 = I2.a(str);
                        wh.p.e(configA7, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
                        RootConfig rootConfig2 = (RootConfig) configA7;
                        int retryInterval = rootConfig2.getRetryInterval();
                        int maxRetries = rootConfig2.getMaxRetries();
                        Kc kc = new Kc(rootConfig2.getIncludeIdParams());
                        if (rootConfig2.getIpAddrTPSupport().isEmpty()) {
                            z = false;
                        } else {
                            Boolean bool = ca.b;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                Context contextD = Kb.d();
                                if (contextD != null) {
                                    ConcurrentHashMap concurrentHashMap = e6.b;
                                    e6 e6VarA = d6.a(contextD, "user_info_store");
                                    wh.p.g("user_age_restricted", "key");
                                    ca.b = Boolean.valueOf(e6VarA.a.getBoolean("user_age_restricted", false));
                                }
                                Boolean bool2 = ca.b;
                                zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                            }
                            if (zBooleanValue) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        boolean zA = t4.a(t4.a, false, 1, null);
                        if (zA || !map5.containsKey("root")) {
                            map = map5;
                        } else {
                            HashMap map6 = new HashMap(1);
                            Object obj4 = map5.get("root");
                            wh.p.d(obj4);
                            map6.put("root", obj4);
                            map = map6;
                            zA = true;
                        }
                        Q2 q3 = new Q2(map, kc, f3.a, maxRetries, retryInterval, zA, str, z);
                        if (map5.containsKey("root")) {
                            String fallbackUrlForRootType = rootConfig2.getFallbackUrlForRootType();
                            HashMap map7 = new HashMap(1);
                            Object obj5 = map5.get("root");
                            wh.p.d(obj5);
                            map7.put("root", obj5);
                            q2 = new Q2(map7, kc, fallbackUrlForRootType, maxRetries, retryInterval, zA, str, z);
                        } else {
                            q2 = null;
                        }
                        P2 p2 = new P2(this, q3, q2);
                        try {
                            ThreadPoolExecutor threadPoolExecutor6 = this.d;
                            if (threadPoolExecutor6 == null || !threadPoolExecutor6.isShutdown()) {
                                threadPoolExecutor2 = this.d;
                            } else {
                                this.d = null;
                            }
                            if (threadPoolExecutor2 != null) {
                                threadPoolExecutor2.execute(p2);
                            }
                        } catch (OutOfMemoryError unused) {
                            K2.f();
                            if (this.b.isEmpty()) {
                                wh.p.f(K2.f(), "access$getTAG$cp(...)");
                                sendEmptyMessage(5);
                                return;
                            }
                            return;
                        }
                    }
                    break;
                case 5:
                    ThreadPoolExecutor threadPoolExecutor7 = this.d;
                    if (threadPoolExecutor7 == null || !threadPoolExecutor7.isShutdown()) {
                        threadPoolExecutor = this.d;
                    } else {
                        this.d = null;
                        threadPoolExecutor = null;
                    }
                    if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
                        this.c = null;
                        this.b.clear();
                        removeMessages(3);
                        threadPoolExecutor.shutdownNow();
                        break;
                    }
                    break;
                case 6:
                    Object obj6 = message.obj;
                    wh.p.e(obj6, "null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigNetworkResponse.ConfigResponse");
                    S2 s2 = (S2) obj6;
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    if ((s2.c != null) == true) {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        s2.a.getType();
                    } else if (s2.b == 304) {
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        s2.a.getType();
                        Config config4 = s2.a;
                        if (config4.getAccountId$media_release() != null) {
                            M2 m2 = (M2) K2.c().getValue();
                            String type3 = config4.getType();
                            String accountId$media_release4 = config4.getAccountId$media_release();
                            wh.p.d(accountId$media_release4);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            m2.getClass();
                            wh.p.g(type3, "type");
                            wh.p.g(accountId$media_release4, "accountId");
                            wh.p.f("M2", "TAG");
                            wh.p.g(type3, "type");
                            Config config5 = (Config) m2.b("account_id=? AND config_type=?", new String[]{accountId$media_release4, type3});
                            if (config5 != null) {
                                config5.setLastUpdateTimeStamp(jCurrentTimeMillis2);
                                m2.a(config5, "account_id=? AND config_type=?", new String[]{accountId$media_release4, type3});
                            }
                        }
                    } else {
                        if (wh.p.b(s2.a.getType(), "root")) {
                            Config config6 = s2.a;
                            wh.p.e(config6, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
                            if (((RootConfig) config6).getIpAddrTPSupport().isEmpty()) {
                                n5.a();
                            }
                        }
                        M2 m3 = (M2) K2.c().getValue();
                        Config config7 = s2.a;
                        m3.getClass();
                        wh.p.g(config7, "config");
                        try {
                            if (config7.getAccountId$media_release() != null) {
                                wh.p.f("M2", "TAG");
                                config7.getType();
                                config7.getAccountId$media_release();
                                m3.a(config7, "account_id=? AND config_type=?", new String[]{config7.getAccountId$media_release(), config7.getType()});
                                break;
                            }
                        } catch (Exception unused2) {
                        }
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        s2.a.getType();
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        Objects.toString(s2.a.toJson());
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        s2.a.getAccountId$media_release();
                        Config config8 = s2.a;
                        wh.p.f(K2.f(), "access$getTAG$cp(...)");
                        config8.getType();
                        config8.getAccountId$media_release();
                        ConcurrentHashMap concurrentHashMap2 = K2.e;
                        wh.p.g(config8, "<this>");
                        HashMap map8 = y3.a;
                        concurrentHashMap2.put(y3.b(config8.getAccountId$media_release(), config8.getType()), config8);
                        I2.b(s2.a);
                    }
                    break;
                case 7:
                    Object obj7 = message.obj;
                    wh.p.e(obj7, "null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigNetworkResponse.IPAddress");
                    V2 v2 = (V2) obj7;
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    Objects.toString(v2);
                    if (v2 instanceof U2) {
                        Boolean bool3 = ca.b;
                        if (bool3 != null) {
                            zBooleanValue2 = bool3.booleanValue();
                        } else {
                            Context contextD2 = Kb.d();
                            if (contextD2 != null) {
                                ConcurrentHashMap concurrentHashMap3 = e6.b;
                                e6 e6VarA2 = d6.a(contextD2, "user_info_store");
                                wh.p.g("user_age_restricted", "key");
                                ca.b = Boolean.valueOf(e6VarA2.a.getBoolean("user_age_restricted", false));
                            }
                            Boolean bool4 = ca.b;
                            if (bool4 != null) {
                                zBooleanValue2 = bool4.booleanValue();
                            }
                        }
                        if (zBooleanValue2) {
                            n5.a();
                        } else {
                            ih.h hVar = n5.a;
                            String str2 = ((U2) v2).a;
                            wh.p.g(str2, "ipAddress");
                            n5.b = str2;
                            e6 e6Var = (e6) n5.a.getValue();
                            if (e6Var != null) {
                                e6.a(e6Var, "cip", str2, false, 4, null);
                                ih.s sVar3 = ih.s.a;
                            }
                            wh.p.d(n5.c);
                        }
                    } else if (v2 instanceof T2) {
                        n5.a();
                    }
                    break;
                default:
                    wh.p.f(K2.f(), "access$getTAG$cp(...)");
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(Looper looper) {
        super(looper);
        wh.p.g(looper, "looper");
        this.a = new ArrayList();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
    }
}
