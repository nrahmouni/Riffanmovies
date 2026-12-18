package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.http.SslError;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import androidx.annotation.RequiresApi;
import com.google.protobuf.ByteString;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class hh extends WebViewClient implements bb.e, ck {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f108 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f109;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f110;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f111;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WebViewClient f112;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private WebViewClient f113;

    static {
        char[] cArr = new char[1031];
        ByteBuffer.wrap("\u0000Wd\\È\u0010,ý\u0090\u008dõxY!½Ì!¤\u0086hê_N\u001d²Ø\u0016¡{{ß4Cÿ§»\fcpOÔ\u001b8ß\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lênN\u0011²à\u0016\u008c{mß#Cõ§§\fgpIÔT8Þ\u009c\u008e\u0001pe-Éý-®\u0092LöJZ\u0010¾Ü\"\u0095\u0087Ië=O÷³\u009e\u0018v|Qà:DÀ¨\u0089\rEq3Õý9«\u009e-\u0002Kf\u0005ÊÜ.À\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lêuN\u0001²Å\u0016\u0082{wß9CÓ§¥\fkp^Ô\u001a8Ù\u009cÆ\u0001le0Éþ-¿\u0092oöXZ:¾Ø\"\u0082\u0087Rë+Oû³¯\u0018a|hà\u0004DÃ¨¤\rNq;Õ÷9¥\u009ek\u0002Yf_ÊÅ.\u009b\u0093N÷r.©J§æì\u0002(¾zÛÑwÓ\u0093\r\u000f\u0004¨\u0080Ä\u0082`ý\u009c\f8`U\u0081ñÏm\u0019\u0089K\"\u008b^¥ú¸\u00162²b/\u009cKÁç\u0011\u0003B¼ Ø¦tü\u00900\fy©¥ÅÑa\u001b\u009dr6\u009aR½ÎÖj,\u0086e#©_ßû\u0011\u0017G°Á, Hþä-\u0000p½«ÙÄu\f\u0091\b\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lêuN\u0001²Å\u0016\u0082{wß9CÓ§¥\fkp^Ô\u001a8Ù\u009cÆ\u0001le0Éþ-¿\u0092oöXZ:¾Ø\"\u0082\u0087Rë+Oû³¯\u0018a|hà\u0004DÃ¨¤\rNq;Õ÷9¥\u009ek\u0002Yf_ÊÂ.\u008c\u0093S÷.[ñ¿¾$r\u0088\u0016H\u0082,\u008c\u0080Çd\u0003ØQ½ú\u0011øõ&i/Î«¢©\u0006Öú'^K3ª\u0097ä\u000b2ï`D 8\u008e\u009c\u0093p\u0005ÔOI\u0088-þ\u00811ehÚ\u0097¾\u008f\u0012Óö\u001bjTÏ\u0082£ú\u0097\u001aó\u0014__»\u009b\u0007ÉbbÎ`*¾¶·\u00113}1ÙN%¿\u0081Óì2H|Ôª0ø\u009b8ç\u0016C\u000b¯\u009d\u000b×\u0096\u0010òf^©ºð\u0005\u001aa\nÍD)\u0098µË\u0010\u0017|cØ©\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lênN\u0011²à\u0016\u008c{mß#Cõ§§\fgpIÔT8Â\u009c\u0088\u0001Se7Éð-®\u0092QöYZ\u0006¾Á\"\u0092\u0087Rë:O÷\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lênN\u0011²à\u0016\u008c{mß#Cõ§§\fgpIÔT8Þ\u009c\u008e\u0001pe-Éý-®\u0092JöRZ\u0001¾Ë\"\u0095\u0087Cë<Oâ³¿\u0018V|Xà\u0007DÚ¨\u008d\rRq.A\u0012%\u001c\u0089Wm\u0093ÑÁ´j\u0018hü¶`¿Ç;«9\u000fFó·WÛ::\u009et\u0002¢æðM01\u001e\u0095\u0003y\u0095Ýß@\u001c$`\u0088©lÐÓ5·\u0005\u001b[ÿ«cÕÆ\u0013ªg\u000e·òùY0=\u001e¡Rl¸\b¶¤ý@9ük\u0099À5ÂÑ\u001cM\u0015ê\u0091\u0086\u0093\"ìÞ\u001dzq\u0017\u0090³Þ/\bËZ`\u009a\u001c´¸©T?ðum°\tÀ¥\u000fARþ\u0097\u009a·6íÒ7N_ë¯\u0087Ö#\u0000ßDO¼+²\u0087ùc=ßoºÄ\u0016Æò\u0018n\u0011É\u0095¥\u0097\u0001èý\u0019Yu4\u0094\u0090Ú\f\fè^C\u009e?°\u009b\u00adw;ÓqN *Î\u0086\u001ab^Ý¨¹ \u0015ÿñ\"m|È´¤É\u0000\u0018üAW\u00943«¯á\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086nêTN5²Ã\u0016\u0097{sß\u0005Cõ§º\fwpYÔ\u00198Ä\u009c\u0095\u0001le1Éþ-¤N\"*,\u0086gb£Þñ»Z\u0017Xó\u0086o\u008fÈ\u000b¤\t\u0000vü\u0087Xë5\n\u0091D\r\u0092éÀB\u0000>.\u009a3v®ÒîO-+O\u0087\u0092cÌÜ\u0010¸>\u0014Dð lóÉ.¥J\u0001\u0090ýÈV+23®b\n¼æàC4?D\u000fÁkÏÇ\u0084#@\u009f\u0012ú¹V»²e.l\u0089èåêA\u0095½d\u0019\btéÐ§Lq¨#\u0003ã\u007fÍÛÐ7F\u0093\f\u000eÉj¹Æv\"+\u009dîùÎU\u0094±N-0\u0088×ä±@S¼=\u0017òsÖï\u00800§T©øâ\u001c& tÅßiÝ\u008d\u0003\u0011\n¶\u008eÚ\u008c~ó\u0082\u0002&nK\u008fïÁs\u0017\u0097E<\u0085@«ä¶\b ¬j1¯Ußù\u0010\u001dM¢\u0088Æ¨jò\u008e(\u0012F·®ÛÒ\u007f\u0015\u0083G(\u0092L\u009cÐñt?\u0098~=\u0091AÝå\u0000\t[®\u00822¯Vá|\u008a\u0018\u0084´ÏP\u000bìY\u0089ò%ðÁ.]'ú\u00ad\u0096\u00942ÐÎ\u000fjC\u0007¿£ÿ?\u007fÛip¿\f\u009d¨ÜD\u000bàG}ð\u0019øµ0QWî©\u008a\u0090&ßÂ\b^^û\u008a\u0097ò3\u001eÏhd¢\u0000\u0097\u009c×8\u0014Ôdq\u008b\rç©(EQâ¯~\u0080\u001aÍ¶\u001aRUï\u0099)²M¼á÷\u00053¹aÜÊpÈ\u0094\u0016\b\u001f¯\u009bÃ\u0099gæ\u009b\u0017?{R\u009aöÔj\u0002\u008eP%\u0090Y¾ý£\u00115µ\u007f(ºLÊà\u0005\u0004X»\u009dß½sç\u0097=\u000bX®£ÂÚf\u0015\u009a}1\u0086U¾Éém\n\u0081z$§XØü\u0001\u0010H·\u0086õã\u0091í=¦Ùbe0\u0000\u009b¬\u0099HGÔNsÊ\u001fÈ»·GFã*\u008eË*\u0085¶SR\u0001ùÁ\u0085ï!òÍxi(ôÖ\u0090\u008b<[Ø\bgê\u0003ì¯¶Kz×3rï\u001e\u009bºQF&íÇ\u0089â\u0015\u0095±\u007f]+øé\u0084\u0088ÇU£[\u000f\u0010ëÔW\u00862-\u009e/zñæøA|-~\u0089\u0001uðÑ\u009c¼}\u00183\u0084å`·Ëw·Y\u0013DÿÒ[\u0098ÆZ¢&\u000eéê»U}1H\u009d\tyÛå\u0093@{,,\u0088ût\u009eßb»H'\b\u0083Ë\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lênN\u0011²à\u0016\u008c{mß#Cõ§§\fgpIÔT8Â\u009c\u0088\u0001Le;Éð-¦\u0092fö\u007fZ\u001d¾Ï\"\u0089\u0087Gë<Oö\u0000EdKÈ\u0000,Ä\u0090\u0096õ=Y?½á!è\u0086lênN\u0011²à\u0016\u008c{mß#Cõ§§\fgpIÔT8Â\u009c\u0088\u0001Me=Éò-¯\u0092jöJZ\u0010¾Ê\"«\u0087Oë>Oû³¥\u0018V|Xà\u0007DÚ¨\u008d\rRq.6©R§þì\u001a(¦zÃÑoÓ\u008b\r\u0017\u0004°\u0080Ü\u0082xý\u0084\f `M\u0081éÏu\u0019\u0091K:\u008bF¥â¸\u000e.ªd7¡SÑÿ\u001e\u001bC¤\u0086À¦lü\u0088&\u0014C±¸ÝÁy\u000e\u0085b.\u009aJ£Öõr1ûc\u009fm3&×âk°\u000e\u001b¢\u0019FÇÚÎ}J\u0011Hµ7IÆíª\u0080K$\u0005¸Ó\\\u0081÷A\u008bo/rÃäg®úk\u009e\u001b2ÙÖ\u0088i@\rh¡\u0003EúÙ®|e\u0010\u001a´ÇH\u009eãe\u0087t\u001b>¿ì¿¿Û\u0084wÞ\u0093$/NJ¤æþ\u0002'\u009eu9½UµñÎ\r\u0016©kÄ¯`êü?\u0018R³¶Ï\u008akÉ\u0087\u001b#J\u0000gd\\È\u0006,ÿ\u0090\u0086õJY3½í!\u009e\u0086hê_N\u0004²ï\u0016\u0089{wß2Cþ§½".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1031);
        f111 = cArr;
        f110 = -3310082484054891463L;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean m60() {
        int i = f108 + 21;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            throw null;
        }
        WebViewClient webViewClient = this.f112;
        if (webViewClient != null) {
            if (!(webViewClient.getClass().equals(WebViewClient.class))) {
                int i2 = f109 + 5;
                f108 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                return !(i2 % 2 == 0);
            }
        }
        int i3 = f109 + 43;
        f108 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 != 0) {
            return false;
        }
        int i4 = 68 / 0;
        return false;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WebViewClient m62() {
        int i = f108 + 41;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f109 = i2;
        int i3 = i % 2;
        WebViewClient webViewClient = this.f112;
        int i4 = i2 + 101;
        f108 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i4 % 2 != 0) {
            return webViewClient;
        }
        throw null;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/hh;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.supersonicads", webView, str);
        safedk_hh_onLoadResource_b3f2c98801a6088b8f9de59499319006(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/hh;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.supersonicads", webView, str);
        safedk_hh_onPageFinished_57f056b1a0ce6d4353241ec8a7a2aa97(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        int i2 = f108 + 9;
        f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i2 % 2 != 0) {
                this.f113.onReceivedError(webView, i, str, str2);
                throw null;
            }
            this.f113.onReceivedError(webView, i, str, str2);
            WebViewClient webViewClient = this.f112;
            if ((webViewClient != null ? '\'' : '&') != '\'') {
                super.onReceivedError(webView, i, str, str2);
                return;
            }
            int i3 = f109 + 1;
            f108 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i3 % 2 == 0) {
                webViewClient.onReceivedError(webView, i, str, str2);
                int i4 = 38 / 0;
            } else {
                webViewClient.onReceivedError(webView, i, str, str2);
            }
            int i5 = f108 + 79;
            f109 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i5 % 2 != 0 ? '\f' : (char) 26) != '\f') {
                return;
            }
            int i6 = 27 / 0;
        } catch (Throwable th) {
            kb.ﾇ(m59(22 - View.MeasureSpec.makeMeasureSpec(0, 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1, (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), m59(36 - (ViewConfiguration.getWindowTouchSlop() >> 8), 420 - ExpandableListView.getPackedPositionGroup(0L), (char) (27901 - Color.argb(0, 0, 0, 0))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f113.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            int i = f108 + 81;
            f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
        } catch (Throwable th) {
            kb.ﾇ(m59(23 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (ImageFormat.getBitsPerPixel(0) + 1)).intern(), m59(ImageFormat.getBitsPerPixel(0) + 41, (ViewConfiguration.getFadingEdgeLength() >> 16) + 910, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 14060)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (webViewClient == null) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            int i3 = f108 + 123;
            f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i3 % 2 == 0) {
                return;
            } else {
                throw null;
            }
        }
        int i4 = f109 + 73;
        f108 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        boolean z = i4 % 2 == 0;
        webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (!z) {
        } else {
            throw null;
        }
    }

    public WebResourceResponse safedk_hh_shouldInterceptRequest_d4100bfa17746966ac925c10865df640(WebView p0, String p1) {
        int i = f108 + 95;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 != 0 ? 'J' : (char) 28) != 28) {
                this.f113.shouldInterceptRequest(p0, p1);
                int i2 = 97 / 0;
            } else {
                this.f113.shouldInterceptRequest(p0, p1);
            }
            int i3 = f108 + 49;
            f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m59(ExpandableListView.getPackedPositionGroup(0L) + 22, ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) Color.alpha(0)).intern(), m59(43 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 338 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) Color.green(0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if ((webViewClient != null ? '_' : ' ') != '_') {
            return super.shouldInterceptRequest(p0, p1);
        }
        int i5 = f108 + 85;
        f109 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i6 = i5 % 2;
        return webViewClient.shouldInterceptRequest(p0, p1);
    }

    public boolean safedk_hh_shouldOverrideUrlLoading_fe150e13e178ae7168d81f998b9a4103(WebView p0, String p1) {
        int i = f109 + 3;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        boolean zM61 = m61(p0, p1, false);
        int i3 = f109 + 5;
        f108 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return zM61;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/hh;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.supersonicads", webView, webResourceRequest, safedk_hh_shouldInterceptRequest_1404f2a2c6cb268a210cc14fac2cb4bd(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/hh;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.supersonicads", webView, str, safedk_hh_shouldInterceptRequest_d4100bfa17746966ac925c10865df640(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f113.shouldOverrideKeyEvent(webView, keyEvent);
            int i = f108 + 53;
            f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
        } catch (Throwable th) {
            kb.ﾇ(m59((ViewConfiguration.getPressedStateDuration() >> 16) + 22, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1, (char) (TextUtils.lastIndexOf("", '0') + 1)).intern(), m59(43 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 750 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (62886 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (!(webViewClient != null)) {
            return super.shouldOverrideKeyEvent(webView, keyEvent);
        }
        int i3 = f109 + 31;
        f108 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 24)
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/hh;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_hh_shouldOverrideUrlLoading_5866f02acf46987a7f73e87b3f880f6c = safedk_hh_shouldOverrideUrlLoading_5866f02acf46987a7f73e87b3f880f6c(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.supersonicads", webView, webResourceRequest, zSafedk_hh_shouldOverrideUrlLoading_5866f02acf46987a7f73e87b3f880f6c);
        return zSafedk_hh_shouldOverrideUrlLoading_5866f02acf46987a7f73e87b3f880f6c;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/hh;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_hh_shouldOverrideUrlLoading_fe150e13e178ae7168d81f998b9a4103 = safedk_hh_shouldOverrideUrlLoading_fe150e13e178ae7168d81f998b9a4103(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.supersonicads", webView, str, zSafedk_hh_shouldOverrideUrlLoading_fe150e13e178ae7168d81f998b9a4103);
        return zSafedk_hh_shouldOverrideUrlLoading_fe150e13e178ae7168d81f998b9a4103;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m65(String str, List<Object> list, ch chVar) {
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode == 368095040) {
            if ((str.equals(m59((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18, ((byte) KeyEvent.getModifierMetaStateMask()) + 1014, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern()) ? '4' : ':') != ':') {
                int i = f108;
                int i2 = i + 13;
                f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
                int i4 = i + 93;
                f109 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i5 = i4 % 2;
                b = 1;
            }
        } else if (iHashCode == 381550901) {
            if (str.equals(m59(23 - View.combineMeasuredStates(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 990, (char) (49112 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern())) {
                int i6 = f109 + 75;
                f108 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i7 = i6 % 2;
                b = 0;
            }
        }
        if (b == 0) {
            return m62();
        }
        if (b != 1) {
            return null;
        }
        return m64();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
    
        if ((r11 ? 26 : 'U') != 'U') goto L13;
     */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m61(android.webkit.WebView r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hh.m61(android.webkit.WebView, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r11 != false) goto L23;
     */
    @androidx.annotation.RequiresApi(api = 24)
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m63(android.webkit.WebView r9, android.webkit.WebResourceRequest r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hh.m63(android.webkit.WebView, android.webkit.WebResourceRequest, boolean):boolean");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Object m64() {
        int i = f108;
        int i2 = i + 43;
        f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        WebViewClient webViewClient = this.f113;
        int i4 = i + 69;
        f109 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        int i = f109 + 3;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 == 0) {
                this.f113.doUpdateVisitedHistory(webView, str, z);
                throw null;
            }
            this.f113.doUpdateVisitedHistory(webView, str, z);
            WebViewClient webViewClient = this.f112;
            if ((webViewClient != null ? '!' : '1') != '!') {
                super.doUpdateVisitedHistory(webView, str, z);
                int i2 = f109 + 41;
                f108 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
                return;
            }
            int i4 = f108 + 85;
            f109 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
            webViewClient.doUpdateVisitedHistory(webView, str, z);
        } catch (Throwable th) {
            kb.ﾇ(m59(22 - View.MeasureSpec.makeMeasureSpec(0, 0), KeyEvent.keyCodeFromString(""), (char) (AndroidCharacter.getMirror('0') - '0')).intern(), m59(ExpandableListView.getPackedPositionGroup(0L) + 43, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 522, (char) (TextUtils.lastIndexOf("", '0') + 20072)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        int i = f108 + 87;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f113.onFormResubmission(webView, message, message2);
                throw null;
            }
            this.f113.onFormResubmission(webView, message, message2);
            try {
                WebViewClient webViewClient = this.f112;
                if ((webViewClient != null ? 'D' : 'c') == 'c') {
                    super.onFormResubmission(webView, message, message2);
                    return;
                }
                int i2 = f108 + 107;
                f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
                webViewClient.onFormResubmission(webView, message, message2);
            } catch (Error e) {
                kb.ﾇ(m59((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (TextUtils.indexOf((CharSequence) "", '0') + 1)).intern(), m59(27 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Color.red(0) + 495, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern(), e, false);
            }
        } catch (Throwable th) {
            kb.ﾇ(m59(KeyEvent.normalizeMetaState(0) + 22, TextUtils.lastIndexOf("", '0', 0, 0) + 1, (char) (ExpandableListView.getPackedPositionChild(0L) + 1)).intern(), m59((ViewConfiguration.getWindowTouchSlop() >> 8) + 39, TextUtils.indexOf("", "") + 456, (char) (ExpandableListView.getPackedPositionGroup(0L) + 20473)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onPageCommitVisible(WebView webView, String str) {
        int i = f108 + 71;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (!(i % 2 == 0)) {
                this.f113.onPageCommitVisible(webView, str);
                throw null;
            }
            this.f113.onPageCommitVisible(webView, str);
            WebViewClient webViewClient = this.f112;
            if ((webViewClient != null ? 'Y' : (char) 14) == 14) {
                super.onPageCommitVisible(webView, str);
                return;
            }
            int i2 = f108 + 71;
            f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i2 % 2 != 0 ? '\r' : '>') == '>') {
                webViewClient.onPageCommitVisible(webView, str);
            } else {
                webViewClient.onPageCommitVisible(webView, str);
                throw null;
            }
        } catch (Throwable th) {
            kb.ﾇ(m59((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 21, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1)).intern(), m59(TextUtils.lastIndexOf("", '0', 0, 0) + 35, 234 - TextUtils.indexOf("", "", 0), (char) (Color.blue(0) + 18631)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        int i = f109 + 117;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 == 0 ? 'Z' : 'S') == 'Z') {
                this.f113.onPageStarted(webView, str, bitmap);
                throw null;
            }
            this.f113.onPageStarted(webView, str, bitmap);
            WebViewClient webViewClient = this.f112;
            if (webViewClient == null) {
                super.onPageStarted(webView, str, bitmap);
                return;
            }
            int i2 = f109 + 113;
            f108 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            char c = i2 % 2 == 0 ? ':' : '\r';
            webViewClient.onPageStarted(webView, str, bitmap);
            if (c != '\r') {
                int i3 = 40 / 0;
            }
        } catch (Throwable th) {
            kb.ﾇ(m59(Process.getGidForName("") + 23, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0))).intern(), m59(34 - (ViewConfiguration.getFadingEdgeLength() >> 16), 235 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (18631 - Color.blue(0))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        int i = f108 + 67;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f113.onReceivedClientCertRequest(webView, clientCertRequest);
                throw null;
            }
            this.f113.onReceivedClientCertRequest(webView, clientCertRequest);
            try {
                WebViewClient webViewClient = this.f112;
                if ((webViewClient != null ? '\\' : 'H') != 'H') {
                    webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
                    return;
                }
                super.onReceivedClientCertRequest(webView, clientCertRequest);
                int i2 = f109 + 75;
                f108 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
            } catch (Throwable th) {
                kb.ﾇ(m59(21 - Process.getGidForName(""), ((byte) KeyEvent.getModifierMetaStateMask()) + 1, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m59((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 50, TextUtils.getOffsetBefore("", 0) + 652, (char) (Gravity.getAbsoluteGravity(0, 0) + 31951)).intern(), th, false);
            }
        } catch (Throwable th2) {
            kb.ﾇ(m59(MotionEvent.axisFromString("") + 23, (-1) - TextUtils.indexOf((CharSequence) "", '0'), (char) TextUtils.indexOf("", "", 0, 0)).intern(), m59((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 49, Process.getGidForName("") + 605, (char) (12514 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)))).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        int i = f108 + 75;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f113.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                throw null;
            }
            this.f113.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            WebViewClient webViewClient = this.f112;
            if ((webViewClient != null ? '\r' : 'E') != '\r') {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                return;
            }
            int i2 = f108 + 119;
            f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i2 % 2 == 0) {
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } else {
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                throw null;
            }
        } catch (Throwable th) {
            kb.ﾇ(m59(23 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), m59((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 46, 703 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 10743)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        int i = f109 + 79;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f113.onReceivedLoginRequest(webView, str, str2, str3);
        } catch (Throwable th) {
            kb.ﾇ(m59((ViewConfiguration.getKeyRepeatDelay() >> 16) + 22, 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), m59(43 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 867, (char) View.resolveSize(0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (webViewClient == null) {
            super.onReceivedLoginRequest(webView, str, str2, str3);
            return;
        }
        int i3 = f108 + 25;
        f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        int i = f108 + 105;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f113.onReceivedSslError(webView, sslErrorHandler, sslError);
                int i2 = 15 / 0;
            } else {
                this.f113.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        } catch (Throwable th) {
            kb.ﾇ(m59(21 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (-1) - ImageFormat.getBitsPerPixel(0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), m59(39 - View.getDefaultSize(0, 0), 565 - KeyEvent.keyCodeFromString(""), (char) (AndroidCharacter.getMirror('0') + 3924)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (webViewClient == null) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            return;
        }
        int i3 = f109 + 123;
        f108 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        boolean z = i3 % 2 == 0;
        webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        if (!z) {
        } else {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = f108 + 53;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            com.bytedance.sdk.component.DmF.a.a(this.f113, webView, renderProcessGoneDetail);
            int i3 = f108 + 71;
            f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m59(Color.blue(0) + 22, ExpandableListView.getPackedPositionType(0L), (char) Color.blue(0)).intern(), m59(40 - View.MeasureSpec.makeMeasureSpec(0, 0), 950 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 64295)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if ((webViewClient != null ? '$' : '<') != '$') {
            return true;
        }
        int i5 = f109 + 35;
        f108 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i6 = i5 % 2;
        return com.bytedance.sdk.component.DmF.a.a(webViewClient, webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        int i = f109 + 47;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (!(i % 2 == 0)) {
                this.f113.onScaleChanged(webView, f, f2);
            } else {
                this.f113.onScaleChanged(webView, f, f2);
                int i2 = 43 / 0;
            }
        } catch (Throwable th) {
            kb.ﾇ(m59(23 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), TextUtils.indexOf("", "", 0), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern(), m59(35 - (ViewConfiguration.getPressedStateDuration() >> 16), 832 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if ((webViewClient != null ? 'I' : '9') == '9') {
            super.onScaleChanged(webView, f, f2);
            return;
        }
        int i3 = f108 + 3;
        f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        webViewClient.onScaleChanged(webView, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        int i = f109 + 63;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f113.onTooManyRedirects(webView, message, message2);
        } catch (Throwable th) {
            kb.ﾇ(m59(22 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) Gravity.getAbsoluteGravity(0, 0)).intern(), m59((KeyEvent.getMaxKeyCode() >> 16) + 39, 381 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (16727 - View.resolveSize(0, 0))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (!(webViewClient == null)) {
            webViewClient.onTooManyRedirects(webView, message, message2);
            return;
        }
        super.onTooManyRedirects(webView, message, message2);
        int i3 = f108 + 39;
        f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        int i = f109 + 105;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 == 0 ? '.' : 'U') == '.') {
                this.f113.onUnhandledKeyEvent(webView, keyEvent);
                throw null;
            }
            this.f113.onUnhandledKeyEvent(webView, keyEvent);
            WebViewClient webViewClient = this.f112;
            if (webViewClient == null) {
                super.onUnhandledKeyEvent(webView, keyEvent);
                return;
            }
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            int i2 = f108 + 107;
            f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i2 % 2 == 0) {
                return;
            }
            int i3 = 35 / 0;
        } catch (Throwable th) {
            kb.ﾇ(m59(Color.red(0) + 22, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) KeyEvent.normalizeMetaState(0)).intern(), m59(40 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 792 - TextUtils.indexOf("", "", 0, 0), (char) (Color.rgb(0, 0, 0) + 16828176)).intern(), th, false);
        }
    }

    public void safedk_hh_onLoadResource_b3f2c98801a6088b8f9de59499319006(WebView p0, String p1) {
        int i = f108 + 9;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f113.onLoadResource(p0, p1);
        } catch (Throwable th) {
            kb.ﾇ(m59(21 - MotionEvent.axisFromString(""), View.combineMeasuredStates(0, 0), (char) TextUtils.getTrimmedLength("")).intern(), m59(34 - MotionEvent.axisFromString(""), 303 - (ViewConfiguration.getTapTimeout() >> 16), (char) View.resolveSizeAndState(0, 0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (webViewClient != null) {
            int i3 = f108 + 87;
            f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            webViewClient.onLoadResource(p0, p1);
            return;
        }
        super.onLoadResource(p0, p1);
        int i5 = f109 + 85;
        f108 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i5 % 2 == 0 ? '(' : 'b') != '(') {
        } else {
            throw null;
        }
    }

    public void safedk_hh_onPageFinished_57f056b1a0ce6d4353241ec8a7a2aa97(WebView p0, String p1) {
        int i = f109 + 63;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 == 0 ? '&' : 'E') == '&') {
                this.f113.onPageFinished(p0, p1);
                throw null;
            }
            this.f113.onPageFinished(p0, p1);
            WebViewClient webViewClient = this.f112;
            if (webViewClient == null) {
                super.onPageFinished(p0, p1);
                return;
            }
            int i2 = f108 + 5;
            f109 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            webViewClient.onPageFinished(p0, p1);
        } catch (Throwable th) {
            kb.ﾇ(m59(22 - TextUtils.getCapsMode("", 0, 0), (-1) - TextUtils.lastIndexOf("", '0'), (char) Color.blue(0)).intern(), m59(35 - View.MeasureSpec.getSize(0), 268 - (Process.myTid() >> 22), (char) (38751 - TextUtils.getCapsMode("", 0, 0))).intern(), th, false);
        }
    }

    @RequiresApi(api = 24)
    public boolean safedk_hh_shouldOverrideUrlLoading_5866f02acf46987a7f73e87b3f880f6c(WebView p0, WebResourceRequest p1) {
        int i = f108 + 35;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        boolean zM63 = m63(p0, p1, false);
        int i3 = f108 + 37;
        f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 == 0) {
            return zM63;
        }
        throw null;
    }

    public hh(WebViewClient webViewClient, WebViewClient webViewClient2) {
        this.f112 = webViewClient;
        this.f113 = webViewClient2;
    }

    @RequiresApi(api = 21)
    public WebResourceResponse safedk_hh_shouldInterceptRequest_1404f2a2c6cb268a210cc14fac2cb4bd(WebView p0, WebResourceRequest p1) {
        try {
            this.f113.shouldInterceptRequest(p0, p1);
        } catch (Throwable th) {
            kb.ﾇ(m59(TextUtils.lastIndexOf("", '0') + 23, TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern(), m59(43 - (Process.myTid() >> 22), 338 - ExpandableListView.getPackedPositionGroup(0L), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f112;
        if (!(webViewClient != null)) {
            return super.shouldInterceptRequest(p0, p1);
        }
        int i = f109 + 93;
        f108 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        WebResourceResponse webResourceResponseShouldInterceptRequest = webViewClient.shouldInterceptRequest(p0, p1);
        int i3 = f108 + 91;
        f109 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? '\n' : (char) 21) != '\n') {
            return webResourceResponseShouldInterceptRequest;
        }
        throw null;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int i = f108 + 69;
        f109 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 != 0 ? 'W' : '(') == 'W') {
                this.f113.onReceivedError(webView, webResourceRequest, webResourceError);
                throw null;
            }
            this.f113.onReceivedError(webView, webResourceRequest, webResourceError);
            WebViewClient webViewClient = this.f112;
            if (!(webViewClient == null)) {
                int i2 = f109 + 79;
                f108 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
                return;
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        } catch (Throwable th) {
            kb.ﾇ(m59((-16777194) - Color.rgb(0, 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 1, (char) KeyEvent.keyCodeFromString("")).intern(), m59(36 - (ViewConfiguration.getTouchSlop() >> 8), 420 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (27901 - (ViewConfiguration.getPressedStateDuration() >> 16))).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m59(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f111[i2 + i3]) ^ (((long) i3) * f110)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }
}
