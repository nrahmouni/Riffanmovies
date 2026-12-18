package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class LinearCreativeTag extends CreativeContentTag {
    private static final String[] i = {"skipoffset"};
    private Float c;
    private List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoClicksTag f68e;
    private String f;
    private EnumMap g;
    private int h;

    public LinearCreativeTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        this.h = -1;
        xmlPullParser.require(2, null, VastTagName.LINEAR);
        int iE = VastXmlTag.e(a("skipoffset"));
        if (iE > -1) {
            a(iE);
        }
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.a(name, VastTagName.DURATION)) {
                    float fE = VastXmlTag.e(VastXmlTag.c(xmlPullParser));
                    if (fE > -1.0f) {
                        setDurationSec(Float.valueOf(fE));
                    }
                } else if (VastXmlTag.a(name, VastTagName.MEDIA_FILES)) {
                    a(e(xmlPullParser));
                } else if (VastXmlTag.a(name, VastTagName.VIDEO_CLICKS)) {
                    a(new VideoClicksTag(xmlPullParser));
                } else if (VastXmlTag.a(name, VastTagName.AD_PARAMETERS)) {
                    setAdParameters(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, VastTagName.TRACKING_EVENTS)) {
                    a(new TrackingEventsTag(xmlPullParser).a());
                } else {
                    VastXmlTag.d(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, VastTagName.LINEAR);
    }

    private void a(List list) {
        this.d = list;
    }

    private static List e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, VastTagName.MEDIA_FILES);
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.a(xmlPullParser.getName(), VastTagName.MEDIA_FILE)) {
                    MediaFileTag mediaFileTag = new MediaFileTag(xmlPullParser);
                    if (mediaFileTag.isValidTag()) {
                        arrayList.add(mediaFileTag);
                    } else {
                        VastLog.d("VastXmlTag", "MediaFile: is not valid. Skipping it.", new Object[0]);
                    }
                }
                VastXmlTag.d(xmlPullParser);
            }
        }
        xmlPullParser.require(3, null, VastTagName.MEDIA_FILES);
        return arrayList;
    }

    @Nullable
    public String getAdParameters() {
        return this.f;
    }

    @Nullable
    public Float getDurationSec() {
        return this.c;
    }

    @Nullable
    public List<MediaFileTag> getMediaFileTagList() {
        return this.d;
    }

    public int getSkipOffsetSec() {
        return this.h;
    }

    @NonNull
    public String[] getSupportedAttributes() {
        return i;
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.g;
    }

    @Nullable
    public VideoClicksTag getVideoClicksTag() {
        return this.f68e;
    }

    public void setAdParameters(@Nullable String str) {
        this.f = str;
    }

    public void setDurationSec(@Nullable Float f) {
        this.c = f;
    }

    private void a(int i2) {
        this.h = i2;
    }

    private void a(EnumMap enumMap) {
        this.g = enumMap;
    }

    private void a(VideoClicksTag videoClicksTag) {
        this.f68e = videoClicksTag;
    }
}
