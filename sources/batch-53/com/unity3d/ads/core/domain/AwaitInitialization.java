package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.InitializationState;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import mh.c;

/* JADX INFO: compiled from: AwaitInitialization.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface AwaitInitialization {

    /* JADX INFO: compiled from: AwaitInitialization.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(AwaitInitialization awaitInitialization, long j, c cVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 1) != 0) {
                j = TimestampAdjuster.MODE_NO_OFFSET;
            }
            return awaitInitialization.invoke(j, cVar);
        }
    }

    Object invoke(long j, c<? super InitializationState> cVar);
}
