package com.inmobi.unifiedId;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import b7.a;
import b7.b;
import b7.c;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.Jc;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.Nc;
import com.inmobi.media.Pc;
import com.inmobi.media.V4;
import com.inmobi.media.ca;
import com.inmobi.media.d6;
import com.inmobi.media.e6;
import com.inmobi.media.ic;
import com.inmobi.media.mc;
import com.inmobi.media.u5;
import com.inmobi.media.y4;
import ih.s;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class InMobiUnifiedIdService {
    public static final InMobiUnifiedIdService INSTANCE = new InMobiUnifiedIdService();
    public static final AtomicBoolean a = new AtomicBoolean();

    /* JADX WARN: Code duplicated, block: B:30:0x005f */
    /* JADX WARN: Code duplicated, block: B:32:0x0063 */
    /* JADX WARN: Code duplicated, block: B:35:0x006e */
    /* JADX WARN: Code duplicated, block: B:36:0x0072 */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 */
    /* JADX WARN: Code duplicated, block: B:44:0x0086 */
    /* JADX WARN: Code duplicated, block: B:48:0x008f */
    /* JADX WARN: Code duplicated, block: B:50:0x0092 */
    /* JADX WARN: Code duplicated, block: B:52:0x009a */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:68:0x007b */
    /* JADX WARN: Code duplicated, block: B:75:? */
    public static final void a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        boolean z;
        JSONArray jSONArray;
        boolean z2;
        p.f("InMobiUnifiedIdService", "TAG");
        JSONObject jSONObjectB = u5.b();
        if (jSONObjectB != null) {
            try {
                JSONArray jSONArray2 = jSONObjectB.has("ufids") ? jSONObjectB.getJSONArray("ufids") : null;
                if (jSONArray2 != null && jSONArray2.length() != 0) {
                    p.g(jSONObjectB, "ufids");
                    try {
                        if (jSONObjectB.has("ufids")) {
                            JSONArray jSONArray3 = jSONObjectB.getJSONArray("ufids");
                            int length = jSONArray3.length();
                            z = true;
                            for (int i = 0; i < length; i++) {
                                try {
                                    z &= System.currentTimeMillis() <= jSONArray3.getJSONObject(i).getLong("expiry");
                                } catch (JSONException unused) {
                                    Objects.toString(jSONObjectB);
                                    if (!z) {
                                        JSONObject jSONObject = Nc.a;
                                        if (inMobiUnifiedIdInterface != null) {
                                            Nc.b.add(inMobiUnifiedIdInterface);
                                        }
                                        if (Nc.b()) {
                                            Objects.toString(inMobiUnifiedIdInterface);
                                            return;
                                        } else {
                                            Nc.d();
                                            return;
                                        }
                                    }
                                    if (inMobiUnifiedIdInterface != null) {
                                        if (jSONObjectB == null) {
                                            try {
                                                if (jSONObjectB.has("ufids")) {
                                                    jSONArray = jSONObjectB.getJSONArray("ufids");
                                                } else {
                                                    jSONArray = null;
                                                }
                                                if (jSONArray != null) {
                                                }
                                            } catch (JSONException unused2) {
                                            }
                                        }
                                        if (z2) {
                                            Pc.a(inMobiUnifiedIdInterface, jSONObjectB, null);
                                            return;
                                        }
                                        if (a.get()) {
                                            Pc.a(inMobiUnifiedIdInterface, null, new Error("Push api needs to called prior to fetch"));
                                            return;
                                        }
                                        Nc.b.add(inMobiUnifiedIdInterface);
                                        if (Nc.b()) {
                                            Objects.toString(inMobiUnifiedIdInterface);
                                        } else {
                                            Nc.d();
                                        }
                                    }
                                }
                            }
                        } else {
                            z = true;
                        }
                    } catch (JSONException unused3) {
                        z = true;
                    }
                    if (!z) {
                        JSONObject jSONObject2 = Nc.a;
                        if (inMobiUnifiedIdInterface != null) {
                            Nc.b.add(inMobiUnifiedIdInterface);
                        }
                        if (Nc.b()) {
                            Objects.toString(inMobiUnifiedIdInterface);
                            return;
                        } else {
                            Nc.d();
                            return;
                        }
                    }
                }
            } catch (JSONException unused4) {
            }
        }
        if (inMobiUnifiedIdInterface != null) {
            if (jSONObjectB == null) {
                try {
                    if (jSONObjectB.has("ufids")) {
                        jSONArray = jSONObjectB.getJSONArray("ufids");
                    } else {
                        jSONArray = null;
                    }
                    z2 = jSONArray != null || jSONArray.length() == 0;
                } catch (JSONException unused5) {
                }
            }
            if (z2) {
                Pc.a(inMobiUnifiedIdInterface, jSONObjectB, null);
                return;
            }
            if (a.get()) {
                Pc.a(inMobiUnifiedIdInterface, null, new Error("Push api needs to called prior to fetch"));
                return;
            }
            Nc.b.add(inMobiUnifiedIdInterface);
            if (Nc.b()) {
                Objects.toString(inMobiUnifiedIdInterface);
            } else {
                Nc.d();
            }
        }
    }

    @VisibleForTesting(otherwise = 5)
    public static /* synthetic */ void isPushCalled$annotations() {
    }

    public static final void fetchUnifiedIds(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        p.f("InMobiUnifiedIdService", "TAG");
        if (Kb.q()) {
            Kb.a(new c(inMobiUnifiedIdInterface));
        } else {
            p.f("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    @WorkerThread
    public static final void fetchUnifiedIdsInternal$media_release(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        p.f("InMobiUnifiedIdService", "TAG");
        HashMap map = new HashMap();
        ic icVar = ic.a;
        ic.b("FetchApiInvoked", map, mc.a);
        LinkedHashMap linkedHashMap = K2.a;
        boolean zIsEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().isEnabled();
        if (!zIsEnabled) {
            reset();
        }
        if (!zIsEnabled) {
            p.f("InMobiUnifiedIdService", "TAG");
            Pc.a(inMobiUnifiedIdInterface, null, new Error("UnifiedId Service not enabled, please connect with your respective partner manager"));
            return;
        }
        Boolean boolC = Jc.a.c();
        boolean zBooleanValue = boolC != null ? boolC.booleanValue() : true;
        if (zBooleanValue) {
            reset();
        }
        if (zBooleanValue) {
            p.f("InMobiUnifiedIdService", "TAG");
            Pc.a(inMobiUnifiedIdInterface, null, new Error("User has opted out for tracking"));
            return;
        }
        Boolean bool = ca.b;
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            Context contextD = Kb.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "user_info_store");
                p.g("user_age_restricted", "key");
                ca.b = Boolean.valueOf(e6VarA.a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = ca.b;
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            }
        }
        if (zBooleanValue2) {
            p.f("InMobiUnifiedIdService", "TAG");
            Pc.a(inMobiUnifiedIdInterface, null, new Error("User has age restriction"));
            return;
        }
        synchronized (Nc.class) {
            if (Nc.b()) {
                if (inMobiUnifiedIdInterface != null) {
                    Nc.b.add(inMobiUnifiedIdInterface);
                }
                if (Nc.b()) {
                    Objects.toString(inMobiUnifiedIdInterface);
                } else {
                    Nc.d();
                }
            } else {
                a(inMobiUnifiedIdInterface);
            }
            s sVar = s.a;
        }
    }

    public static final void push(InMobiUserDataModel inMobiUserDataModel) {
        p.f("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        if (Kb.q()) {
            Kb.a(new b(inMobiUserDataModel));
        } else {
            p.f("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public static final void reset() {
        p.f("InMobiUnifiedIdService", "TAG");
        if (Kb.q()) {
            Kb.a(new a());
        } else {
            p.f("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public final AtomicBoolean isPushCalled() {
        return a;
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        fetchUnifiedIdsInternal$media_release(inMobiUnifiedIdInterface);
    }

    public static final void a(InMobiUserDataModel inMobiUserDataModel) {
        boolean zBooleanValue;
        InMobiUserDataModel inMobiUserDataModel2;
        p.f("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        LinkedHashMap linkedHashMap = K2.a;
        boolean zIsEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().isEnabled();
        if (!zIsEnabled) {
            reset();
        }
        if (!zIsEnabled) {
            p.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        Boolean boolC = Jc.a.c();
        boolean zBooleanValue2 = boolC != null ? boolC.booleanValue() : true;
        if (zBooleanValue2) {
            reset();
        }
        if (zBooleanValue2) {
            p.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        Boolean bool = ca.b;
        boolean zB = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context contextD = Kb.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "user_info_store");
                p.g("user_age_restricted", "key");
                ca.b = Boolean.valueOf(e6VarA.a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = ca.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (zBooleanValue) {
            p.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        InMobiUserDataModel inMobiUserDataModel3 = y4.a;
        if (inMobiUserDataModel == null && y4.a == null) {
            zB = true;
        } else if (inMobiUserDataModel != null && (inMobiUserDataModel2 = y4.a) != null) {
            zB = p.b(inMobiUserDataModel, inMobiUserDataModel2);
        }
        if (zB && a.get()) {
            p.f("InMobiUnifiedIdService", "TAG");
            p.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        synchronized (y4.class) {
            Objects.toString(y4.a);
            Objects.toString(inMobiUserDataModel);
            y4.a = inMobiUserDataModel;
        }
        a.set(true);
        Nc.c();
    }

    public static final void a() {
        p.f("InMobiUnifiedIdService", "TAG");
        a.set(false);
        synchronized (y4.class) {
            Objects.toString(y4.a);
            y4.a = null;
        }
        Nc.e();
        u5.b(null);
        u5.a(null);
        u5.d = false;
        u5.c = false;
    }
}
