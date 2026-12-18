package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.vast.VastLog;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class PostBannerTag extends VastXmlTag {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f48g;
    private final IabElementStyle c = new IabElementStyle();
    private final IabElementStyle d = new IabElementStyle();
    private final IabElementStyle e = new IabElementStyle();
    private final IabElementStyle f = new IabElementStyle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f49h = 0.0f;
    private float i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f50j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51k = false;
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;

    public void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        IabElementStyle iabElementStyle;
        xmlPullParser.require(2, null, "Postbanner");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                try {
                    String name = xmlPullParser.getName();
                    if (VastXmlTag.a(name, "CloseTime")) {
                        String strC = VastXmlTag.c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC)) {
                            this.f49h = Float.parseFloat(strC);
                        }
                    } else if (VastXmlTag.a(name, "Duration")) {
                        String strC2 = VastXmlTag.c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC2)) {
                            this.i = Float.parseFloat(strC2);
                        }
                    } else if (VastXmlTag.a(name, "ClosableView")) {
                        iabElementStyle = this.c;
                        VastXmlTag.a(xmlPullParser, iabElementStyle);
                    } else if (VastXmlTag.a(name, "Countdown")) {
                        iabElementStyle = this.d;
                        VastXmlTag.a(xmlPullParser, iabElementStyle);
                    } else if (VastXmlTag.a(name, "LoadingView")) {
                        iabElementStyle = this.e;
                        VastXmlTag.a(xmlPullParser, iabElementStyle);
                    } else if (VastXmlTag.a(name, "Progress")) {
                        iabElementStyle = this.f;
                        VastXmlTag.a(xmlPullParser, iabElementStyle);
                    } else if (VastXmlTag.a(name, "UseNativeClose")) {
                        this.l = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "IgnoresSafeAreaLayoutGuide")) {
                        this.f51k = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "ProductLink")) {
                        this.f48g = VastXmlTag.c(xmlPullParser);
                    } else if (VastXmlTag.a(name, "R1")) {
                        this.m = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "R2")) {
                        this.n = VastXmlTag.b(xmlPullParser);
                    } else {
                        VastXmlTag.d(xmlPullParser);
                    }
                } catch (Throwable th) {
                    VastLog.e("VastXmlTag", th);
                }
            }
        }
        xmlPullParser.require(3, null, "Postbanner");
    }

    @NonNull
    public IabElementStyle getCloseStyle() {
        return this.c;
    }

    public float getCloseTimeSec() {
        return this.f49h;
    }

    @NonNull
    public IabElementStyle getCountDownStyle() {
        return this.d;
    }

    public float getDurationSec() {
        return this.i;
    }

    @NonNull
    public IabElementStyle getLoadingStyle() {
        return this.e;
    }

    @Nullable
    public String getProductLink() {
        return this.f48g;
    }

    @NonNull
    public IabElementStyle getProgressStyle() {
        return this.f;
    }

    public boolean isForceUseNativeClose() {
        return this.l;
    }

    public boolean isIgnoreSafeArea() {
        return this.f51k;
    }

    public boolean isR1() {
        return this.m;
    }

    public boolean isR2() {
        return this.n;
    }

    public boolean isVisible() {
        return this.f50j;
    }

    public void setCloseTimeSec(int i) {
        this.f49h = i;
    }

    public void setVisible(boolean z) {
        this.f50j = z;
    }
}
