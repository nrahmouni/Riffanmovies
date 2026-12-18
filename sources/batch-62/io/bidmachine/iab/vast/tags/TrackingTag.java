package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import com.safedk.android.analytics.events.MaxEvent;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class TrackingTag extends VastXmlTag {
    private static final String[] c = {MaxEvent.a};

    public TrackingTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return c;
    }
}
