package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.bidmachine.iab.utils.VisibilityTracker;
import pd.d;
import pd.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MraidWebView extends WebView {
    private static final b g = new b(null);
    private final WebViewGestureDetector a;
    private final VisibilityTracker b;
    private MraidWebViewListener c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f206e;
    private boolean f;

    public interface MraidWebViewListener {
        void onViewableChanged(boolean z);
    }

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            MraidWebView.this.a.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    public static final class b extends WebChromeClient {
        private b() {
        }

        private boolean a(JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String str;
            if (consoleMessage == null || consoleMessage.message() == null) {
                return false;
            }
            if (MraidLog.canSendDLog() && !consoleMessage.message().contains("Uncaught ReferenceError")) {
                Object[] objArr = new Object[3];
                objArr[0] = consoleMessage.message();
                if (consoleMessage.sourceId() == null) {
                    str = "";
                } else {
                    str = " at " + consoleMessage.sourceId();
                }
                objArr[1] = str;
                objArr[2] = Integer.valueOf(consoleMessage.lineNumber());
                MraidLog.d("JS console", String.format("%s%s:%d", objArr), new Object[0]);
            }
            if (MraidLog.canSendELog() && consoleMessage.message().contains("AppodealAlert")) {
                MraidLog.e("Appodeal", consoleMessage.message().replace("AppodealAlert:", ""), new Object[0]);
            }
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            MraidLog.d("JS alert", str2, new Object[0]);
            return a(jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            MraidLog.d("JS confirm", str2, new Object[0]);
            return a(jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            MraidLog.d("JS prompt", str2, new Object[0]);
            return a(jsPromptResult);
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public MraidWebView(@NonNull Context context) {
        super(context);
        this.f205d = false;
        this.f206e = false;
        this.f = false;
        setScrollContainer(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setScrollBarStyle(33554432);
        setFocusableInTouchMode(false);
        this.a = new WebViewGestureDetector(context);
        setOnTouchListener(new a());
        setWebChromeClient(g);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setBackgroundColor(0);
        this.b = new VisibilityTracker(context, this, new e(this));
    }

    private void b() {
        MraidLog.d("MraidWebView", "onResume", new Object[0]);
        try {
            onResume();
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th);
        }
        this.f206e = false;
        c();
    }

    private void c() {
        boolean z = !this.f206e && this.b.isVisible();
        if (z != this.f205d) {
            this.f205d = z;
            MraidWebViewListener mraidWebViewListener = this.c;
            if (mraidWebViewListener != null) {
                mraidWebViewListener.onViewableChanged(z);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f = true;
        try {
            reset();
            removeAllViews();
            this.b.release();
            super.destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me2) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me2);
        return super.dispatchTouchEvent(me2);
    }

    public void injectJs(String str) {
        if (isDestroyed()) {
            MraidLog.d("MraidWebView", "can't evaluating js: WebView is destroyed", new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            MraidLog.d("MraidWebView", "can't evaluating js: js is empty", new Object[0]);
            return;
        }
        try {
            MraidLog.d("MraidWebView", "evaluating js: %s", new Object[]{str});
            evaluateJavascript(str, new d());
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th.getMessage(), new Object[0]);
            MraidLog.d("MraidWebView", "loading url: %s", new Object[]{str});
            loadUrl("javascript:" + str);
        }
    }

    public boolean isDestroyed() {
        return this.f;
    }

    public boolean isViewable() {
        return this.f205d;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void onPageFinished() {
        this.b.start();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            b();
        } else {
            a();
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i5, int i6, int i7, int i8, int i10, boolean z) {
        return false;
    }

    public void reset() {
        stopLoading();
        loadUrl("");
        a();
    }

    public void resetClicked() {
        this.a.resetClick();
    }

    public void setListener(@Nullable MraidWebViewListener mraidWebViewListener) {
        this.c = mraidWebViewListener;
    }

    public boolean wasClicked() {
        return this.a.isClicked();
    }

    private void a() {
        MraidLog.d("MraidWebView", "onPause", new Object[0]);
        try {
            onPause();
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th);
        }
        this.f206e = true;
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str) {
        MraidLog.d("MraidWebView", "evaluate js complete: %s", new Object[]{str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z) {
        c();
    }
}
