package com.mgs.carparking.ui.mine.feedback;

import ak.o;
import ak.r;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.databinding.ViewDataBinding;
import com.esmoviecine.movie_es.R;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrors;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityFeedbackBinding;
import com.mgs.carparking.model.FEEDBACKVIEWMODEL;
import com.tbruyelle.rxpermissions2.RxPermissions;
import da.f0;
import da.s;
import j9.n;
import java.io.File;
import me.goldze.mvvmhabit.base.BaseApplication;
import x9.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FeedbackActivity extends BaseActivity<ActivityFeedbackBinding, FEEDBACKVIEWMODEL> implements f0.a {
    public String f;
    public int g;
    public sa.a h;

    public class a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((FEEDBACKVIEWMODEL) ((BaseActivity) FeedbackActivity.this).b).o.set(editable.toString().trim());
            ((FEEDBACKVIEWMODEL) ((BaseActivity) FeedbackActivity.this).b).n.set(editable.toString().length() + "/200");
        }
    }

    public class b implements sa.a.d {
        public b() {
        }

        public void a(int i) {
            FeedbackActivity.this.camera(i);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ActivityFeedbackBinding) ((BaseActivity) FeedbackActivity.this).a).g.scrollTo(0, AdapterErrors.ADAPTER_ERROR_INTERNAL);
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_feedback;
    }

    public int initVariableId() {
        return 7;
    }

    public void onSoftKeyboardClosed() {
    }

    public final void w(int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(n nVar) throws Exception {
        ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).p.set(Boolean.valueOf(nVar.a()));
    }

    public void camera(int i) {
        h(new RxPermissions(this).request("android.permission.CAMERA").subscribe(new x9.a(this, i)));
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public FEEDBACKVIEWMODEL m330initViewModel() {
        return new FEEDBACKVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public final void r() {
        new Handler().postDelayed(new c(), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(int i, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            if (i == 2) {
                w(1, 101);
            } else if (i == 1) {
                w(2, 102);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Void r4) {
        s.b().a(this);
        if (this.h == null) {
            this.h = new sa.a(this);
        }
        this.h.showAtLocation(((ActivityFeedbackBinding) ((BaseActivity) this).a).b, 80, 0, 0);
        this.h.a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(String str) {
        da.a.a(this, str);
    }

    public void initData() {
        super.initData();
        this.f = getIntent().getStringExtra("content");
        int intExtra = getIntent().getIntExtra("flag", 0);
        this.g = intExtra;
        if (intExtra == 1 && !o.b(this.f)) {
            ((ActivityFeedbackBinding) ((BaseActivity) this).a).b.setText(this.f + "  " + r.a().getResources().getString(R.string.str_txt_feed_find_movie));
            ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
            ((ActivityFeedbackBinding) viewDataBinding).b.setSelection(((ActivityFeedbackBinding) viewDataBinding).b.length());
            ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).o.set(this.f + "  " + r.a().getResources().getString(R.string.str_txt_feed_find_movie));
        } else if (this.g == 3) {
            ((ActivityFeedbackBinding) ((BaseActivity) this).a).b.setHint(r.a().getResources().getString(R.string.str_account_input));
        } else if (!o.b(this.f)) {
            ((ActivityFeedbackBinding) ((BaseActivity) this).a).b.setText(this.f + "  " + r.a().getResources().getString(R.string.str_txt_feed_play_movie));
            ViewDataBinding viewDataBinding2 = ((BaseActivity) this).a;
            ((ActivityFeedbackBinding) viewDataBinding2).b.setSelection(((ActivityFeedbackBinding) viewDataBinding2).b.length());
            ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).o.set(this.f + "  " + r.a().getResources().getString(R.string.str_txt_feed_play_movie));
        }
        ((ActivityFeedbackBinding) ((BaseActivity) this).a).b.requestFocus();
        new f0(((ActivityFeedbackBinding) ((BaseActivity) this).a).g).a(this);
        ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).getType(this.g);
        ((ActivityFeedbackBinding) ((BaseActivity) this).a).b.addTextChangedListener(new a());
    }

    public void initViewObservable() {
        super.initViewObservable();
        h(nj.a.a().e(n.class).subscribe(new x9.b(this)));
        ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).q.observe(this, new x9.c(this));
        ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).t.observe(this, new d(this));
    }

    @Override // android.app.Activity
    @RequiresApi(api = 26)
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 101 && intent != null) {
            String stringExtra = intent.getStringExtra("result");
            if (!o.b(stringExtra)) {
                File file = new File(stringExtra);
                ((ActivityFeedbackBinding) ((BaseActivity) this).a).d.setImageURI(Uri.fromFile(file));
                ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).r.set(Boolean.TRUE);
                ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).z(file);
                Log.v("wht获取返回的图片路径--1", stringExtra);
                return;
            }
            return;
        }
        if (i == 102 && intent != null) {
            for (String str : intent.getStringArrayListExtra("result")) {
                Log.v("wht获取返回的图片路径--2", str);
                if (!o.b(str)) {
                    File file2 = new File(str);
                    ((ActivityFeedbackBinding) ((BaseActivity) this).a).d.setImageURI(Uri.fromFile(file2));
                    ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).r.set(Boolean.TRUE);
                    ((FEEDBACKVIEWMODEL) ((BaseActivity) this).b).z(file2);
                }
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ak.n.a(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        sa.a aVar = this.h;
        if (aVar != null) {
            if (aVar.isShowing()) {
                this.h.dismiss();
            }
            this.h = null;
        }
    }

    public void onSoftKeyboardOpened(int i) {
        r();
    }
}
