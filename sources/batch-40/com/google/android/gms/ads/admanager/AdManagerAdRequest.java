package com.google.android.gms.ads.admanager;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AbstractAdRequestBuilder;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AdManagerAdRequest extends AdRequest {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
    public static final class Builder extends AbstractAdRequestBuilder<Builder> {
        @NonNull
        public final /* bridge */ /* synthetic */ AbstractAdRequestBuilder self() {
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: self, reason: collision with other method in class */
        public Builder m236self() {
            return this;
        }

        @NonNull
        public Builder addCategoryExclusion(@NonNull String str) {
            ((AbstractAdRequestBuilder) this).zza.zzn(str);
            return this;
        }

        @NonNull
        public AdManagerAdRequest build() {
            return new AdManagerAdRequest(this, null);
        }

        @NonNull
        public Builder setPublisherProvidedId(@NonNull String str) {
            ((AbstractAdRequestBuilder) this).zza.zzA(str);
            return this;
        }
    }

    @NonNull
    public Bundle getCustomTargeting() {
        return ((AdRequest) this).zza.zze();
    }

    @NonNull
    public String getPublisherProvidedId() {
        return ((AdRequest) this).zza.zzj();
    }

    public /* synthetic */ AdManagerAdRequest(Builder builder, zza zzaVar) {
        super(builder);
    }
}
