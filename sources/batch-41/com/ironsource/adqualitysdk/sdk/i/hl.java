package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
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
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class hl extends WebChromeClient implements bb.e, ck {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f136 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f137;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f138;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f139;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private WebChromeClient f140;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private WebChromeClient f141;

    static {
        char[] cArr = new char[1100];
        ByteBuffer.wrap("\u0006/\u001e\u00116\u0002N\u001ff ~6\u0096_®AÆ}ÞWöl\u000e\u0095&\u008d>\u008aV¤n\u0088\u0086Ý\u009e×¶ÏÎîæéþð\u0017\u001f/\u001ex\u008c`·H£0\u0082\u0018\u008b\u0000ÕèèÐó¸\u0089 È\u0088åp/X\u0015@<(\u0012\u0010\tølàkÈt°_\u0098\u0019\u0080Zi¯Q\u008d9\u009b!\u008a\t\u0096ñÿÙüÁæ©Ò\u0091þy!a$I?1\n\u0019\u001c\u0001\u0011oîwÕ_Á'à\u000fé\u0017·ÿ\u008aÇ\u0091¯ë·ª\u009f\u0087gMOwW^?p\u0007kï\u000e÷\tß\u0016§=\u008f{\u00978~ÍFí.î6ä\u001eöæ\u0086Î\u008dÖ\u0092¾§\u0086\u008bnBvS^_&j\b\u0085\u0010¾8ª@\u008bh\u0082pÜ\u0098á úÈ\u0080ÐÁøì\u0000&(\u001c05X\u001b`\u0000\u0088e\u0090b¸}ÀVè\u0010ðS\u0019¦!\u0086I\u0085Q\u008fy\u009d\u0081í©æ±ùÙÌáý\t#\u0011#96ôKìpÄd¼E\u0094L\u008c\u0012d/\\44N,\u000f\u0004\"üèÔÒÌû¤Õ\u009cÎt«l¬D³<\u0098\u0014Þ\f\u009dåhÝHµK\u00adA\u0085S}#U(M7%\u0002\u001d.õáí÷Åõ½Â\u0095÷\u008dÑe©]´5»-\u0090\u0005\u009a\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)GAHYCqO\u0089\u0007¡%¹/Ñ\u001cé\u001b\u0001í\u0019Ú1ñIÁaÇr¸j\u0083B\u0097:¶\u0012¿\náâÜÚÇ²½ªü\u0082Ñz\u001bR!J\b\"&\u001a=òXê_Â@ºk\u0092-\u008anc\u009b[¡3´+µ\u0003 ûúÓØËÒ£á\u009bæs\u0010k'C\f;<\u0013:\u00159\r\u0002%\u0016]7u>m`\u0085]½FÕ<Í}åP\u001d\u009a5 -\u0089E§}¼\u0095Ù\u008dÞ¥ÁÝêõ¬íï\u0004\u001a<+T.L5d%\u009cL´I¬wÄ}üf\u0014\u0098\f\u009f$\u0093wcoXGL?m\u0017d\u000f:ç\u0007ß\u001c·f¯'\u0087\n\u007fÀWúOÓ'ý\u001fæ÷\u0083ï\u0084Ç\u009b¿°\u0097ö\u008fµf@^`6c.{\u0006kþ\u0007Ö\u0005Î\u000e¦\b\u009e=vÅnßFÍmªu\u0091]\u0085%¤\r\u00ad\u0015óýÎÅÕ\u00ad¯µî\u009dÃe\tM3U\u001a=4\u0005/íJõMÝR¥y\u008d?\u0095||\u0089D¸,£4¬\u001c¤äÎÌèÔÚ¼é\u0084ÿl\u0000t\u0014\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)^ASYmqT\u0089!¡\"¹(×\u0005Ï>ç*\u009f\u000b·\u0002¯\\Ga\u007fz\u0017\u0000\u000fA'lß¦÷\u009cïµ\u0087\u009b¿\u0080WåOâgý\u001fÖ7\u0090/ÓÆ&þ\u001e\u0096\u0013\u008e/¦\u0017^jvvnu\u0006Z>Y\u0013´\u000b\u008f#\u009b[ºs³kí\u0083Ð»ËÓ±ËðãÝ\u001b\u00173-+\u0004C*{1\u0093T\u008bS£LÛgó!ëb\u0002\u0097:¯R¢J\u008db»\u009aÚ²ÌªÝÂí\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)^ASYnq]\u0089\"¡?¹.Ñ\ré!\u0001î\u0019à1÷IÅaÔ\u000b*\u0013\u0011;\u0005C$k-ss\u009bN£UË/ÓnûC\u0003\u0089+³3\u009a[´c¯\u008bÊ\u0093Í»ÒÃùë¿óü\u001a\t\">J7R z2\u0082Nª[²VÚcâ_\n\u008e\u0012\u0097:\u0096B©j¾r \u009aÂ¢êÊúÒìúã\u0001\n\u008e\u000e\u00965¾!Æ\u0000î\töW\u001ej&qN\u000bVJ~g\u0086\u00ad®\u0097¶¾Þ\u0090æ\u008b\u000eî\u0016é>öFÝn\u009bvØ\u009f-§\u0018Ï\u000e×\bÿ\u001f\u0007`/x7v_WgV\u008f¤\u0097©¿\u0083Ç\u008aï\u0089÷\u009a\u001fê'ìOØWÎ\u007fÜ\u0084!¬(´\u0004Ü\u000bä\u0010\f|\u0014W<aD@lVtG\u009c·\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)SAEYCqT\u0089+¡3¹=Ñ\u001cé\u001d\u0001ï\u0019â1ÈIÁaÂyÑ\u0091¡©§Á\u0093Ù\u0085ñ\u0097\nj\"c:TRAjP\u0082%\u009a\u001c²*Ê\u000bâ\u001dú\f\u0012ü\u0000Z\u0018a0uHT`]x\u0003\u0090>¨%À_Ø\u001eð3\bù Ã8êPÄhß\u0080º\u0098½°¢È\u0089àÏø\u008c\u0011y)[AZYAqJ\u00892¡<¹0Ñ\u001eé\u0004\u0001ñ\u0019Á1âIÊaÚyÆ\u0091¤©¿\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u000fð\u0019\bè ü8õPÆhÓ\u0080à\u0098£°ªÈ\u008dà\u0097ø\u0095\u0011f)4AOYBqh\u0089!¡\"¹1Ñ\u0001é\u0007\u0001ó\u0019å1÷IÊaâyÙ\u0091¹©¡Á\u0085Ù\u009fñ\u008c\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)DAEY^qU\u0089-¡#¹/Ñ\u0001é\u001b\u0001î\u0019Þ1ýIÕaÅyÙ\u0091»© Á£Ù\u008dñ\u0096\ng\"u:pRMjP\u0099¨\u0081\u0093©\u0087Ñ¦ù¯áñ\tÌ1×Y\u00adAâiô\u0091\u0005¹\u0011¡\u0018É+ñ>\u0019\r\u0001N)GQ`yzax\u0088\u008b°ÙØ¢À¯è\u0085\u0010Ì8Ï ÜHìpê\u0098\u001e\u0080\b¨\u001aÐ'ø\u000fà4\bT0LXh@rha\u0093ª»\u009c£\u009fË¦ó¼\u001bÁ\u0003Ä+Ñ\u0006g\u001e\\6HNif`~>\u0096\u0003®\u0018ÆbÞ#ö\u000e\u000eÄ&þ>×Vùnâ\u0086\u0087\u009e\u0080¶\u009fÎ´æòþ±\u0017D/|Gq_Zws\u008f\u000b§\u0017¿\u0011×?ï\"\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)WAOYBqK\u0089+¡<¹9Ñ%é\u0011\u0001ó\u0019ÿ1ùIÃaÕ\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u009b\u0011m)`AdYIq^\u0089%¡%¹0Ñ\u001cé\"\u0001é\u0019è1ýIËaàyÓ\u0091»© Á\u0085Ù\u009e\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u009b\u0011m)`AvYEq\\\u0089!¡?¹\u0010Ñ\u0007é\u0015\u0001ä\u0019å1öIÃaàyÎ\u0091§©³Á\u0092Ù\u0089ñ\u008b\nw\"F:uRMjC\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u009b\u0011m)`AvYEqK\u0089-¡$¹9Ñ\fé<\u0001é\u0019ÿ1ìIËaÂyÅ\u0000E\u0018~0jHK`Bx\u001c\u0090!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ\u0080¥\u0098¢°½È\u0096àÐø\u0093\u0011f)GAHYCqO\u0089\u0002¡9¹0Ñ\ré7\u0001è\u0019ã1÷I×aÕyÎr1j?B::%\u0012\u0014\n\u000bânÚr²Sª^\u0082yz·R¤J\u0089\"\u0096\u001a\u0090òùê÷Âëºñ\u0092Ê\u008aÃc;[,3\u0002\u0000g\u0018i0lHp`Rxk\u0090-¨6À#Ø\u0004ð\n\bë ý8ùPëhØ\u0080©\u0098©°¶È\u0090".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1100);
        f139 = cArr;
        f138 = 8445136619319465996L;
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        try {
            this.f141.getVisitedHistory(valueCallback);
        } catch (Throwable th) {
            kb.ﾇ(m75((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 23, 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (Process.getGidForName("") + 1657)).intern(), m75(38 - ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 978, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (!(webChromeClient != null)) {
            super.getVisitedHistory(valueCallback);
            int i = f137 + 77;
            f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return;
        }
        int i3 = f137 + 59;
        f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        boolean z = i3 % 2 == 0;
        webChromeClient.getVisitedHistory(valueCallback);
        if (z) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        try {
            this.f141.onCloseWindow(webView);
            int i = f136 + 107;
            f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(Color.argb(0, 0, 0, 0) + 24, (-1) - ImageFormat.getBitsPerPixel(0), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 1656)).intern(), m75((ViewConfiguration.getWindowTouchSlop() >> 8) + 34, 321 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (28142 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (webChromeClient == null) {
            super.onCloseWindow(webView);
            return;
        }
        int i3 = f136 + 87;
        f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        webChromeClient.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onConsoleMessage(String str, int i, String str2) {
        int i2 = f136 + 121;
        f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        try {
            this.f141.onConsoleMessage(str, i, str2);
            int i4 = f136 + 55;
            f137 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(23 - TextUtils.lastIndexOf("", '0'), KeyEvent.getDeadChar(0, 0), (char) (1656 - (ViewConfiguration.getMinimumFlingVelocity() >> 16))).intern(), m75(((byte) KeyEvent.getModifierMetaStateMask()) + 38, 852 - KeyEvent.keyCodeFromString(""), (char) (Process.myTid() >> 22)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if ((webChromeClient != null ? ':' : 'S') == 'S') {
            super.onConsoleMessage(str, i, str2);
            return;
        }
        int i6 = f137 + 119;
        f136 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
        char c = i6 % 2 == 0 ? '9' : (char) 26;
        webChromeClient.onConsoleMessage(str, i, str2);
        if (c == '9') {
            int i7 = 11 / 0;
        }
        int i8 = f137 + 19;
        f136 = i8 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i9 = i8 % 2;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        int i = f136 + 11;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
            int i3 = f136 + 59;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23, (-1) - MotionEvent.axisFromString(""), (char) (TextUtils.indexOf((CharSequence) "", '0') + 1657)).intern(), m75(44 - Color.blue(0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 483, (char) (Color.rgb(0, 0, 0) + 16780143)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if ((webChromeClient != null ? 'B' : '`') != '`') {
            webChromeClient.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        } else {
            super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f141.onJsConfirm(webView, str, str2, jsResult);
            int i = f136 + 75;
            f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(((Process.getThreadPriority(0) + 20) >> 6) + 24, TextUtils.lastIndexOf("", '0') + 1, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 1656)).intern(), m75(31 - MotionEvent.axisFromString(""), 384 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (55105 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (webChromeClient == null) {
            return super.onJsConfirm(webView, str, str2, jsResult);
        }
        int i3 = f136 + 43;
        f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? 'O' : 'H') == 'H') {
            return webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        }
        webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        int i = f136 + 81;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f141.onShowCustomView(view, customViewCallback);
                throw null;
            }
            this.f141.onShowCustomView(view, customViewCallback);
            WebChromeClient webChromeClient = this.f140;
            if (!(webChromeClient != null)) {
                super.onShowCustomView(view, customViewCallback);
                return;
            }
            int i2 = f137 + 111;
            f136 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            char c = i2 % 2 == 0 ? ' ' : '[';
            webChromeClient.onShowCustomView(view, customViewCallback);
            if (c != '[') {
                int i3 = 19 / 0;
            }
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - Color.red(0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1656 - View.resolveSize(0, 0))).intern(), m75(AndroidCharacter.getMirror('0') - 11, Color.blue(0) + 176, (char) Drawable.resolveOpacity(0, 0)).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m77(String str, List<Object> list, ch chVar) {
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != 1395849045) {
            if (iHashCode == 1442029578) {
                if (str.equals(m75(Gravity.getAbsoluteGravity(0, 0) + 25, 1055 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (29271 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern())) {
                    int i = f137;
                    int i2 = i + 53;
                    f136 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i3 = i2 % 2;
                    int i4 = i + 117;
                    f136 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i5 = i4 % 2;
                    b = 0;
                }
            }
        } else if (str.equals(m75(View.MeasureSpec.getSize(0) + 20, View.combineMeasuredStates(0, 0) + 1080, (char) (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
            int i6 = f136;
            int i7 = i6 + 31;
            f137 = i7 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i8 = i7 % 2;
            int i9 = i6 + 93;
            f137 = i9 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i10 = i9 % 2;
            b = 1;
        }
        if (b == 0) {
            return m74();
        }
        if (b != 1) {
            return null;
        }
        return m76();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private WebChromeClient m74() {
        WebChromeClient webChromeClient;
        int i = f136 + 89;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f137 = i2;
        if ((i % 2 != 0 ? (char) 27 : (char) 16) != 16) {
            webChromeClient = this.f140;
            int i3 = 7 / 0;
        } else {
            webChromeClient = this.f140;
        }
        int i4 = i2 + 103;
        f136 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i4 % 2 != 0) {
            return webChromeClient;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m75(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f139[i2 + i3]) ^ (((long) i3) * f138)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Object m76() {
        int i = f136;
        int i2 = i + 9;
        f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i2 % 2 != 0 ? 'P' : '(') == 'P') {
            throw null;
        }
        WebChromeClient webChromeClient = this.f141;
        int i3 = i + 75;
        f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? '2' : '\r') != '2') {
            return webChromeClient;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        int i = f137 + 11;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.getDefaultVideoPoster();
            int i3 = f136 + 3;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - TextUtils.indexOf("", "", 0, 0), ExpandableListView.getPackedPositionGroup(0L), (char) (View.combineMeasuredStates(0, 0) + 1656)).intern(), m75(43 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 889, (char) (Process.myTid() >> 22)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if ((webChromeClient == null ? 'W' : (char) 11) == 'W') {
            return super.getDefaultVideoPoster();
        }
        int i5 = f136 + 25;
        f137 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i6 = i5 % 2;
        return webChromeClient.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        try {
            this.f141.getVideoLoadingProgressView();
        } catch (Throwable th) {
            kb.ﾇ(m75((ViewConfiguration.getFadingEdgeLength() >> 16) + 24, ViewConfiguration.getLongPressTimeout() >> 16, (char) (1656 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern(), m75(48 - ExpandableListView.getPackedPositionGroup(0L), TextUtils.getTrimmedLength("") + 931, (char) (TextUtils.indexOf((CharSequence) "", '0') + 1)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if ((webChromeClient != null ? 'K' : (char) 11) != 11) {
            int i = f137 + 119;
            f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return webChromeClient.getVideoLoadingProgressView();
        }
        View videoLoadingProgressView = super.getVideoLoadingProgressView();
        int i3 = f137 + 63;
        f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return videoLoadingProgressView;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        int i = f137 + 93;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (!(i % 2 != 0)) {
                this.f141.onCreateWindow(webView, z, z2, message);
                throw null;
            }
            this.f141.onCreateWindow(webView, z, z2, message);
            WebChromeClient webChromeClient = this.f140;
            if ((webChromeClient != null ? ':' : '9') == '9') {
                return super.onCreateWindow(webView, z, z2, message);
            }
            int i2 = f137 + 83;
            f136 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            return webChromeClient.onCreateWindow(webView, z, z2, message);
        } catch (Throwable th) {
            kb.ﾇ(m75('H' - AndroidCharacter.getMirror('0'), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1, (char) (1656 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), m75(36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 250 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (5500 - ExpandableListView.getPackedPositionGroup(0L))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        try {
            this.f141.onGeolocationPermissionsHidePrompt();
        } catch (Throwable th) {
            kb.ﾇ(m75(Gravity.getAbsoluteGravity(0, 0) + 24, ViewConfiguration.getKeyRepeatDelay() >> 16, (char) (1655 - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), m75((ViewConfiguration.getLongPressTimeout() >> 16) + 55, 584 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if ((webChromeClient != null ? 'c' : (char) 7) == 7) {
            super.onGeolocationPermissionsHidePrompt();
            return;
        }
        int i = f137 + 47;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        webChromeClient.onGeolocationPermissionsHidePrompt();
        int i3 = f136 + 85;
        f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        int i = f137 + 119;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 == 0) {
                this.f141.onGeolocationPermissionsShowPrompt(str, callback);
                throw null;
            }
            this.f141.onGeolocationPermissionsShowPrompt(str, callback);
            WebChromeClient webChromeClient = this.f140;
            if ((webChromeClient != null ? (char) 30 : (char) 1) != 1) {
                webChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
                int i2 = f137 + 67;
                f136 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if ((i2 % 2 == 0 ? '#' : (char) 16) != '#') {
                    return;
                } else {
                    throw null;
                }
            }
            super.onGeolocationPermissionsShowPrompt(str, callback);
            int i3 = f137 + 103;
            f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i3 % 2 != 0) {
            } else {
                throw null;
            }
        } catch (Throwable th) {
            kb.ﾇ(m75((ViewConfiguration.getTouchSlop() >> 8) + 24, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1, (char) (1655 - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), m75(TextUtils.getOffsetAfter("", 0) + 55, TextUtils.indexOf((CharSequence) "", '0') + 529, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 36426)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        int i = f136 + 81;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f141.onHideCustomView();
                throw null;
            }
            this.f141.onHideCustomView();
            WebChromeClient webChromeClient = this.f140;
            if ((webChromeClient != null ? 'C' : '\\') != 'C') {
                super.onHideCustomView();
                return;
            }
            int i2 = f137 + 43;
            f136 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            char c = i2 % 2 == 0 ? (char) 4 : '\f';
            webChromeClient.onHideCustomView();
            if (c != 4) {
            } else {
                throw null;
            }
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) (1656 - (ViewConfiguration.getWindowTouchSlop() >> 8))).intern(), m75(View.resolveSizeAndState(0, 0, 0) + 37, (Process.myTid() >> 22) + 213, (char) (29436 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        int i = f136 + 81;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f141.onJsAlert(webView, str, str2, jsResult);
                throw null;
            }
            this.f141.onJsAlert(webView, str, str2, jsResult);
            int i2 = f137 + 25;
            f136 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            WebChromeClient webChromeClient = this.f140;
            if ((webChromeClient != null ? (char) 5 : '_') == '_') {
                return super.onJsAlert(webView, str, str2, jsResult);
            }
            int i4 = f137 + 87;
            f136 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
            return webChromeClient.onJsAlert(webView, str, str2, jsResult);
        } catch (Throwable th) {
            kb.ﾇ(m75(ExpandableListView.getPackedPositionGroup(0L) + 24, TextUtils.getOffsetAfter("", 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1655)).intern(), m75(TextUtils.indexOf("", "", 0) + 30, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 353, (char) ExpandableListView.getPackedPositionType(0L)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        int i = f137 + 119;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f141.onJsBeforeUnload(webView, str, str2, jsResult);
            } else {
                this.f141.onJsBeforeUnload(webView, str, str2, jsResult);
                int i2 = 51 / 0;
            }
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - TextUtils.getOffsetAfter("", 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1655 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), m75((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 37, Color.blue(0) + 447, (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (webChromeClient != null) {
            return webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
        }
        boolean zOnJsBeforeUnload = super.onJsBeforeUnload(webView, str, str2, jsResult);
        int i3 = f137 + 71;
        f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 != 0) {
            return zOnJsBeforeUnload;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        int i = f137 + 87;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 == 0 ? (char) 11 : '-') != '-') {
                this.f141.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                throw null;
            }
            this.f141.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            WebChromeClient webChromeClient = this.f140;
            if (!(webChromeClient != null)) {
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            }
            int i2 = f136 + 19;
            f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            return webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 1656)).intern(), m75(TextUtils.getTrimmedLength("") + 31, 416 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (5105 - TextUtils.getCapsMode("", 0, 0))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public boolean onJsTimeout() {
        int i = f137 + 97;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onJsTimeout();
            int i3 = f136 + 75;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - View.resolveSizeAndState(0, 0, 0), (Process.getThreadPriority(0) + 20) >> 6, (char) (1656 - ((Process.getThreadPriority(0) + 20) >> 6))).intern(), m75(KeyEvent.normalizeMetaState(0) + 32, 820 - View.MeasureSpec.getSize(0), (char) (TextUtils.lastIndexOf("", '0') + 1571)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        return (webChromeClient != null ? '1' : 'J') != 'J' ? webChromeClient.onJsTimeout() : super.onJsTimeout();
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        int i = f136 + 121;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onPermissionRequest(permissionRequest);
            int i3 = f136 + 21;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (Color.green(0) + 1656)).intern(), m75(39 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 638 - (KeyEvent.getMaxKeyCode() >> 16), (char) (KeyEvent.keyCodeFromString("") + 31)).intern(), th, false);
        }
        try {
            WebChromeClient webChromeClient = this.f140;
            if ((webChromeClient != null ? (char) 0 : 'J') == 'J') {
                super.onPermissionRequest(permissionRequest);
                return;
            }
            int i5 = f137 + 87;
            f136 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            webChromeClient.onPermissionRequest(permissionRequest);
        } catch (Throwable th2) {
            kb.ﾇ(m75(Gravity.getAbsoluteGravity(0, 0) + 24, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1656)).intern(), m75((ViewConfiguration.getTapTimeout() >> 16) + 43, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 678, (char) View.combineMeasuredStates(0, 0)).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        int i = f137 + 1;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th) {
            kb.ﾇ(m75((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, ExpandableListView.getPackedPositionGroup(0L), (char) (1657 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).intern(), m75(47 - TextUtils.lastIndexOf("", '0'), ((Process.getThreadPriority(0) + 20) >> 6) + 721, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
        }
        try {
            WebChromeClient webChromeClient = this.f140;
            if (!(webChromeClient != null)) {
                super.onPermissionRequestCanceled(permissionRequest);
                int i3 = f136 + 45;
                f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i4 = i3 % 2;
                return;
            }
            int i5 = f136 + 71;
            f137 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            webChromeClient.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th2) {
            kb.ﾇ(m75((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 24, ViewConfiguration.getTapTimeout() >> 16, (char) (1656 - TextUtils.indexOf("", "", 0, 0))).intern(), m75(50 - MotionEvent.axisFromString(""), 769 - Color.green(0), (char) (39406 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)))).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        int i2 = f136 + 39;
        f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (!(i2 % 2 == 0)) {
                this.f141.onProgressChanged(webView, i);
                throw null;
            }
            this.f141.onProgressChanged(webView, i);
            WebChromeClient webChromeClient = this.f140;
            if (!(webChromeClient != null)) {
                super.onProgressChanged(webView, i);
                return;
            }
            int i3 = f136 + 89;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i3 % 2 == 0) {
                webChromeClient.onProgressChanged(webView, i);
            } else {
                webChromeClient.onProgressChanged(webView, i);
                throw null;
            }
        } catch (Throwable th) {
            kb.ﾇ(m75(23 - TextUtils.lastIndexOf("", '0'), ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (1657 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)))).intern(), m75((ViewConfiguration.getFadingEdgeLength() >> 16) + 38, 24 - TextUtils.indexOf("", "", 0), (char) ((ViewConfiguration.getTouchSlop() >> 8) + 30921)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        int i = f136 + 91;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (i % 2 != 0) {
                this.f141.onReceivedIcon(webView, bitmap);
                throw null;
            }
            this.f141.onReceivedIcon(webView, bitmap);
            WebChromeClient webChromeClient = this.f140;
            if (webChromeClient == null) {
                super.onReceivedIcon(webView, bitmap);
                int i2 = f136 + 59;
                f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i2 % 2 == 0) {
                    return;
                } else {
                    throw null;
                }
            }
            int i3 = f136 + 113;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 != 0 ? '&' : (char) 2) != '&') {
                webChromeClient.onReceivedIcon(webView, bitmap);
            } else {
                webChromeClient.onReceivedIcon(webView, bitmap);
                throw null;
            }
        } catch (Throwable th) {
            kb.ﾇ(m75(23 - ((byte) KeyEvent.getModifierMetaStateMask()), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 1656)).intern(), m75((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34, ExpandableListView.getPackedPositionGroup(0L) + 98, (char) (2239 - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        int i = f137 + 51;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (!(i % 2 != 0)) {
                this.f141.onReceivedTitle(webView, str);
                throw null;
            }
            this.f141.onReceivedTitle(webView, str);
            WebChromeClient webChromeClient = this.f140;
            if (webChromeClient == null) {
                super.onReceivedTitle(webView, str);
                return;
            }
            int i2 = f136 + 87;
            f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            webChromeClient.onReceivedTitle(webView, str);
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - ExpandableListView.getPackedPositionType(0L), View.MeasureSpec.makeMeasureSpec(0, 0), (char) (TextUtils.indexOf("", "", 0) + 1656)).intern(), m75(36 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 62 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 28587)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        int i = f136 + 53;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onReceivedTouchIconUrl(webView, str, z);
        } catch (Throwable th) {
            kb.ﾇ(m75(24 - KeyEvent.getDeadChar(0, 0), TextUtils.indexOf("", "", 0, 0), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1656)).intern(), m75(43 - (ViewConfiguration.getKeyRepeatDelay() >> 16), AndroidCharacter.getMirror('0') + 'U', (char) (62477 - MotionEvent.axisFromString(""))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (!(webChromeClient != null)) {
            super.onReceivedTouchIconUrl(webView, str, z);
            int i3 = f137 + 51;
            f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return;
        }
        int i5 = f136 + 77;
        f137 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i6 = i5 % 2;
        webChromeClient.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView webView) {
        int i = f137 + 91;
        f136 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onRequestFocus(webView);
            int i3 = f137 + 53;
            f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.ﾇ(m75(TextUtils.indexOf("", "") + 24, TextUtils.getOffsetBefore("", 0), (char) (1657 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern(), m75(35 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 284, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 30502)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (!(webChromeClient != null)) {
            super.onRequestFocus(webView);
            return;
        }
        int i5 = f137 + 57;
        f136 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        char c = i5 % 2 == 0 ? 'K' : '<';
        webChromeClient.onRequestFocus(webView);
        if (c != '<') {
            int i6 = 60 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        int i = f136 + 101;
        f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f141.onShowFileChooser(webView, valueCallback, fileChooserParams);
        } catch (Throwable th) {
            kb.ﾇ(m75((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) (1656 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)))).intern(), m75(38 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1017 - TextUtils.getOffsetAfter("", 0), (char) TextUtils.getTrimmedLength("")).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if (!(webChromeClient != null)) {
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        int i3 = f136 + 113;
        f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        int i5 = f137 + 35;
        f136 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i5 % 2 != 0) {
            return webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        throw null;
    }

    public hl(WebChromeClient webChromeClient, WebChromeClient webChromeClient2) {
        this.f140 = webChromeClient;
        this.f141 = webChromeClient2;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        try {
            this.f141.onConsoleMessage(consoleMessage);
        } catch (Throwable th) {
            kb.ﾇ(m75((ViewConfiguration.getScrollDefaultDelay() >> 16) + 24, ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (View.resolveSizeAndState(0, 0, 0) + 1656)).intern(), m75((ViewConfiguration.getLongPressTimeout() >> 16) + 37, (ViewConfiguration.getTapTimeout() >> 16) + 852, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f140;
        if ((webChromeClient != null ? '6' : '\'') != '\'') {
            int i = f136 + 83;
            f137 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return webChromeClient.onConsoleMessage(consoleMessage);
        }
        boolean zOnConsoleMessage = super.onConsoleMessage(consoleMessage);
        int i3 = f137 + 47;
        f136 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 == 0 ? (char) 19 : (char) 26) == 26) {
            return zOnConsoleMessage;
        }
        int i4 = 31 / 0;
        return zOnConsoleMessage;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        int i2 = f136 + 35;
        f137 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i2 % 2 != 0 ? '\r' : 'G') != 'G') {
                this.f141.onShowCustomView(view, i, customViewCallback);
                throw null;
            }
            this.f141.onShowCustomView(view, i, customViewCallback);
            WebChromeClient webChromeClient = this.f140;
            if ((webChromeClient != null ? (char) 17 : (char) 29) != 17) {
                super.onShowCustomView(view, i, customViewCallback);
                return;
            }
            int i3 = f136 + 69;
            f137 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            webChromeClient.onShowCustomView(view, i, customViewCallback);
        } catch (Throwable th) {
            kb.ﾇ(m75(KeyEvent.keyCodeFromString("") + 24, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1657)).intern(), m75(36 - TextUtils.lastIndexOf("", '0'), 176 - TextUtils.getOffsetAfter("", 0), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), th, false);
        }
    }
}
