package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import com.safedk.android.analytics.reporters.b;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ExtensionTag extends VastXmlTag {
    private static final String[] c = {b.b};

    public ExtensionTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    @NonNull
    public String[] getSupportedAttributes() {
        return c;
    }
}
