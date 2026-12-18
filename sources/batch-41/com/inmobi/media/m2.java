package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m2 extends Handler {
    public f5 a;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        wh.p.g(message, "msg");
        if (u2.e().get()) {
            try {
                int i = message.what;
                int i2 = 3;
                if (i == 1) {
                    if (u2.a.g()) {
                        AdConfig.ImaiConfig imaiConfigC = u2.c();
                        j2 j2VarB = Db.b();
                        if (imaiConfigC == null) {
                            f5 f5Var = this.a;
                            if (f5Var != null) {
                                String strF = u2.f();
                                wh.p.f(strF, "access$getTAG$p(...)");
                                ((g5) f5Var).b(strF, "Unhandled message due to ImaiConfig Null");
                                return;
                            }
                            return;
                        }
                        u2.a(j2VarB.a(imaiConfigC.getMaxEventBatch(), imaiConfigC.getPingInterval()));
                        if (u2.b().isEmpty()) {
                            if (R1.a(j2VarB) == 0) {
                                u2.d().set(false);
                                return;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            sendMessageDelayed(messageObtain, imaiConfigC.getPingInterval() * 1000);
                            return;
                        }
                        f5 f5Var2 = this.a;
                        if (f5Var2 != null) {
                            String strF2 = u2.f();
                            wh.p.f(strF2, "access$getTAG$p(...)");
                            ((g5) f5Var2).a(strF2, "Processing following click batch");
                        }
                        for (i2 i2Var : u2.b()) {
                            wh.p.f(u2.f(), "access$getTAG$p(...)");
                            String str = i2Var.b;
                        }
                        i2 i2Var2 = (i2) u2.b().get(0);
                        Message messageObtain2 = Message.obtain();
                        if (!i2Var2.e) {
                            i2 = 2;
                        }
                        messageObtain2.what = i2;
                        messageObtain2.obj = i2Var2;
                        long jCurrentTimeMillis = System.currentTimeMillis() - i2Var2.g;
                        if (jCurrentTimeMillis < imaiConfigC.getPingInterval() * 1000) {
                            sendMessageDelayed(messageObtain2, ((long) (imaiConfigC.getPingInterval() * 1000)) - jCurrentTimeMillis);
                            return;
                        } else {
                            sendMessage(messageObtain2);
                            return;
                        }
                    }
                    return;
                }
                if (i == 2) {
                    if (p9.a(false) != null) {
                        u2.d().set(false);
                        u2.a(u2.a);
                        return;
                    }
                    Object obj = message.obj;
                    AdConfig.ImaiConfig imaiConfigC2 = u2.c();
                    if ((obj instanceof i2) && imaiConfigC2 != null) {
                        if (((i2) obj).f != 0) {
                            i2 i2Var3 = (i2) obj;
                            long pingCacheExpiry = imaiConfigC2.getPingCacheExpiry();
                            i2Var3.getClass();
                            if (!(System.currentTimeMillis() - i2Var3.h > pingCacheExpiry * ((long) 1000))) {
                                int maxRetries = (imaiConfigC2.getMaxRetries() - ((i2) obj).f) + 1;
                                if (maxRetries == 0) {
                                    f5 f5Var3 = this.a;
                                    if (f5Var3 != null) {
                                        String strF3 = u2.f();
                                        wh.p.f(strF3, "access$getTAG$p(...)");
                                        ((g5) f5Var3).a(strF3, "Pinging click (" + ((i2) obj).b + ") over HTTP");
                                    }
                                } else {
                                    f5 f5Var4 = this.a;
                                    if (f5Var4 != null) {
                                        String strF4 = u2.f();
                                        wh.p.f(strF4, "access$getTAG$p(...)");
                                        ((g5) f5Var4).a(strF4, "Retry attempt #" + maxRetries + " for click (" + ((i2) obj).b + ") over HTTP");
                                    }
                                }
                                new p2(new k2(this), this.a).a((i2) obj);
                                return;
                            }
                        }
                        a((i2) obj);
                        return;
                    }
                    f5 f5Var5 = this.a;
                    if (f5Var5 != null) {
                        String strF5 = u2.f();
                        wh.p.f(strF5, "access$getTAG$p(...)");
                        ((g5) f5Var5).b(strF5, "Unhandled message due to ImaiConfig Null");
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    if (p9.a(false) != null) {
                        u2.d().set(false);
                        u2.a(u2.a);
                        return;
                    }
                    Object obj2 = message.obj;
                    AdConfig.ImaiConfig imaiConfigC3 = u2.c();
                    if ((obj2 instanceof i2) && imaiConfigC3 != null) {
                        if (((i2) obj2).f != 0) {
                            i2 i2Var4 = (i2) obj2;
                            long pingCacheExpiry2 = imaiConfigC3.getPingCacheExpiry();
                            i2Var4.getClass();
                            if (!(System.currentTimeMillis() - i2Var4.h > pingCacheExpiry2 * ((long) 1000))) {
                                int maxRetries2 = (imaiConfigC3.getMaxRetries() - ((i2) obj2).f) + 1;
                                if (maxRetries2 == 0) {
                                    f5 f5Var6 = this.a;
                                    if (f5Var6 != null) {
                                        String strF6 = u2.f();
                                        wh.p.f(strF6, "access$getTAG$p(...)");
                                        ((g5) f5Var6).a(strF6, "Pinging click (" + ((i2) obj2).b + ") in WebView");
                                    }
                                } else {
                                    f5 f5Var7 = this.a;
                                    if (f5Var7 != null) {
                                        String strF7 = u2.f();
                                        wh.p.f(strF7, "access$getTAG$p(...)");
                                        ((g5) f5Var7).b(strF7, "Retry attempt #" + maxRetries2 + " for click (" + ((i2) obj2).b + ") using WebView");
                                    }
                                }
                                new o2(new l2(this), this.a).a((i2) obj2);
                                return;
                            }
                        }
                        a((i2) obj2);
                        return;
                    }
                    f5 f5Var8 = this.a;
                    if (f5Var8 != null) {
                        String strF8 = u2.f();
                        wh.p.f(strF8, "access$getTAG$p(...)");
                        ((g5) f5Var8).b(strF8, "Unhandled message due to ImaiConfig Null");
                        return;
                    }
                    return;
                }
                if (i != 4) {
                    f5 f5Var9 = this.a;
                    if (f5Var9 != null) {
                        String strF9 = u2.f();
                        wh.p.f(strF9, "access$getTAG$p(...)");
                        ((g5) f5Var9).b(strF9, "Unhandled message ( " + message.what + " ) in pingHandler");
                        return;
                    }
                    return;
                }
                Object obj3 = message.obj;
                wh.p.e(obj3, "null cannot be cast to non-null type com.inmobi.ads.core.Click");
                i2 i2Var5 = (i2) obj3;
                f5 f5Var10 = this.a;
                if (f5Var10 != null) {
                    String strF10 = u2.f();
                    wh.p.f(strF10, "access$getTAG$p(...)");
                    ((g5) f5Var10).a(strF10, "Processing click (" + i2Var5.b + ") completed");
                }
                u2.b(u2.a, i2Var5);
                j2 j2VarB2 = Db.b();
                j2VarB2.getClass();
                wh.p.g(i2Var5, "click");
                j2VarB2.a("id = ?", new String[]{String.valueOf(i2Var5.a)});
                u2.b().remove(i2Var5);
                if (!u2.b().isEmpty()) {
                    i2 i2Var6 = (i2) u2.b().get(0);
                    Message messageObtain3 = Message.obtain();
                    if (i2Var6 == null || !i2Var6.e) {
                        i2 = 2;
                    }
                    messageObtain3.what = i2;
                    messageObtain3.obj = i2Var6;
                    sendMessage(messageObtain3);
                    return;
                }
                j2 j2VarB3 = Db.b();
                j2VarB3.getClass();
                if (!(R1.a(j2VarB3) == 0)) {
                    Message messageObtain4 = Message.obtain();
                    messageObtain4.what = 1;
                    sendMessage(messageObtain4);
                } else {
                    f5 f5Var11 = this.a;
                    if (f5Var11 != null) {
                        String strF11 = u2.f();
                        wh.p.f(strF11, "access$getTAG$p(...)");
                        ((g5) f5Var11).a(strF11, "Done processing all clicks!");
                    }
                    u2.d().set(false);
                }
            } catch (Exception e) {
                f5 f5Var12 = this.a;
                if (f5Var12 != null) {
                    String strF12 = u2.f();
                    ((g5) f5Var12).b(strF12, Ed.a(e, j6.a(strF12, "access$getTAG$p(...)", "SDK encountered unexpected error in processing ping; ")));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(Looper looper) {
        super(looper);
        wh.p.g(looper, "looper");
    }

    public final void a(i2 i2Var) {
        f5 f5Var = this.a;
        if (f5Var != null) {
            String strF = u2.f();
            StringBuilder sbA = j6.a(strF, "access$getTAG$p(...)", "Retry attemps exhausted for click (");
            sbA.append(i2Var.b);
            sbA.append(')');
            ((g5) f5Var).a(strF, sbA.toString());
        }
        b(i2Var);
        u2.a.a(i2Var, "RETRY_EXHAUSTED");
        j2 j2VarB = Db.b();
        j2VarB.getClass();
        wh.p.g(i2Var, "click");
        j2VarB.a("id = ?", new String[]{String.valueOf(i2Var.a)});
        u2.b().remove(i2Var);
    }

    public final void b(i2 i2Var) {
        int i;
        int i2;
        int iA0 = jh.b0.a0(u2.b(), i2Var);
        if (-1 != iA0) {
            int pingInterval = 0;
            if (iA0 == u2.b().size() - 1) {
                i = 0;
            } else {
                i = iA0 + 1;
            }
            i2 i2Var2 = (i2) u2.b().get(i);
            Message messageObtain = Message.obtain();
            if (i2Var2.e) {
                i2 = 3;
            } else {
                i2 = 2;
            }
            messageObtain.what = i2;
            messageObtain.obj = i2Var2;
            AdConfig.ImaiConfig imaiConfigC = u2.c();
            if (imaiConfigC != null) {
                pingInterval = imaiConfigC.getPingInterval();
            }
            long j = pingInterval * 1000;
            if (System.currentTimeMillis() - i2Var2.g < j) {
                sendMessageDelayed(messageObtain, j);
            } else {
                sendMessage(messageObtain);
            }
        }
    }
}
