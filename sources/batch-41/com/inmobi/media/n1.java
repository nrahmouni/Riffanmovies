package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n1 extends Handler {
    public final WeakReference a;
    public final m1 b;

    public final void a() {
        try {
            sendEmptyMessage(1);
        } catch (Exception unused) {
            r1 r1Var = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(Looper looper, r1 r1Var) {
        super(looper);
        wh.p.g(looper, "looper");
        wh.p.g(r1Var, "assetStore");
        this.a = new WeakReference(r1Var);
        this.b = new m1(this);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        wh.p.g(message, "msg");
        try {
            if (r1.m.get()) {
                r1 r1Var = (r1) this.a.get();
                int i = message.what;
                if (i == 1) {
                    if (r1Var != null) {
                        AdConfig.AssetCacheConfig assetCacheConfig = r1.c;
                        if (assetCacheConfig == null) {
                            LinkedHashMap linkedHashMap = K2.a;
                            Config configA = I2.a("ads", Kb.b(), null);
                            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
                            assetCacheConfig = ((AdConfig) configA).getAssetCacheConfig();
                        }
                        ArrayList<j> arrayListB = Db.a().b();
                        if (arrayListB.isEmpty()) {
                            wh.p.f("r1", "access$getTAG$p(...)");
                            r1.d();
                            return;
                        }
                        wh.p.f("r1", "access$getTAG$p(...)");
                        j jVar = (j) arrayListB.get(0);
                        for (j jVar2 : arrayListB) {
                            if (!r1.k.containsKey(jVar.b)) {
                                jVar = jVar2;
                                break;
                            }
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        long jCurrentTimeMillis = System.currentTimeMillis() - jVar.e;
                        try {
                            if (jCurrentTimeMillis < assetCacheConfig.getRetryInterval() * 1000) {
                                sendMessageDelayed(messageObtain, ((long) (assetCacheConfig.getRetryInterval() * 1000)) - jCurrentTimeMillis);
                            } else if (r1.k.containsKey(jVar.b)) {
                                sendMessageDelayed(messageObtain, assetCacheConfig.getRetryInterval() * 1000);
                            } else {
                                wh.p.f("r1", "access$getTAG$p(...)");
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 2;
                                messageObtain2.obj = jVar.b;
                                sendMessage(messageObtain2);
                            }
                            return;
                        } catch (Exception unused) {
                            r1 r1Var2 = r1.a;
                            wh.p.f("r1", "access$getTAG$p(...)");
                            return;
                        }
                    }
                    return;
                }
                if (i != 2) {
                    if (i == 3) {
                        a();
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    if (r1Var != null) {
                        Object obj = message.obj;
                        j jVar3 = obj instanceof j ? (j) obj : null;
                        if (jVar3 != null) {
                            k1 k1VarA = Db.a();
                            k1VarA.getClass();
                            wh.p.g(jVar3, "asset");
                            k1VarA.a("id = ?", new String[]{String.valueOf(jVar3.a)});
                        }
                    }
                    a();
                    return;
                }
                if (r1Var != null) {
                    Object obj2 = message.obj;
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str == null) {
                        return;
                    }
                    j jVarB = Db.a().b(str);
                    if (jVarB == null) {
                        a();
                        return;
                    }
                    if (jVarB.a()) {
                        wh.p.f("r1", "access$getTAG$p(...)");
                        try {
                            sendEmptyMessage(3);
                        } catch (Exception unused2) {
                            r1 r1Var3 = r1.a;
                            wh.p.f("r1", "access$getTAG$p(...)");
                        }
                        r1Var.a(jVarB, (byte) -1);
                        return;
                    }
                    AdConfig.AssetCacheConfig assetCacheConfig2 = r1.c;
                    if (assetCacheConfig2 != null) {
                        assetCacheConfig2.getMaxRetries();
                    }
                    if (jVarB.d <= 0) {
                        jVarB.l = (byte) 6;
                        r1Var.a(jVarB, (byte) 6);
                        try {
                            Message messageObtain3 = Message.obtain();
                            messageObtain3.what = 4;
                            messageObtain3.obj = jVarB;
                            sendMessage(messageObtain3);
                            return;
                        } catch (Exception unused3) {
                            r1 r1Var4 = r1.a;
                            wh.p.f("r1", "access$getTAG$p(...)");
                            return;
                        }
                    }
                    if (p9.a(false) != null) {
                        r1Var.a(jVarB, jVarB.l);
                        r1.d();
                        return;
                    } else if (r1.a(jVarB, this.b)) {
                        wh.p.f("r1", "access$getTAG$p(...)");
                        wh.p.f("r1", "access$getTAG$p(...)");
                        return;
                    } else {
                        wh.p.f("r1", "access$getTAG$p(...)");
                        a();
                        return;
                    }
                }
                return;
                r1 r1Var5 = r1.a;
                wh.p.f("r1", "access$getTAG$p(...)");
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        } catch (Exception e) {
            r1 r1Var6 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
            w5 w5Var2 = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
