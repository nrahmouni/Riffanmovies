package com.fyber.inneractive.sdk.topics;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.os.OutcomeReceiver;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a implements OutcomeReceiver {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        IAlog.a("%sTopic Experienced an error, and did not return successfully: %s", new Object[]{IAlog.a(b.class), ((Exception) th).getMessage()});
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Object obj) {
        GetTopicsResponse getTopicsResponse = (GetTopicsResponse) obj;
        b bVar = this.a;
        if (bVar.a) {
            List<Topic> topics = getTopicsResponse.getTopics();
            if (topics.isEmpty()) {
                IAlog.a("Topic results returned empty", new Object[0]);
            } else {
                bVar.f = new ArrayList();
                for (int i = 0; i < topics.size(); i++) {
                    IAlog.a("Topic returned %s", new Object[]{topics.get(i).toString()});
                    bVar.f.add(topics.get(i));
                }
            }
        }
        if (this.a.b && IAConfigManager.c()) {
            b bVar2 = this.a;
            List encryptedTopics = getTopicsResponse.getEncryptedTopics();
            bVar2.getClass();
            if (encryptedTopics.isEmpty()) {
                IAlog.a("EncryptedTopic results returned empty", new Object[0]);
                return;
            }
            bVar2.e = new ArrayList();
            for (int i2 = 0; i2 < encryptedTopics.size(); i2++) {
                IAlog.a("EncryptedTopic returned %s", new Object[]{((EncryptedTopic) encryptedTopics.get(i2)).toString()});
                bVar2.e.add((EncryptedTopic) encryptedTopics.get(i2));
            }
        }
    }
}
