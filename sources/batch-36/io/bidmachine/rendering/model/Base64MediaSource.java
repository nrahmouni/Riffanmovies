package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Base64MediaSource extends MediaSource {
    private final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Base64MediaSource(String str) {
        super(MediaSource.DeliveryType.PRELOAD, null);
        p.g(str, "base64");
        this.b = str;
    }

    public static /* synthetic */ Base64MediaSource copy$default(Base64MediaSource base64MediaSource, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = base64MediaSource.b;
        }
        return base64MediaSource.copy(str);
    }

    public final String component1() {
        return this.b;
    }

    public final Base64MediaSource copy(String str) {
        p.g(str, "base64");
        return new Base64MediaSource(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Base64MediaSource) && p.b(this.b, ((Base64MediaSource) obj).b);
    }

    public final String getBase64() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Base64MediaSource(base64=" + this.b + ')';
    }
}
