package com.mgs.carparking.basecommon.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.esmoviecine.movie_es.R;
import com.google.android.material.appbar.AppBarLayout;
import com.mgs.carparking.basecommon.widget.VariedTextView;
import com.opensource.svgaplayer.proto.ShapeEntity;
import f9.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BarActivity extends BaseActivity {
    public FrameLayout c;
    public FrameLayout d;
    public View e;
    public boolean b = false;
    public boolean f = false;
    public int g = 0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((InputMethodManager) BarActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ f9.c a;

        public b(f9.c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f9.c cVar = this.a;
            if (cVar != null) {
                cVar.apply();
            } else {
                BarActivity.this.onBackPressed();
            }
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ f9.c a;

        public c(f9.c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f9.c cVar = this.a;
            if (cVar != null) {
                cVar.apply();
            }
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ f9.c a;

        public d(f9.c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f9.c cVar = this.a;
            if (cVar != null) {
                cVar.apply();
            }
        }
    }

    public void setActionBarRight(f9.c cVar) {
        setActionBarRight(null, cVar);
    }

    public void setActionBarTitle(@Nullable String str) {
        setActionBarTitle(str, false, null);
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.activity_base_layout, (ViewGroup) null, false);
        this.e = viewInflate;
        super.setContentView(viewInflate);
        this.c = (FrameLayout) findViewById(R.id.contentParent);
        setContentView(LayoutInflater.from(this).inflate(i, (ViewGroup) this.c, false));
    }

    public boolean isCreateActionBar() {
        return this.b;
    }

    public void setActionBarBg(@ColorInt int i) {
        if (!this.b) {
            throw new NullPointerException("createActionBar false");
        }
        ((AppBarLayout) findViewById(R.id.rootActionBarView)).setBackgroundColor(i);
    }

    public void setActionBarRight(@Nullable String str, f9.c cVar) {
        if (!this.b) {
            throw new NullPointerException("createActionBar false");
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.flRightButton);
        TextView textView = (TextView) findViewById(R.id.rightText);
        textView.setVisibility(0);
        if (str != null) {
            textView.setText(str);
        }
        frameLayout.setOnClickListener(new c(cVar));
    }

    public void setActionBarTitle(boolean z, f9.c cVar) {
        setActionBarTitle(ShapeEntity.ShapeArgs.DEFAULT_D, z, cVar);
    }

    public void setActionLeftIcon(@DrawableRes int i, f9.c cVar) {
        if (!this.b) {
            throw new NullPointerException("createActionBar false");
        }
        ImageView imageView = (ImageView) findViewById(R.id.leftImage);
        ((VariedTextView) findViewById(R.id.leftButton)).setVisibility(8);
        imageView.setVisibility(0);
        imageView.setBackgroundResource(i);
        imageView.setOnClickListener(new d(cVar));
    }

    public void setActionTitleColor(@ColorInt int i) {
        if (!this.b) {
            throw new NullPointerException("createActionBar false");
        }
        ((TextView) findViewById(R.id.title)).setTextColor(i);
    }

    public void setCreateActionBar(boolean z) {
        this.b = z;
    }

    public void setFitsSystemWindows(boolean z) {
        View view = this.e;
        if (view != null) {
            view.setFitsSystemWindows(z);
        }
        this.f = z;
    }

    @NonNull
    public View getActionBarContentView(FrameLayout frameLayout) {
        return LayoutInflater.from(this).inflate(R.layout.action_bar_header, (ViewGroup) frameLayout, false);
    }

    @Override // com.mgs.carparking.basecommon.ui.BaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        f.c(this);
    }

    @Override // com.mgs.carparking.basecommon.ui.BaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public void setActionBarTitle(@Nullable String str, boolean z, f9.c cVar) {
        if (!this.b) {
            v8.a.a(BarActivity.class, "createActionBar false");
        }
        TextView textView = (TextView) findViewById(R.id.title);
        VariedTextView variedTextView = (VariedTextView) findViewById(R.id.leftButton);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
        variedTextView.setVisibility(z ? 0 : 8);
        if (z) {
            variedTextView.setOnClickListener(new b(cVar));
        }
    }

    public void setContentView(int i, boolean z) {
        setCreateActionBar(z);
        setContentView(i);
    }

    public void setContentView(View view, boolean z) {
        setCreateActionBar(z);
        setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        if (this.c == null) {
            super.setContentView(R.layout.activity_base_layout);
            this.e = findViewById(R.id.rootView);
            this.c = (FrameLayout) findViewById(R.id.contentParent);
        }
        this.e.setFitsSystemWindows(this.f);
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new a());
        }
        this.c.addView(view);
        if (this.b) {
            FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.barRootView);
            this.d = frameLayout2;
            frameLayout2.setVisibility(0);
            View actionBarContentView = getActionBarContentView(this.d);
            if (actionBarContentView != null) {
                this.d.addView(actionBarContentView);
                return;
            }
            throw new NullPointerException("createActionBar cannot are return for null");
        }
    }
}
