package io.bidmachine.rendering.model;

import android.webkit.MimeTypeMap;
import fi.b0;
import fi.y;
import ih.s;
import io.bidmachine.rendering.internal.i;
import io.bidmachine.util.Utils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class MediaSource {
    public static final Companion Companion = new Companion(null);
    private final DeliveryType a;

    public enum DeliveryType {
        PRELOAD,
        STREAM
    }

    private MediaSource(DeliveryType deliveryType) {
        this.a = deliveryType;
    }

    public static final MediaSource from(String str) {
        return Companion.from(str);
    }

    public static final MediaSource fromBase64(String str) {
        return Companion.fromBase64(str);
    }

    public static final MediaSource fromDefaultSettings(String str) {
        return Companion.fromDefaultSettings(str);
    }

    public static final MediaSource fromUrl(String str) {
        return Companion.fromUrl(str);
    }

    public DeliveryType getDeliveryType() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final MediaSource from(String str) {
            MediaSource mediaSourceFromDefaultSettings = fromDefaultSettings(str);
            if (mediaSourceFromDefaultSettings != null) {
                return mediaSourceFromDefaultSettings;
            }
            MediaSource mediaSourceFromUrl = fromUrl(str);
            if (mediaSourceFromUrl != null) {
                return mediaSourceFromUrl;
            }
            if (str != null) {
                return fromBase64(str);
            }
            return null;
        }

        public final MediaSource fromBase64(String str) {
            if (str == null) {
                return null;
            }
            if (!(!b0.k0(str))) {
                str = null;
            }
            if (str != null) {
                return new Base64MediaSource(str);
            }
            return null;
        }

        public final MediaSource fromDefaultSettings(String str) {
            try {
                String strA = i.a.a(str);
                if (strA != null) {
                    return MediaSource.Companion.fromBase64(strA);
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public final MediaSource fromUrl(String str) {
            String validUrl = Utils.getValidUrl(str);
            if (validUrl == null || b0.k0(validUrl) || !Utils.isHttpUrl(validUrl)) {
                return null;
            }
            DeliveryType deliveryType = DeliveryType.PRELOAD;
            try {
                if (y.x(MimeTypeMap.getFileExtensionFromUrl(validUrl), "m3u8", true)) {
                    deliveryType = DeliveryType.STREAM;
                }
                s sVar = s.a;
            } catch (Throwable unused) {
            }
            return new UrlMediaSource(validUrl, deliveryType);
        }

        public /* synthetic */ Companion(wh.i iVar) {
            this();
        }
    }

    public /* synthetic */ MediaSource(DeliveryType deliveryType, wh.i iVar) {
        this(deliveryType);
    }
}
