package com.mgs.carparking.ui.spiel;

import ak.n;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.databinding.FragmentSpielBinding;
import com.mgs.carparking.model.SPIELVIEWMODEL;
import da.l0;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class SpielFragment extends BaseFragment<FragmentSpielBinding, SPIELVIEWMODEL> implements va.a {

    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i == 100) {
                ((FragmentSpielBinding) ((BaseFragment) SpielFragment.this).binding).c.setVisibility(8);
            } else {
                ((FragmentSpielBinding) ((BaseFragment) SpielFragment.this).binding).c.setProgress(i);
            }
            super.onProgressChanged(webView, i);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((FragmentSpielBinding) ((BaseFragment) SpielFragment.this).binding).d.canGoBack()) {
                ((FragmentSpielBinding) ((BaseFragment) SpielFragment.this).binding).d.goBack();
            }
        }
    }

    public class c {
        public c() {
        }

        @JavascriptInterface
        public void gotoBrowser(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    da.a.a(SpielFragment.this.getContext(), str);
                } catch (Exception unused) {
                }
            }
        }
    }

    public BaseFragment getFragment() {
        return this;
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_spiel;
    }

    public int initVariableId() {
        return 7;
    }

    public void onMenuItemClick() {
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public SPIELVIEWMODEL m885initViewModel() {
        return new SPIELVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public void initWebView() {
        WebSettings settings = ((FragmentSpielBinding) ((BaseFragment) this).binding).d.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("GBK");
        ((FragmentSpielBinding) ((BaseFragment) this).binding).d.setVerticalScrollbarOverlay(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setCacheMode(-1);
        settings.setDisplayZoomControls(false);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDomStorageEnabled(true);
        ((FragmentSpielBinding) ((BaseFragment) this).binding).d.addJavascriptInterface(new c(), "Netandroid");
        ((FragmentSpielBinding) ((BaseFragment) this).binding).d.setWebViewClient(new WebViewClient());
        settings.setMixedContentMode(0);
        f9.b.f("链接为：");
        ((FragmentSpielBinding) ((BaseFragment) this).binding).d.loadUrl(l0.M());
        ((FragmentSpielBinding) ((BaseFragment) this).binding).d.setWebChromeClient(new a());
        ((FragmentSpielBinding) ((BaseFragment) this).binding).b.setOnClickListener(new b());
    }

    public void initData() {
        super.initData();
        initWebView();
    }

    public void initViewObservable() {
        super.initViewObservable();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(getActivity());
    }

    public void onDestroyView() {
        super.onDestroyView();
        ViewDataBinding viewDataBinding = ((BaseFragment) this).binding;
        if (((FragmentSpielBinding) viewDataBinding).d != null) {
            ((FragmentSpielBinding) viewDataBinding).d.setWebChromeClient(null);
            ((FragmentSpielBinding) ((BaseFragment) this).binding).d.setWebViewClient(null);
            ((FragmentSpielBinding) ((BaseFragment) this).binding).d.getSettings().setJavaScriptEnabled(false);
            ((FragmentSpielBinding) ((BaseFragment) this).binding).d.clearCache(true);
        }
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        ViewDataBinding viewDataBinding = ((BaseFragment) this).binding;
        if (((FragmentSpielBinding) viewDataBinding).d != null) {
            if (z) {
                ((FragmentSpielBinding) viewDataBinding).d.onPause();
            } else {
                ((FragmentSpielBinding) viewDataBinding).d.onResume();
            }
        }
    }
}
