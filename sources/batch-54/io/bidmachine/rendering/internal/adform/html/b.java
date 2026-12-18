package io.bidmachine.rendering.internal.adform.html;

import android.webkit.WebView;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidOrientationProperties;
import io.bidmachine.iab.mraid.MraidResizeProperties;
import io.bidmachine.iab.mraid.MraidScreenMetrics;
import io.bidmachine.rendering.internal.adform.c;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements MraidAdView.Listener {
    private final a a;
    private final c b;
    private final io.bidmachine.rendering.internal.event.b c;
    private final HtmlMeasurer d;

    public b(a aVar, c cVar, io.bidmachine.rendering.internal.event.b bVar, HtmlMeasurer htmlMeasurer) {
        p.g(aVar, "htmlAdForm");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        this.a = aVar;
        this.b = cVar;
        this.c = bVar;
        this.d = htmlMeasurer;
    }

    public void onCalendarEventIntention(MraidAdView mraidAdView, String str) {
        p.g(mraidAdView, "mraidAdView");
        p.g(str, "url");
        onOpenUrlIntention(mraidAdView, str);
    }

    public void onChangeOrientationIntention(MraidAdView mraidAdView, MraidOrientationProperties mraidOrientationProperties) {
        p.g(mraidAdView, "mraidAdView");
        p.g(mraidOrientationProperties, "mraidOrientationProperties");
    }

    public void onCloseIntention(MraidAdView mraidAdView) {
        p.g(mraidAdView, "mraidAdView");
        this.c.onClose();
    }

    public boolean onExpandIntention(MraidAdView mraidAdView, WebView webView, MraidOrientationProperties mraidOrientationProperties, boolean z) {
        p.g(mraidAdView, "mraidAdView");
        p.g(webView, "webView");
        return false;
    }

    public void onExpanded(MraidAdView mraidAdView) {
        p.g(mraidAdView, "mraidAdView");
    }

    public void onMraidAdViewExpired(MraidAdView mraidAdView, IabError iabError) {
        p.g(mraidAdView, "mraidAdView");
        p.g(iabError, "iabError");
        c cVar = this.b;
        a aVar = this.a;
        String message = iabError.getMessage();
        p.f(message, "iabError.message");
        cVar.b(aVar, new Error(message));
    }

    public void onMraidAdViewLoadFailed(MraidAdView mraidAdView, IabError iabError) {
        p.g(mraidAdView, "mraidAdView");
        p.g(iabError, "iabError");
        a aVar = this.a;
        String message = iabError.getMessage();
        p.f(message, "iabError.message");
        aVar.a(new Error(message));
    }

    public void onMraidAdViewPageLoaded(MraidAdView mraidAdView, String str, WebView webView, boolean z) {
        p.g(mraidAdView, "mraidAdView");
        p.g(str, "url");
        p.g(webView, "webView");
        HtmlMeasurer htmlMeasurer = this.d;
        if (htmlMeasurer != null) {
            htmlMeasurer.onViewReady(webView);
        }
        this.b.b(this.a);
    }

    public void onMraidAdViewShowFailed(MraidAdView mraidAdView, IabError iabError) {
        p.g(mraidAdView, "mraidAdView");
        p.g(iabError, "iabError");
        a aVar = this.a;
        String message = iabError.getMessage();
        p.f(message, "iabError.message");
        aVar.b(new Error(message));
    }

    public void onMraidAdViewShown(MraidAdView mraidAdView) {
        p.g(mraidAdView, "mraidAdView");
    }

    public void onMraidLoadedIntention(MraidAdView mraidAdView) {
        p.g(mraidAdView, "mraidAdView");
    }

    public void onOpenPrivacySheet(MraidAdView mraidAdView, PrivacySheetParams privacySheetParams) {
        p.g(mraidAdView, "mraidAdView");
        p.g(privacySheetParams, "privacySheetParams");
    }

    public void onOpenUrlIntention(MraidAdView mraidAdView, String str) {
        p.g(mraidAdView, "mraidAdView");
        p.g(str, "url");
        HtmlMeasurer htmlMeasurer = this.d;
        if (htmlMeasurer != null) {
            htmlMeasurer.onClicked();
        }
        this.c.a(str);
    }

    public void onPlayVideoIntention(MraidAdView mraidAdView, String str) {
        p.g(mraidAdView, "mraidAdView");
        p.g(str, "url");
    }

    public boolean onResizeIntention(MraidAdView mraidAdView, WebView webView, MraidResizeProperties mraidResizeProperties, MraidScreenMetrics mraidScreenMetrics) {
        p.g(mraidAdView, "mraidAdView");
        p.g(webView, "webView");
        p.g(mraidResizeProperties, "mraidResizeProperties");
        p.g(mraidScreenMetrics, "mraidScreenMetrics");
        return false;
    }

    public void onStorePictureIntention(MraidAdView mraidAdView, String str) {
        p.g(mraidAdView, "mraidAdView");
        p.g(str, "url");
        onOpenUrlIntention(mraidAdView, str);
    }

    public void onSyncCustomCloseIntention(MraidAdView mraidAdView, boolean z) {
        p.g(mraidAdView, "mraidAdView");
        this.c.onUseCustomClose(z);
    }
}
