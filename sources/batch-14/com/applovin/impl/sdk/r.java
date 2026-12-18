package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import com.applovin.impl.e4;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class r {
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f238b;
    private final MeasurementManager e;
    private final TopicsManager h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f239c = new HashSet();
    private final Object d = new Object();
    private final AtomicReference f = new AtomicReference(new JSONArray());
    private final d g = new d(this, null);

    public class a implements OutcomeReceiver {
        public a() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register impression", exc);
            }
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered impression");
            }
        }
    }

    public class b implements OutcomeReceiver {
        public b() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register click", exc);
            }
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered click");
            }
        }
    }

    public class c implements OutcomeReceiver {
        public c() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register conversion", exc);
            }
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered conversion");
            }
        }
    }

    public class d implements OutcomeReceiver {
        private d() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onResult(GetTopicsResponse getTopicsResponse) {
            List<Topic> topics = getTopicsResponse.getTopics();
            int size = topics.size();
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().d("PrivacySandboxService", size + " topic(s) received");
            }
            JSONArray jSONArray = new JSONArray();
            for (Topic topic : topics) {
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putInt(jSONObject, "id", topic.getTopicId());
                JsonUtils.putLong(jSONObject, "model", topic.getModelVersion());
                JsonUtils.putLong(jSONObject, "taxonomy", topic.getTaxonomyVersion());
                jSONArray.put(jSONObject);
            }
            r.this.f.set(jSONArray);
            r.this.b(((Boolean) r.this.a.a(l4.D6)).booleanValue(), ((Long) r.this.a.a(l4.B6)).longValue());
        }

        public /* synthetic */ d(r rVar, a aVar) {
            this();
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onError(Exception exc) {
            String str;
            Long l = (Long) r.this.a.a(l4.C6);
            boolean z = l.longValue() == -1;
            r.this.a.O();
            if (o.a()) {
                o oVarO = r.this.a.O();
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to retrieve topics");
                if (z) {
                    str = "";
                } else {
                    str = ", retrying in " + l + " ms";
                }
                sb.append(str);
                oVarO.a("PrivacySandboxService", sb.toString(), exc);
            }
            if (z) {
                return;
            }
            r.this.b(((Boolean) r.this.a.a(l4.E6)).booleanValue(), l.longValue());
        }
    }

    private boolean c(String str) {
        synchronized (this.d) {
            if (this.f239c.contains(str)) {
                return false;
            }
            this.f239c.add(str);
            return true;
        }
    }

    public void b(List list) {
        a("register impression", new c1(this, list));
    }

    public r(k kVar) {
        this.a = kVar;
        this.f238b = kVar.q0().a();
        Context contextO = k.o();
        this.e = (MeasurementManager) contextO.getSystemService(MeasurementManager.class);
        this.h = (TopicsManager) contextO.getSystemService(TopicsManager.class);
        if (((Boolean) kVar.a(l4.A6)).booleanValue()) {
            b(((Boolean) kVar.a(l4.D6)).booleanValue(), 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        if (list == null || list.isEmpty() || this.e == null || !e4.e(k.D0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering impression...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.registerSource(Uri.parse((String) it.next()), null, this.f238b, new a());
        }
    }

    public void b(List list, InputEvent inputEvent) {
        a("register click", new e1(this, list, inputEvent));
    }

    public void b(String str) {
        a("register conversion trigger event", new g1(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, long j) {
        a("retrieve topics", new d1(this, z, j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, InputEvent inputEvent) {
        if (list == null || list.isEmpty() || this.e == null || !e4.e(k.D0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering click...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.registerSource(Uri.parse((String) it.next()), inputEvent, this.f238b, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (TextUtils.isEmpty(str) || this.e == null || !e4.e(k.D0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering conversion: " + str);
        }
        this.e.registerTrigger(Uri.parse(str), this.f238b, new c());
    }

    public JSONArray a() {
        return (JSONArray) this.f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, long j) {
        if (this.h == null) {
            return;
        }
        GetTopicsRequest getTopicsRequestBuild = new GetTopicsRequest.Builder().setShouldRecordObservation(z).setAdsSdkName("AppLovin").build();
        if (j > 0) {
            this.a.q0().a(new f6(this.a, true, "getTopics", new f1(this, getTopicsRequestBuild)), r5.b.OTHER, j);
        } else {
            this.h.getTopics(getTopicsRequestBuild, this.f238b, this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(GetTopicsRequest getTopicsRequest) {
        this.h.getTopics(getTopicsRequest, this.f238b, this.g);
    }

    private void a(String str, Runnable runnable) {
        try {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Running operation: " + str);
            }
            runnable.run();
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Failed to run operation: " + str, th);
            }
            if (c(str)) {
                this.a.E().a("PrivacySandboxService", str, th);
            }
        }
    }
}
