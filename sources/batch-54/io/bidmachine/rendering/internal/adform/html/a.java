package io.bidmachine.rendering.internal.adform.html;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidPlacementType;
import io.bidmachine.rendering.internal.adform.c;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.HtmlResourceSource;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.Resource;
import io.bidmachine.rendering.model.ResourceSource;
import io.bidmachine.rendering.model.UrlResourceSource;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Utils;
import java.util.List;
import jh.b0;
import jh.s;
import tf.d;
import tf.e;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends io.bidmachine.rendering.internal.adform.a {
    public static final b t = new b(null);
    private final HtmlMeasurer r;
    private MraidAdView s;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.html.a$a, reason: collision with other inner class name */
    public final class C0000a implements io.bidmachine.rendering.internal.repository.a.a {
        public C0000a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(String str) {
            p.g(str, "result");
            a.this.c(str);
        }

        public void onError(Error error) {
            p.g(error, "error");
            a.this.a(error);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdElementParams adElementParams, c cVar, io.bidmachine.rendering.internal.event.b bVar, io.bidmachine.rendering.internal.detector.brokencreative.a aVar2, HtmlMeasurer htmlMeasurer) {
        super(context, aVar, adElementParams, cVar, bVar, aVar2);
        p.g(context, "context");
        p.g(aVar, "repository");
        p.g(adElementParams, "adElementParams");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        this.r = htmlMeasurer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(a aVar) {
        p.g(aVar, "this$0");
        aVar.E();
    }

    private final void d(String str) {
        MediaSource mediaSourceFromUrl = MediaSource.Companion.fromUrl(str);
        if (mediaSourceFromUrl != null) {
            w().a(mediaSourceFromUrl, new C0000a());
            return;
        }
        a(new Error("Invalid adm url (" + str + ')'));
    }

    public void B() {
        super.B();
        HtmlMeasurer htmlMeasurer = this.r;
        if (htmlMeasurer != null) {
            htmlMeasurer.onShown();
        }
    }

    public final void E() {
        UiUtils.onUiThread(new e(this));
    }

    public final List F() {
        try {
            String customParam = h().getCustomParam("features");
            if (customParam != null && customParam.length() > 0) {
                List listD0 = b0.D0(fi.b0.K0(customParam, new String[]{","}, false, 0, 6, null));
                int size = listD0.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) listD0.get(i);
                    int length = str.length() - 1;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 <= length) {
                        boolean z2 = p.i(str.charAt(!z ? i2 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i2++;
                        } else {
                            z = true;
                        }
                    }
                    listD0.set(i, str.subSequence(i2, length + 1).toString());
                }
                return listD0;
            }
        } catch (Exception unused) {
        }
        return s.h();
    }

    public final String G() {
        if (!h().getCustomParams().containsKey("base_url")) {
            return "https://localhost";
        }
        String customParam = h().getCustomParam("base_url");
        if (Utils.isUrlValid(customParam)) {
            return customParam;
        }
        return null;
    }

    public final MraidPlacementType H() {
        String customParam = h().getCustomParam("placement_type");
        if (p.b(customParam, "fullscreen")) {
            return MraidPlacementType.INTERSTITIAL;
        }
        if (p.b(customParam, "view")) {
            return MraidPlacementType.INLINE;
        }
        return null;
    }

    @Override // io.bidmachine.rendering.internal.c
    public void c() {
        String source;
        Resource resource = h().getResource();
        ResourceSource source2 = resource != null ? resource.getSource() : null;
        if (source2 == null) {
            source = h().getSource();
        } else {
            if (!(source2 instanceof HtmlResourceSource)) {
                if (source2 instanceof UrlResourceSource) {
                    d(((UrlResourceSource) source2).getUrl());
                    return;
                }
                a(new Error("Invalid resource type (" + source2.getClass().getSimpleName() + "), it should be HtmlResourceSource or UrlResourceSource"));
                return;
            }
            source = ((HtmlResourceSource) source2).getHtml();
        }
        c(source);
    }

    @Override // io.bidmachine.rendering.internal.c
    public void o() {
        ih.s sVar;
        MraidAdView mraidAdView = this.s;
        if (mraidAdView != null) {
            mraidAdView.handleRedirectView();
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            super.o();
        }
    }

    public View x() {
        return this.s;
    }

    public void z() {
        ih.s sVar;
        HtmlMeasurer htmlMeasurer = this.r;
        if (htmlMeasurer != null) {
            htmlMeasurer.destroy(new tf.a(this));
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            E();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar) {
        p.g(aVar, "this$0");
        MraidAdView mraidAdView = aVar.s;
        if (mraidAdView != null) {
            mraidAdView.destroy();
        }
        aVar.s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        String strPrepareCreativeForMeasure;
        if (str == null || str.length() == 0) {
            a(new Error("Adm is null or empty"));
            return;
        }
        HtmlMeasurer htmlMeasurer = this.r;
        if (htmlMeasurer != null && (strPrepareCreativeForMeasure = htmlMeasurer.prepareCreativeForMeasure(str)) != null) {
            str = strPrepareCreativeForMeasure;
        }
        p.f(str, "htmlMeasurer?.prepareCre…iveForMeasure(adm) ?: adm");
        UiUtils.onUiThread(new tf.c(this, H(), G(), str));
    }

    public final void b(Error error) {
        p.g(error, "error");
        HtmlMeasurer htmlMeasurer = this.r;
        if (htmlMeasurer != null) {
            htmlMeasurer.onError(error);
        }
        t().a(this, error);
    }

    @Override // io.bidmachine.rendering.internal.c
    public void d() {
        UiUtils.onUiThread(new d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar, MraidPlacementType mraidPlacementType, String str, String str2) {
        p.g(aVar, "this$0");
        p.g(str2, "$preparedSource");
        try {
            Context contextV = aVar.v();
            List listF = aVar.F();
            c cVarT = aVar.t();
            io.bidmachine.rendering.internal.event.b bVarQ = aVar.q();
            p.f(bVarQ, "eventCallback");
            MraidAdView mraidAdView = new MraidAdView(contextV, mraidPlacementType, str, null, listF, null, new io.bidmachine.rendering.internal.adform.html.b(aVar, cVarT, bVarQ, aVar.r));
            mraidAdView.load(str2);
            HtmlMeasurer htmlMeasurer = aVar.r;
            if (htmlMeasurer != null) {
                htmlMeasurer.onViewCreated(mraidAdView.getWebView());
            }
            aVar.s = mraidAdView;
        } catch (Throwable th) {
            o.b(th);
            aVar.a(Error.Companion.create(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(a aVar) {
        p.g(aVar, "this$0");
        MraidAdView mraidAdView = aVar.s;
        if (mraidAdView != null) {
            mraidAdView.show();
            aVar.B();
        }
    }

    @Override // io.bidmachine.rendering.internal.c
    public void a(ViewGroup viewGroup) {
        p.g(viewGroup, "viewGroup");
        UiUtils.onUiThread(new tf.b(this, viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar, ViewGroup viewGroup) {
        p.g(aVar, "this$0");
        p.g(viewGroup, "$viewGroup");
        MraidAdView mraidAdView = aVar.s;
        HtmlMeasurer htmlMeasurer = aVar.r;
        if (htmlMeasurer == null || mraidAdView == null) {
            return;
        }
        htmlMeasurer.onViewAddedToContainer(mraidAdView.getWebView(), viewGroup);
    }

    public final void a(Error error) {
        p.g(error, "error");
        HtmlMeasurer htmlMeasurer = this.r;
        if (htmlMeasurer != null) {
            htmlMeasurer.onError(error);
        }
        t().c(this, error);
    }
}
