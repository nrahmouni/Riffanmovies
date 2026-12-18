package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.SessionRepository;
import ih.h;
import kotlin.b;
import wh.p;

/* JADX INFO: compiled from: CommonTokenNumberProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CommonTokenNumberProvider implements TokenNumberProvider {
    private final h number$delegate;

    public CommonTokenNumberProvider(final SessionRepository sessionRepository) {
        p.g(sessionRepository, "sessionRepository");
        this.number$delegate = b.b(new vh.a<Integer>() { // from class: com.unity3d.ads.core.domain.CommonTokenNumberProvider$number$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final Integer m8invoke() {
                return Integer.valueOf(sessionRepository.getHeaderBiddingTokenCounter());
            }
        });
    }

    private final int getNumber() {
        return ((Number) this.number$delegate.getValue()).intValue();
    }

    public int invoke() {
        return getNumber();
    }
}
