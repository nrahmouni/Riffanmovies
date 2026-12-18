package androidx.privacysandbox.ads.adservices.common;

import android.net.Uri;
import wh.p;

/* JADX INFO: compiled from: AdData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AdData {
    private final String metadata;
    private final Uri renderUri;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdData)) {
            return false;
        }
        AdData adData = (AdData) obj;
        return p.b(this.renderUri, adData.renderUri) && p.b(this.metadata, adData.metadata);
    }

    public AdData(Uri uri, String str) {
        p.g(uri, "renderUri");
        p.g(str, "metadata");
        this.renderUri = uri;
        this.metadata = str;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final Uri getRenderUri() {
        return this.renderUri;
    }

    public int hashCode() {
        return (this.renderUri.hashCode() * 31) + this.metadata.hashCode();
    }

    public String toString() {
        return "AdData: renderUri=" + this.renderUri + ", metadata='" + this.metadata + '\'';
    }
}
