package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.vast.VastExtension;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class AppodealExtensionTag extends ExtensionTag implements VastExtension {
    private final IabElementStyle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final IabElementStyle f98e;
    private final IabElementStyle f;
    private final IabElementStyle g;
    private final IabElementStyle h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final IabElementStyle f99i;
    private final IabElementStyle j;
    private final IabElementStyle k;
    private final PostBannerTag l;
    private Integer m;
    private Integer n;
    private CompanionTag o;
    private Boolean p;
    private Float q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private Integer v;

    public AppodealExtensionTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        IabElementStyle iabElementStyle;
        IabElementStyle iabElementStyle2;
        IabElementStyle iabElementStyle3;
        IabElementStyle iabElementStyle4;
        super(xmlPullParser);
        this.d = new IabElementStyle();
        this.f98e = new IabElementStyle();
        this.f = new IabElementStyle();
        this.g = new IabElementStyle();
        this.h = new IabElementStyle();
        this.f99i = new IabElementStyle();
        this.j = new IabElementStyle();
        this.k = new IabElementStyle();
        this.l = new PostBannerTag();
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        xmlPullParser.require(2, null, "Extension");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.a(name, "Video")) {
                    iabElementStyle = this.d;
                } else if (VastXmlTag.a(name, "LoadingView")) {
                    iabElementStyle = this.j;
                } else if (VastXmlTag.a(name, "Countdown")) {
                    iabElementStyle = this.k;
                } else if (VastXmlTag.a(name, "Progress")) {
                    iabElementStyle = this.h;
                } else if (VastXmlTag.a(name, "ClosableView")) {
                    iabElementStyle = this.g;
                } else if (VastXmlTag.a(name, "Mute")) {
                    iabElementStyle = this.f;
                } else if (VastXmlTag.a(name, "CTA")) {
                    iabElementStyle = this.f98e;
                } else if (VastXmlTag.a(name, "RepeatView")) {
                    iabElementStyle = this.f99i;
                } else if (VastXmlTag.a(name, "Postbanner")) {
                    this.l.parse(xmlPullParser);
                } else if (VastXmlTag.a(name, "Autorotate")) {
                    this.p = Boolean.valueOf(VastXmlTag.b(xmlPullParser));
                } else if (VastXmlTag.a(name, "R1")) {
                    this.t = VastXmlTag.b(xmlPullParser);
                } else if (VastXmlTag.a(name, "R2")) {
                    this.u = VastXmlTag.b(xmlPullParser);
                } else if (VastXmlTag.a(name, "ForceOrientation")) {
                    this.v = VastXmlTag.g(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "CtaText")) {
                    this.f98e.setContent(VastXmlTag.c(xmlPullParser));
                } else {
                    if (VastXmlTag.a(name, "ShowCta")) {
                        iabElementStyle2 = this.f98e;
                    } else if (VastXmlTag.a(name, "ShowMute")) {
                        iabElementStyle2 = this.f;
                    } else if (VastXmlTag.a(name, "ShowCompanion")) {
                        this.l.setVisible(VastXmlTag.b(xmlPullParser));
                    } else if (VastXmlTag.a(name, "CompanionCloseTime")) {
                        int iF = VastXmlTag.f(VastXmlTag.c(xmlPullParser));
                        if (iF > -1) {
                            this.l.setCloseTimeSec(iF);
                        }
                    } else if (VastXmlTag.a(name, "Muted")) {
                        this.r = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "VideoClickable")) {
                        this.s = VastXmlTag.b(xmlPullParser);
                    } else {
                        if (VastXmlTag.a(name, "CtaXPosition")) {
                            iabElementStyle3 = this.f98e;
                        } else {
                            if (VastXmlTag.a(name, "CtaYPosition")) {
                                iabElementStyle4 = this.f98e;
                            } else if (VastXmlTag.a(name, "CloseXPosition")) {
                                iabElementStyle3 = this.g;
                            } else if (VastXmlTag.a(name, "CloseYPosition")) {
                                iabElementStyle4 = this.g;
                            } else if (VastXmlTag.a(name, "MuteXPosition")) {
                                iabElementStyle3 = this.f;
                            } else if (VastXmlTag.a(name, "MuteYPosition")) {
                                iabElementStyle4 = this.f;
                            } else if (VastXmlTag.a(name, "AssetsColor")) {
                                Integer numC = VastXmlTag.c(VastXmlTag.c(xmlPullParser));
                                if (numC != null) {
                                    this.m = numC;
                                }
                            } else if (VastXmlTag.a(name, "AssetsBackgroundColor")) {
                                Integer numC2 = VastXmlTag.c(VastXmlTag.c(xmlPullParser));
                                if (numC2 != null) {
                                    this.n = numC2;
                                }
                            } else if (VastXmlTag.a(name, "Companion")) {
                                CompanionTag companionTag = new CompanionTag(xmlPullParser);
                                if (companionTag.isValidTag() && companionTag.hasCreative()) {
                                    this.o = companionTag;
                                }
                            } else if (VastXmlTag.a(name, "CloseTime")) {
                                String strC = VastXmlTag.c(xmlPullParser);
                                if (strC != null) {
                                    this.q = Float.valueOf(Float.parseFloat(strC));
                                }
                            } else if (VastXmlTag.a(name, "ShowProgress")) {
                                iabElementStyle2 = this.h;
                            } else {
                                VastXmlTag.d(xmlPullParser);
                            }
                            iabElementStyle4.setVerticalPosition(VastXmlTag.i(VastXmlTag.c(xmlPullParser)));
                        }
                        iabElementStyle3.setHorizontalPosition(VastXmlTag.h(VastXmlTag.c(xmlPullParser)));
                    }
                    iabElementStyle2.setVisible(Boolean.valueOf(VastXmlTag.b(xmlPullParser)));
                }
                VastXmlTag.a(xmlPullParser, iabElementStyle);
            }
        }
        xmlPullParser.require(3, null, "Extension");
    }

    @Nullable
    public Integer getAssetsBackgroundColor() {
        return this.n;
    }

    @Nullable
    public Integer getAssetsColor() {
        return this.m;
    }

    @NonNull
    public IabElementStyle getCloseStyle() {
        return this.g;
    }

    @Nullable
    public Float getCloseTimeSec() {
        return this.q;
    }

    @Nullable
    public CompanionTag getCompanionTag() {
        return this.o;
    }

    @NonNull
    public IabElementStyle getCountDownStyle() {
        return this.k;
    }

    @NonNull
    public IabElementStyle getCtaStyle() {
        return this.f98e;
    }

    @Nullable
    public Integer getForceOrientation() {
        return this.v;
    }

    @NonNull
    public IabElementStyle getLoadingStyle() {
        return this.j;
    }

    @NonNull
    public IabElementStyle getMuteStyle() {
        return this.f;
    }

    @NonNull
    public PostBannerTag getPostBannerTag() {
        return this.l;
    }

    @NonNull
    public IabElementStyle getProgressStyle() {
        return this.h;
    }

    @NonNull
    public IabElementStyle getRepeatStyle() {
        return this.f99i;
    }

    @NonNull
    public IabElementStyle getVideoStyle() {
        return this.d;
    }

    @Nullable
    public Boolean isAutoRotate() {
        return this.p;
    }

    public boolean isMuted() {
        return this.r;
    }

    public boolean isR1() {
        return this.t;
    }

    public boolean isR2() {
        return this.u;
    }

    public boolean isVideoClickable() {
        return this.s;
    }
}
