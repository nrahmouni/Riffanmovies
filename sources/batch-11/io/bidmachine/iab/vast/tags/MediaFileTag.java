package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MediaFileTag extends VastXmlTag {
    private static final String[] c = {"delivery", "type", "width", "height", "codec", "id", "bitrate", "minBitrate", "maxBitrate", "scalable", "maintainAspectRatio", "apiFramework"};

    public MediaFileTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    @Nullable
    public String getApiFramework() {
        return a("apiFramework");
    }

    public int getHeight() {
        return b("height");
    }

    @NonNull
    public String[] getSupportedAttributes() {
        return c;
    }

    @Nullable
    public String getType() {
        return a("type");
    }

    public int getWidth() {
        return b("width");
    }

    public boolean isTextSupported() {
        return true;
    }

    public boolean isValidTag() {
        return (TextUtils.isEmpty(a("type")) || TextUtils.isEmpty(a("width")) || TextUtils.isEmpty(a("height")) || TextUtils.isEmpty(getText())) ? false : true;
    }
}
