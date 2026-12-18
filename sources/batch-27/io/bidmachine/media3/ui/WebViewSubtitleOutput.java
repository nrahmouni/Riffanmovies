package io.bidmachine.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.a {
    private static final float CSS_LINE_HEIGHT = 1.2f;
    private static final String DEFAULT_BACKGROUND_CSS_CLASS = "default_bg";
    private float bottomPaddingFraction;
    private final CanvasSubtitleOutput canvasSubtitleOutput;
    private float defaultTextSize;
    private int defaultTextSizeType;
    private CaptionStyleCompat style;
    private List<Cue> textCues;
    private final WebView webView;

    public class a extends WebView {
        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent me) {
            DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
            return super.dispatchTouchEvent(me);
        }

        @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (1 == 0) {
                setMeasuredDimension(0, 0);
            } else {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    private static int anchorTypeToTranslatePercent(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String convertVerticalTypeToCss(int i) {
        if (i != 1) {
            return i != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] $SwitchMap$android$text$Layout$Alignment;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            $SwitchMap$android$text$Layout$Alignment = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textCues = Collections.emptyList();
        this.style = CaptionStyleCompat.DEFAULT;
        this.defaultTextSize = 0.0533f;
        this.defaultTextSizeType = 0;
        this.bottomPaddingFraction = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.canvasSubtitleOutput = canvasSubtitleOutput;
        a aVar = new a(context, attributeSet);
        this.webView = aVar;
        aVar.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(aVar);
    }

    private static String convertAlignmentToCss(@Nullable Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = b.$SwitchMap$android$text$Layout$Alignment[alignment.ordinal()];
        if (i != 1) {
            return i != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String convertCaptionStyleToCssTextShadow(CaptionStyleCompat captionStyleCompat) {
        int i = captionStyleCompat.edgeType;
        if (i == 1) {
            return Util.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", new Object[]{c.toCssRgba(captionStyleCompat.edgeColor)});
        }
        if (i == 2) {
            return Util.formatInvariant("0.1em 0.12em 0.15em %s", new Object[]{c.toCssRgba(captionStyleCompat.edgeColor)});
        }
        if (i != 3) {
            return i != 4 ? "unset" : Util.formatInvariant("-0.05em -0.05em 0.15em %s", new Object[]{c.toCssRgba(captionStyleCompat.edgeColor)});
        }
        return Util.formatInvariant("0.06em 0.08em 0.15em %s", new Object[]{c.toCssRgba(captionStyleCompat.edgeColor)});
    }

    private static String getBlockShearTransformFunction(Cue cue) {
        float f = cue.shearDegrees;
        if (f == 0.0f) {
            return "";
        }
        int i = cue.verticalType;
        return Util.formatInvariant("%s(%.2fdeg)", new Object[]{(i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f)});
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:26:0x0107 */
    /* JADX WARN: Code duplicated, block: B:29:0x0121 */
    /* JADX WARN: Code duplicated, block: B:30:0x0124 */
    /* JADX WARN: Code duplicated, block: B:33:0x013b */
    /* JADX WARN: Code duplicated, block: B:35:0x013e */
    /* JADX WARN: Code duplicated, block: B:36:0x0140 */
    /* JADX WARN: Code duplicated, block: B:38:0x0144 */
    /* JADX WARN: Code duplicated, block: B:40:0x0147 */
    /* JADX WARN: Code duplicated, block: B:41:0x0149 */
    /* JADX WARN: Code duplicated, block: B:48:0x015b */
    /* JADX WARN: Code duplicated, block: B:52:0x0183 */
    /* JADX WARN: Code duplicated, block: B:58:0x01ac */
    /* JADX WARN: Code duplicated, block: B:62:0x021f */
    /* JADX WARN: Code duplicated, block: B:63:0x023b */
    private void updateWebView() {
        String invariant;
        int iAnchorTypeToTranslatePercent;
        int i;
        float f;
        String invariant2;
        int i2;
        int i3;
        int i5;
        String str;
        String str2;
        int i6;
        String str3;
        String str4;
        int i8;
        SpannedToHtmlConverter.HtmlAndCss htmlAndCssConvert;
        Iterator it;
        SpannedToHtmlConverter.HtmlAndCss htmlAndCss;
        Layout.Alignment alignment;
        String str5;
        boolean z;
        WebViewSubtitleOutput webViewSubtitleOutput = this;
        StringBuilder sb = new StringBuilder();
        int i10 = 0;
        String strConvertTextSizeToCss = webViewSubtitleOutput.convertTextSizeToCss(webViewSubtitleOutput.defaultTextSizeType, webViewSubtitleOutput.defaultTextSize);
        int i11 = 1;
        float f2 = CSS_LINE_HEIGHT;
        sb.append(Util.formatInvariant("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", new Object[]{c.toCssRgba(webViewSubtitleOutput.style.foregroundColor), strConvertTextSizeToCss, Float.valueOf(CSS_LINE_HEIGHT), convertCaptionStyleToCssTextShadow(webViewSubtitleOutput.style)}));
        HashMap map = new HashMap();
        map.put(c.cssAllClassDescendantsSelector(DEFAULT_BACKGROUND_CSS_CLASS), Util.formatInvariant("background-color:%s;", new Object[]{c.toCssRgba(webViewSubtitleOutput.style.backgroundColor)}));
        int i12 = 0;
        while (i12 < webViewSubtitleOutput.textCues.size()) {
            Cue cue = webViewSubtitleOutput.textCues.get(i12);
            float f3 = cue.position;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int iAnchorTypeToTranslatePercent2 = anchorTypeToTranslatePercent(cue.positionAnchor);
            float f5 = cue.line;
            if (f5 != -3.4028235E38f) {
                if (cue.lineType != i11) {
                    Object[] objArr = new Object[i11];
                    objArr[i10] = Float.valueOf(f5 * 100.0f);
                    invariant = Util.formatInvariant("%.2f%%", objArr);
                    iAnchorTypeToTranslatePercent = cue.verticalType == i11 ? -anchorTypeToTranslatePercent(cue.lineAnchor) : anchorTypeToTranslatePercent(cue.lineAnchor);
                } else if (f5 >= 0.0f) {
                    Object[] objArr2 = new Object[i11];
                    objArr2[i10] = Float.valueOf(f5 * f2);
                    invariant = Util.formatInvariant("%.2fem", objArr2);
                    iAnchorTypeToTranslatePercent = i10;
                    i = iAnchorTypeToTranslatePercent;
                } else {
                    Object[] objArr3 = new Object[i11];
                    objArr3[i10] = Float.valueOf(((-f5) - 1.0f) * f2);
                    invariant = Util.formatInvariant("%.2fem", objArr3);
                    iAnchorTypeToTranslatePercent = i10;
                    i = i11;
                }
                f = cue.size;
                if (f != -3.4028235E38f) {
                    Object[] objArr4 = new Object[i11];
                    objArr4[0] = Float.valueOf(f * 100.0f);
                    invariant2 = Util.formatInvariant("%.2f%%", objArr4);
                } else {
                    invariant2 = "fit-content";
                }
                String strConvertAlignmentToCss = convertAlignmentToCss(cue.textAlignment);
                String strConvertVerticalTypeToCss = convertVerticalTypeToCss(cue.verticalType);
                String strConvertTextSizeToCss2 = webViewSubtitleOutput.convertTextSizeToCss(cue.textSizeType, cue.textSize);
                if (cue.windowColorSet) {
                    i2 = cue.windowColor;
                } else {
                    i2 = webViewSubtitleOutput.style.windowColor;
                }
                String cssRgba = c.toCssRgba(i2);
                i3 = iAnchorTypeToTranslatePercent;
                i5 = cue.verticalType;
                str = "right";
                str2 = "left";
                if (i5 != 1) {
                    if (i != 0) {
                        str = "left";
                    }
                    str2 = "top";
                    i6 = 2;
                    str3 = str;
                } else if (i5 != 2) {
                    str3 = i != 0 ? "bottom" : "top";
                    i6 = 2;
                } else {
                    if (i == 0) {
                        str = "left";
                    }
                    str2 = "top";
                    i6 = 2;
                    str3 = str;
                }
                if (i5 != i6 || i5 == 1) {
                    str4 = "height";
                    i8 = i3;
                    i3 = iAnchorTypeToTranslatePercent2;
                } else {
                    str4 = "width";
                    i8 = iAnchorTypeToTranslatePercent2;
                }
                htmlAndCssConvert = SpannedToHtmlConverter.convert(cue.text, getContext().getResources().getDisplayMetrics().density);
                it = map.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str6 = (String) it.next();
                    SpannedToHtmlConverter.HtmlAndCss htmlAndCss2 = htmlAndCssConvert;
                    str5 = (String) map.put(str6, (String) map.get(str6));
                    if (str5 != null || str5.equals(map.get(str6))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Assertions.checkState(z);
                    it = it2;
                    htmlAndCssConvert = htmlAndCss2;
                }
                htmlAndCss = htmlAndCssConvert;
                sb.append(Util.formatInvariant("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", new Object[]{Integer.valueOf(i12), str2, Float.valueOf(f4), str3, invariant, str4, invariant2, strConvertAlignmentToCss, strConvertVerticalTypeToCss, strConvertTextSizeToCss2, cssRgba, Integer.valueOf(i8), Integer.valueOf(i3), getBlockShearTransformFunction(cue)}));
                sb.append(Util.formatInvariant("<span class='%s'>", new Object[]{DEFAULT_BACKGROUND_CSS_CLASS}));
                alignment = cue.multiRowAlignment;
                if (alignment != null) {
                    sb.append(Util.formatInvariant("<span style='display:inline-block; text-align:%s;'>", new Object[]{convertAlignmentToCss(alignment)}));
                    sb.append(htmlAndCss.html);
                    sb.append("</span>");
                } else {
                    sb.append(htmlAndCss.html);
                }
                sb.append("</span>");
                sb.append("</div>");
                i12++;
                f2 = CSS_LINE_HEIGHT;
                i10 = 0;
                webViewSubtitleOutput = this;
                i11 = 1;
            } else {
                Object[] objArr5 = new Object[i11];
                objArr5[i10] = Float.valueOf((1.0f - webViewSubtitleOutput.bottomPaddingFraction) * 100.0f);
                invariant = Util.formatInvariant("%.2f%%", objArr5);
                iAnchorTypeToTranslatePercent = -100;
            }
            i = i10;
            f = cue.size;
            if (f != -3.4028235E38f) {
                Object[] objArr6 = new Object[i11];
                objArr6[0] = Float.valueOf(f * 100.0f);
                invariant2 = Util.formatInvariant("%.2f%%", objArr6);
            } else {
                invariant2 = "fit-content";
            }
            String strConvertAlignmentToCss2 = convertAlignmentToCss(cue.textAlignment);
            String strConvertVerticalTypeToCss2 = convertVerticalTypeToCss(cue.verticalType);
            String strConvertTextSizeToCss3 = webViewSubtitleOutput.convertTextSizeToCss(cue.textSizeType, cue.textSize);
            if (cue.windowColorSet) {
                i2 = cue.windowColor;
            } else {
                i2 = webViewSubtitleOutput.style.windowColor;
            }
            String cssRgba2 = c.toCssRgba(i2);
            i3 = iAnchorTypeToTranslatePercent;
            i5 = cue.verticalType;
            str = "right";
            str2 = "left";
            if (i5 != 1) {
                if (i != 0) {
                    str = "left";
                }
                str2 = "top";
                i6 = 2;
                str3 = str;
            } else if (i5 != 2) {
                if (i != 0) {
                }
                i6 = 2;
            } else {
                if (i == 0) {
                    str = "left";
                }
                str2 = "top";
                i6 = 2;
                str3 = str;
            }
            if (i5 != i6) {
                str4 = "height";
                i8 = i3;
                i3 = iAnchorTypeToTranslatePercent2;
            } else {
                str4 = "height";
                i8 = i3;
                i3 = iAnchorTypeToTranslatePercent2;
            }
            htmlAndCssConvert = SpannedToHtmlConverter.convert(cue.text, getContext().getResources().getDisplayMetrics().density);
            it = map.keySet().iterator();
            while (it.hasNext()) {
                Iterator it3 = it;
                String str7 = (String) it.next();
                SpannedToHtmlConverter.HtmlAndCss htmlAndCss3 = htmlAndCssConvert;
                str5 = (String) map.put(str7, (String) map.get(str7));
                if (str5 != null) {
                    z = true;
                } else {
                    z = true;
                }
                Assertions.checkState(z);
                it = it3;
                htmlAndCssConvert = htmlAndCss3;
            }
            htmlAndCss = htmlAndCssConvert;
            sb.append(Util.formatInvariant("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", new Object[]{Integer.valueOf(i12), str2, Float.valueOf(f4), str3, invariant, str4, invariant2, strConvertAlignmentToCss2, strConvertVerticalTypeToCss2, strConvertTextSizeToCss3, cssRgba2, Integer.valueOf(i8), Integer.valueOf(i3), getBlockShearTransformFunction(cue)}));
            sb.append(Util.formatInvariant("<span class='%s'>", new Object[]{DEFAULT_BACKGROUND_CSS_CLASS}));
            alignment = cue.multiRowAlignment;
            if (alignment != null) {
                sb.append(Util.formatInvariant("<span style='display:inline-block; text-align:%s;'>", new Object[]{convertAlignmentToCss(alignment)}));
                sb.append(htmlAndCss.html);
                sb.append("</span>");
            } else {
                sb.append(htmlAndCss.html);
            }
            sb.append("</span>");
            sb.append("</div>");
            i12++;
            f2 = CSS_LINE_HEIGHT;
            i10 = 0;
            webViewSubtitleOutput = this;
            i11 = 1;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str8 : map.keySet()) {
            sb2.append(str8);
            sb2.append("{");
            sb2.append((String) map.get(str8));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.webView.loadData(Base64.encodeToString(sb.toString().getBytes(k5.c.c), 1), "text/html", "base64");
    }

    public void destroy() {
        this.webView.destroy();
    }

    public void update(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.style = captionStyleCompat;
        this.defaultTextSize = f;
        this.defaultTextSizeType = i;
        this.bottomPaddingFraction = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Cue cue = list.get(i2);
            if (cue.bitmap != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.textCues.isEmpty() || !arrayList2.isEmpty()) {
            this.textCues = arrayList2;
            updateWebView();
        }
        this.canvasSubtitleOutput.update(arrayList, captionStyleCompat, f, i, f2);
        invalidate();
    }

    private String convertTextSizeToCss(int i, float f) {
        float fResolveTextSize = o0.resolveTextSize(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fResolveTextSize == -3.4028235E38f) {
            return "unset";
        }
        return Util.formatInvariant("%.2fpx", new Object[]{Float.valueOf(fResolveTextSize / getContext().getResources().getDisplayMetrics().density)});
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i5) {
        super.onLayout(z, i, i2, i3, i5);
        if (z && !this.textCues.isEmpty()) {
            updateWebView();
        }
    }
}
