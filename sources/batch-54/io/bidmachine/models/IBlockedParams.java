package io.bidmachine.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface IBlockedParams<SelfType> {
    SelfType addBlockedAdvertiserDomain(@NonNull String str);

    SelfType addBlockedAdvertiserIABCategory(@NonNull String str);

    SelfType addBlockedApplication(@NonNull String str);
}
