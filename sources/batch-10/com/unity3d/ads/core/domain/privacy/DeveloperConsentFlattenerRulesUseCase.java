package com.unity3d.ads.core.domain.privacy;

import com.unity3d.services.core.misc.JsonFlattenerRules;
import jh.r;
import jh.s;

/* JADX INFO: compiled from: DeveloperConsentFlattenerRulesUseCase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DeveloperConsentFlattenerRulesUseCase implements FlattenerRulesUseCase {
    public JsonFlattenerRules invoke() {
        return new JsonFlattenerRules(s.m(new String[]{"privacy", "gdpr", "pipl", "user"}), r.b("value"), s.m(new String[]{"ts"}));
    }
}
