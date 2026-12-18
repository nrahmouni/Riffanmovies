package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UrlMediaSource extends MediaSource {
    private final String b;
    private final MediaSource.DeliveryType c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlMediaSource(String str, MediaSource.DeliveryType deliveryType) {
        super(deliveryType, null);
        p.g(str, "url");
        p.g(deliveryType, "deliveryType");
        this.b = str;
        this.c = deliveryType;
    }

    public static /* synthetic */ UrlMediaSource copy$default(UrlMediaSource urlMediaSource, String str, MediaSource.DeliveryType deliveryType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = urlMediaSource.b;
        }
        if ((i & 2) != 0) {
            deliveryType = urlMediaSource.getDeliveryType();
        }
        return urlMediaSource.copy(str, deliveryType);
    }

    public final String component1() {
        return this.b;
    }

    public final MediaSource.DeliveryType component2() {
        return getDeliveryType();
    }

    public final UrlMediaSource copy(String str, MediaSource.DeliveryType deliveryType) {
        p.g(str, "url");
        p.g(deliveryType, "deliveryType");
        return new UrlMediaSource(str, deliveryType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlMediaSource)) {
            return false;
        }
        UrlMediaSource urlMediaSource = (UrlMediaSource) obj;
        return p.b(this.b, urlMediaSource.b) && getDeliveryType() == urlMediaSource.getDeliveryType();
    }

    public MediaSource.DeliveryType getDeliveryType() {
        return this.c;
    }

    public final String getUrl() {
        return this.b;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + getDeliveryType().hashCode();
    }

    public String toString() {
        return "UrlMediaSource(url=" + this.b + ", deliveryType=" + getDeliveryType() + ')';
    }
}
