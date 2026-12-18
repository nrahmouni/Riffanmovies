package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.media3.exoplayer.upstream.experimental.SlidingPercentileBandwidthStatistic;
import io.bidmachine.protobuf.analytics.AuctionContext;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c {

    @Nullable
    public b a;

    @Nullable
    public sg.bigo.ads.common.ac.a b;
    public boolean c;
    public boolean d;

    @NonNull
    private final n e;

    @NonNull
    private final h f;

    @Nullable
    private C0027c g;
    private final WebViewClient h;

    /* JADX INFO: renamed from: sg.bigo.ads.core.mraid.c$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g.f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[g.d.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[g.e.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[g.g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[g.h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.i.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.j.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[g.k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public interface a extends b {
        void a(String str, String str2);
    }

    public interface b {
        void a();

        void a(int i, int i2, int i3, int i4, @NonNull sg.bigo.ads.core.mraid.a.a.a aVar, boolean z);

        void a(String str);

        void a(String str, @Nullable sg.bigo.ads.common.i iVar);

        void a(String str, boolean z);

        void a(sg.bigo.ads.core.mraid.b bVar);

        void a(boolean z);

        void a(boolean z, i iVar);

        boolean a(@NonNull JsResult jsResult);

        void b();

        void b(boolean z);

        void c();

        boolean d();

        void e();

        void f();
    }

    /* JADX INFO: renamed from: sg.bigo.ads.core.mraid.c$c, reason: collision with other inner class name */
    public static class C0027c extends sg.bigo.ads.core.h.b {
        public boolean a;

        @Nullable
        private a b;

        @Nullable
        private p c;
        private sg.bigo.ads.common.i d;

        /* JADX INFO: renamed from: sg.bigo.ads.core.mraid.c$c$a */
        public interface a {
            void a(sg.bigo.ads.core.mraid.b bVar);

            void a(boolean z);
        }

        private C0027c(Context context) {
            super(context);
            this.d = new sg.bigo.ads.common.i();
            this.c = new p(this);
            this.c.d = new p.b() { // from class: sg.bigo.ads.core.mraid.c.c.1
                public final void a(boolean z, sg.bigo.ads.core.mraid.b bVar) {
                    C0027c.this.setMraidViewable(z);
                    C0027c.a(C0027c.this, bVar);
                }
            };
        }

        public /* synthetic */ C0027c(Context context, byte b) {
            this(context);
        }

        public static /* synthetic */ void a(C0027c c0027c, sg.bigo.ads.core.mraid.b bVar) {
            a aVar = c0027c.b;
            if (aVar != null) {
                aVar.a(bVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMraidViewable(boolean z) {
            if (this.a == z) {
                return;
            }
            this.a = z;
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(z);
            }
        }

        @Override // android.webkit.WebView
        public final void destroy() {
            super.destroy();
            setWebChromeClient(null);
            setWebViewClient(null);
            this.c = null;
            this.b = null;
        }

        @Nullable
        public final sg.bigo.ads.common.i getClickPoints() {
            return this.d;
        }

        @Override // android.webkit.WebView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 1) {
                this.d.b = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            if (motionEvent.getActionMasked() == 0) {
                this.d.a = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        public final void onVisibilityChanged(@NonNull View view, int i) {
            super.onVisibilityChanged(view, i);
            if (this.c == null) {
                setMraidViewable(i == 0);
            } else if (i != 0) {
                setMraidViewable(false);
            }
        }

        public final void setVisibilityChangedListener(@Nullable a aVar) {
            this.b = aVar;
        }
    }

    public c(@Nullable n nVar) {
        this(nVar, new h());
    }

    @VisibleForTesting
    private c(@Nullable n nVar, @NonNull h hVar) {
        this.d = false;
        this.h = new k() { // from class: sg.bigo.ads.core.mraid.c.4
            public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                c cVar = c.this;
                sg.bigo.ads.common.t.a.a(0, "MraidBridge", (renderProcessGoneDetail == null || !renderProcessGoneDetail.didCrash()) ? "Render process is gone" : "Render process has crashed");
                cVar.a();
                b bVar = cVar.a;
                if (bVar != null) {
                    bVar.c();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(@NonNull WebView webView, @NonNull String str) {
                super.onPageFinished(webView, str);
                c cVar = c.this;
                if (cVar.c) {
                    return;
                }
                cVar.c = true;
                b bVar = cVar.a;
                if (bVar != null) {
                    bVar.a();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(@NonNull WebView webView, int i, @NonNull String str, @NonNull String str2) {
                sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Error: ".concat(String.valueOf(str)));
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(@NonNull WebView webView, String str) {
                return c.this.d(str);
            }
        };
        this.e = nVar;
        this.f = hVar;
    }

    private static int a(int i, int i2) throws d {
        if (i < i2 || i > 100000) {
            throw new d("Integer parameter out of range: ".concat(String.valueOf(i)));
        }
        return i;
    }

    @NonNull
    private static String a(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    @NonNull
    private static Map<String, String> a(@NonNull Uri uri) {
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, TextUtils.join(",", uri.getQueryParameters(str)));
        }
        return map;
    }

    @Nullable
    public static C0027c a(@NonNull Context context) {
        try {
            return new C0027c(context, (byte) 0);
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(3000, 10100, Log.getStackTraceString(e));
            return null;
        }
    }

    private static boolean a(@Nullable String str, boolean z) {
        return str == null ? z : g(str);
    }

    private static boolean a(@NonNull Map<String, String> map) {
        return a(map.get("shouldUseCustomClose"), false);
    }

    @NonNull
    private static String b(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    private boolean d() {
        sg.bigo.ads.common.ac.a aVar = this.b;
        if (aVar == null) {
            return false;
        }
        if (this.d) {
            return aVar.a.a;
        }
        return aVar.a();
    }

    private static String e(String str) throws d {
        if (str != null) {
            return str;
        }
        throw new d("Parameter cannot be null");
    }

    private static int f(@NonNull String str) throws d {
        try {
            return Integer.parseInt(str, 10);
        } catch (NumberFormatException unused) {
            throw new d("Invalid numeric parameter: ".concat(String.valueOf(str)));
        }
    }

    private static boolean g(String str) throws d {
        if ("true".equals(str)) {
            return true;
        }
        if ("false".equals(str)) {
            return false;
        }
        throw new d("Invalid boolean parameter: ".concat(String.valueOf(str)));
    }

    public final void a() {
        C0027c c0027c = this.g;
        if (c0027c != null) {
            c0027c.setOnTouchListener(null);
            this.g.setVisibilityChangedListener(null);
            this.g.destroy();
            this.g = null;
        }
    }

    public final void a(@NonNull String str) {
        if (this.g == null) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "MRAID bridge called setContentHtml before WebView was attached");
            return;
        }
        this.c = false;
        sg.bigo.ads.common.t.a.a(0, 3, "MraidBridge", "MraidBridge setContentHtml");
        this.g.loadDataWithBaseURL("https://mraid.bigo.sg", str, "text/html", null, null);
    }

    public final void a(sg.bigo.ads.core.mraid.b bVar) {
        StringBuilder sb2 = new StringBuilder("mraidbridge.notifyExposureChangeEvent(");
        sb2.append(String.valueOf(bVar.a) + ", " + sg.bigo.ads.core.mraid.b.a(bVar.b) + ", " + sg.bigo.ads.core.mraid.b.a(bVar.c));
        sb2.append(");");
        c(sb2.toString());
    }

    public final void a(@NonNull C0027c c0027c) {
        this.g = c0027c;
        c0027c.getSettings().setJavaScriptEnabled(true);
        if (this.e == n.b) {
            c0027c.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.g.setScrollContainer(false);
        this.g.setVerticalScrollBarEnabled(false);
        this.g.setHorizontalScrollBarEnabled(false);
        this.g.setBackgroundColor(0);
        this.g.setWebViewClient(this.h);
        this.g.setWebChromeClient(new sg.bigo.ads.core.h.c() { // from class: sg.bigo.ads.core.mraid.c.1
            public final void a(WebView webView, String str, String str2) {
                super.a(webView, str, str2);
                b bVar = c.this.a;
                if (bVar == null || !(bVar instanceof a)) {
                    return;
                }
                ((a) bVar).a(str, str2);
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage) {
                b bVar = c.this.a;
                return bVar != null ? bVar.d() : super.onConsoleMessage(consoleMessage);
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(@NonNull WebView webView, @NonNull String str, @NonNull String str2, @NonNull JsResult jsResult) {
                b bVar = c.this.a;
                return bVar != null ? bVar.a(jsResult) : super.onJsAlert(webView, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
            }
        });
        this.b = new sg.bigo.ads.common.ac.a(this.g.getContext());
        this.g.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.c.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                c.this.b.onTouchEvent(motionEvent);
                int action = motionEvent.getAction();
                if ((action != 0 && action != 1) || view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            }
        });
        this.g.setVisibilityChangedListener(new C0027c.a() { // from class: sg.bigo.ads.core.mraid.c.3
            @Override // sg.bigo.ads.core.mraid.c.C0027c.a
            public final void a(sg.bigo.ads.core.mraid.b bVar) {
                b bVar2 = c.this.a;
                if (bVar2 != null) {
                    bVar2.a(bVar);
                }
            }

            @Override // sg.bigo.ads.core.mraid.c.C0027c.a
            public final void a(boolean z) {
                b bVar = c.this.a;
                if (bVar != null) {
                    bVar.a(z);
                }
            }
        });
    }

    public final void a(@NonNull g gVar, @NonNull String str) {
        c("window.mraidbridge.notifyErrorEvent(" + JSONObject.quote(gVar.l) + ", " + JSONObject.quote(str) + ")");
    }

    public final void a(@NonNull j jVar) {
        String str;
        StringBuilder sb2 = new StringBuilder("mraidbridge.setScreenSize(");
        sb2.append(b(jVar.b));
        sb2.append(");mraidbridge.setMaxSize(");
        sb2.append(b(jVar.d));
        sb2.append(");mraidbridge.setCurrentPosition(");
        sb2.append(a(jVar.f));
        sb2.append(");mraidbridge.setDefaultPosition(");
        sb2.append(a(jVar.h));
        sb2.append(");mraidbridge.setCurrentAppOrientation(");
        C0027c c0027c = this.g;
        if (c0027c == null) {
            str = "";
        } else {
            Context context = c0027c.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            String str2 = context.getResources().getConfiguration().orientation == 2 ? "landscape" : "portrait";
            boolean z = false;
            if (activity == null) {
                sg.bigo.ads.common.t.a.a(0, 3, "MraidBridge", "Context is not an Activity, set locked to false");
            } else if (activity.getRequestedOrientation() != -1) {
                z = true;
            }
            str = "'" + str2 + "', " + z;
        }
        sb2.append(str);
        sb2.append(")");
        c(sb2.toString());
        c("mraidbridge.notifySizeChangeEvent(" + b(jVar.f) + ")");
    }

    public final void a(n nVar) {
        c("mraidbridge.setPlacementType(" + JSONObject.quote(nVar.toString().toLowerCase(Locale.US)) + ")");
    }

    public final void a(o oVar) {
        c("mraidbridge.setState(" + JSONObject.quote(oVar.toString().toLowerCase(Locale.US)) + ")");
    }

    public final void a(boolean z) {
        c("mraidbridge.setIsViewable(" + z + ")");
    }

    public final void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        c("mraidbridge.setSupports(" + z + "," + z2 + "," + z3 + "," + z4 + "," + z5 + ")");
    }

    public final void b(String str) {
        C0027c c0027c = this.g;
        if (c0027c == null) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "MRAID bridge called setContentHtml while WebView was not attached");
        } else {
            this.c = false;
            c0027c.loadUrl(str);
        }
    }

    public final boolean b() {
        C0027c c0027c = this.g;
        return c0027c != null && c0027c.a;
    }

    public final void c(@NonNull String str) {
        if (this.g == null) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Attempted to inject Javascript into MRAID WebView while was not attached:\n\t".concat(String.valueOf(str)));
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "MraidBridge", "Injecting Javascript into MRAID WebView:\n\t".concat(String.valueOf(str)));
            this.g.loadUrl("javascript:".concat(String.valueOf(str)));
        }
    }

    public final boolean c() {
        return this.g != null;
    }

    @VisibleForTesting
    public final boolean d(String str) {
        sg.bigo.ads.core.mraid.a.a.a aVar;
        sg.bigo.ads.core.mraid.a.a.a aVar2;
        i iVar;
        b bVar;
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return true;
            }
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if ("mopub".equals(scheme)) {
                if ("failLoad".equals(host) && this.e == n.a && (bVar = this.a) != null) {
                    bVar.b();
                }
                return true;
            }
            if (d() && !"mraid".equals(scheme)) {
                try {
                    StringBuilder sb2 = new StringBuilder("mraid://open?url=");
                    try {
                        sb2.append(URLEncoder.encode(str, "UTF-8"));
                        uri = Uri.parse(sb2.toString());
                        host = uri.getHost();
                        scheme = uri.getScheme();
                    } catch (UnsupportedEncodingException unused) {
                        sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Invalid MRAID URL encoding: ".concat(String.valueOf(str)));
                        a(g.e, "Non-mraid URL is invalid");
                        return false;
                    }
                } catch (UnsupportedEncodingException unused2) {
                }
            }
            if (!"mraid".equals(scheme)) {
                sg.bigo.ads.common.ac.a aVar3 = this.b;
                return aVar3 != null && aVar3.a();
            }
            final g gVarA = g.a(host);
            try {
                Map<String, String> mapA = a(uri);
                if (gVarA.a(this.e) && !d()) {
                    throw new d("Cannot execute this command unless the user clicks");
                }
                if (this.a == null) {
                    throw new d("Invalid state to execute this command");
                }
                if (this.g == null) {
                    throw new d("The current WebView is being destroyed");
                }
                switch (AnonymousClass6.a[gVarA.ordinal()]) {
                    case 1:
                        this.a.f();
                        break;
                    case 2:
                        int iA = a(f(mapA.get("width")), 0);
                        int iA2 = a(f(mapA.get("height")), 0);
                        int iA3 = a(f(mapA.get("offsetX")), -100000);
                        int iA4 = a(f(mapA.get("offsetY")), -100000);
                        String str2 = mapA.get("customClosePosition");
                        sg.bigo.ads.core.mraid.a.a.a aVar4 = sg.bigo.ads.core.mraid.a.a.a.c;
                        if (TextUtils.isEmpty(str2)) {
                            aVar2 = aVar4;
                        } else {
                            if (str2.equals("top-left")) {
                                aVar = sg.bigo.ads.core.mraid.a.a.a.a;
                            } else if (str2.equals("top-right")) {
                                aVar2 = aVar4;
                            } else if (str2.equals("center")) {
                                aVar = sg.bigo.ads.core.mraid.a.a.a.d;
                            } else if (str2.equals("bottom-left")) {
                                aVar = sg.bigo.ads.core.mraid.a.a.a.e;
                            } else if (str2.equals("bottom-right")) {
                                aVar = sg.bigo.ads.core.mraid.a.a.a.g;
                            } else if (str2.equals("top-center")) {
                                aVar = sg.bigo.ads.core.mraid.a.a.a.b;
                            } else {
                                if (!str2.equals("bottom-center")) {
                                    throw new d("Invalid close position: ".concat(str2));
                                }
                                aVar = sg.bigo.ads.core.mraid.a.a.a.f;
                            }
                            aVar2 = aVar;
                        }
                        this.a.a(iA, iA2, iA3, iA4, aVar2, a(mapA.get("allowOffscreen"), true));
                        this.a.b(false);
                        break;
                    case 3:
                        this.a.e();
                        break;
                    case 4:
                        this.a.a(mapA.get("url"), a(mapA));
                        break;
                    case 5:
                        this.a.b(a(mapA));
                        break;
                    case 6:
                        this.a.a(e(mapA.get("url")), this.g.getClickPoints());
                        break;
                    case AuctionContext.PLACEMENT_FIELD_NUMBER /* 7 */:
                        boolean zG = g(mapA.get("allowOrientationChange"));
                        String str3 = mapA.get("forceOrientation");
                        if ("portrait".equals(str3)) {
                            iVar = i.a;
                        } else if ("landscape".equals(str3)) {
                            iVar = i.b;
                        } else {
                            if (!"none".equals(str3)) {
                                throw new d("Invalid orientation: ".concat(String.valueOf(str3)));
                            }
                            iVar = i.c;
                        }
                        this.a.a(zG, iVar);
                        break;
                    case 8:
                        this.a.a(e(mapA.get("uri")));
                        break;
                    case 9:
                        String strE = e(mapA.get("uri"));
                        h hVar = this.f;
                        Context context = this.g.getContext();
                        h.c cVar = new h.c() { // from class: sg.bigo.ads.core.mraid.c.5
                            public final void a(d dVar) {
                                c.this.a(gVarA, dVar.getMessage());
                            }
                        };
                        if (!h.c(context)) {
                            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Error downloading file - the device does not have an SD card mounted, or the Android permission is not granted.");
                            throw new d("Error downloading file  - the device does not have an SD card mounted, or the Android permission is not granted.");
                        }
                        if (!(context instanceof Activity)) {
                            Toast.makeText(context, "Downloading image", 0).show();
                            hVar.a(context, strE, cVar);
                        } else {
                            new AlertDialog.Builder(context).setTitle("Save Image").setMessage("Download image to Picture gallery?").setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).setPositiveButton("Okay", new h.3(hVar, context, strE, cVar)).setCancelable(true).show();
                        }
                        break;
                        break;
                    case SlidingPercentileBandwidthStatistic.DEFAULT_MAX_SAMPLES_COUNT /* 10 */:
                        h.a(this.g.getContext(), mapA);
                        break;
                    case 11:
                        throw new d("Unspecified MRAID Javascript command");
                }
                c("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(gVarA.l) + ")");
                return true;
            } catch (IllegalArgumentException | d e) {
                a(gVarA, e.getMessage());
            }
        } catch (Exception unused3) {
            return true;
        }
    }
}
