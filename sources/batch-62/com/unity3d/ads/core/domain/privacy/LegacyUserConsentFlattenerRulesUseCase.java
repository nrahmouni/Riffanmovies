package com.unity3d.ads.core.domain.privacy;

import com.safedk.android.analytics.events.MaxEvent;
import com.unity3d.services.core.misc.JsonFlattenerRules;
import jh.r;
import jh.s;

/* JADX INFO: compiled from: LegacyUserConsentFlattenerRulesUseCase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class LegacyUserConsentFlattenerRulesUseCase implements FlattenerRulesUseCase {
    public JsonFlattenerRules invoke() {
        return new JsonFlattenerRules(s.m(new String[]{"privacy", "unity", "pipl"}), r.b("value"), s.m(new String[]{MaxEvent.b, "exclude", "pii", "nonBehavioral", "nonbehavioral"}));
    }
}
