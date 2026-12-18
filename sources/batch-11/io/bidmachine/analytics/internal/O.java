package io.bidmachine.analytics.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class O extends io.bidmachine.analytics.internal.e {
    public static final a k = new a(null);
    private d i;
    private final String h = "mimp";
    private final ih.h j = kotlin.b.b(e.a);

    public static final class b implements AppLovinCommunicatorSubscriber {
        public String getCommunicatorId() {
            return "";
        }

        public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        }
    }

    public static final class c implements AppLovinCommunicatorSubscriber {
        private final f a;
        private final ih.h b = kotlin.b.b(a.a);

        public static final class a extends Lambda implements vh.a<String> {
            public static final a a = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final String invoke() {
                return UUID.randomUUID().toString();
            }
        }

        private final String a() {
            return (String) this.b.getValue();
        }

        public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
            Object q0Var;
            try {
                Result.a aVar = Result.Companion;
                if (appLovinCommunicatorMessage != null && wh.p.b("max_revenue_events", appLovinCommunicatorMessage.getTopic())) {
                    Bundle messageData = appLovinCommunicatorMessage.getMessageData();
                    if (messageData == null || messageData.size() <= 0) {
                        this.a.a(new q0("mimp", q0.a.c, null, 4, null));
                        return;
                    }
                    try {
                        this.a.a(s0.a(messageData));
                        q0Var = ih.s.a;
                    } catch (Throwable th) {
                        q0Var = new q0("mimp", q0.a.d, s0.a(th));
                    }
                    Result.constructor-impl(q0Var);
                }
            } catch (Throwable th2) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th2));
            }
        }

        public c(f fVar) {
            this.a = fVar;
        }

        public String getCommunicatorId() {
            return a();
        }
    }

    public static final class d implements AppLovinBroadcastManager.Receiver {
        private volatile boolean a;
        private volatile AppLovinCommunicatorSubscriber b;

        public final void a(boolean z) {
            this.a = z;
        }

        public final void a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
            this.b = appLovinCommunicatorSubscriber;
        }

        public void onReceive(Intent intent, Map<String, ? extends Object> map) {
            AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber;
            if (this.a && (intent instanceof AppLovinCommunicatorMessage) && (appLovinCommunicatorSubscriber = this.b) != null) {
                appLovinCommunicatorSubscriber.onMessageReceived((AppLovinCommunicatorMessage) intent);
            }
        }
    }

    public static final class e extends Lambda implements vh.a<b> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final b invoke() {
            return new b();
        }
    }

    public String a() {
        return this.h;
    }

    public io.bidmachine.analytics.internal.e.b b(Map<String, ? extends Object> map) {
        String string;
        Float fA = a0.a(map.get("revenue"));
        if (fA != null) {
            float fFloatValue = fA.floatValue();
            Object obj = map.get("network_name");
            if (obj != null && (string = obj.toString()) != null) {
                return new io.bidmachine.analytics.internal.e.b(0, fFloatValue, string, 1, null);
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public io.bidmachine.analytics.internal.e.a c(Map<String, ? extends Object> map) {
        String string;
        String upperCase;
        Object obj = map.get("ad_format");
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return null;
        }
        switch (upperCase.hashCode()) {
            case -2053424887:
                if (!upperCase.equals("LEADER")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.b;
            case -1999289321:
                if (upperCase.equals("NATIVE")) {
                    return io.bidmachine.analytics.internal.e.a.e;
                }
                return null;
            case -1372958932:
                if (!upperCase.equals("INTERSTITIAL")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.c;
            case 2374915:
                if (!upperCase.equals("MREC")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.b;
            case 69823676:
                if (!upperCase.equals("INTER")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.c;
            case 543046670:
                if (!upperCase.equals("REWARDED")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.d;
            case 1854800829:
                if (!upperCase.equals("REWARDED_INTERSTITIAL")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.d;
            case 1951953708:
                if (!upperCase.equals("BANNER")) {
                    return null;
                }
                return io.bidmachine.analytics.internal.e.a.b;
            default:
                return null;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    private final AppLovinCommunicatorSubscriber c() {
        return (AppLovinCommunicatorSubscriber) this.j.getValue();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void b(g.a aVar) {
        super.a(aVar);
        d dVar = this.i;
        if (dVar == null) {
            return;
        }
        dVar.a(new c(this));
    }

    public void d(Context context) {
        d dVar = new d();
        AppLovinBroadcastManager.registerReceiver(dVar, new IntentFilter("max_revenue_events"));
        this.i = dVar;
    }

    public void e(Context context) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.a(false);
        }
        AppLovinCommunicator.getInstance(context).unsubscribe(c(), "max_revenue_events");
    }

    public void f(Context context) {
        super.f(context);
        d dVar = this.i;
        if (dVar != null) {
            dVar.a(true);
        }
        AppLovinCommunicator.getInstance(context).subscribe(c(), "max_revenue_events");
    }
}
