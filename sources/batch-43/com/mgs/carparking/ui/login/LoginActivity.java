package com.mgs.carparking.ui.login;

import ak.n;
import ak.o;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.databinding.ViewDataBinding;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityLoginBinding;
import com.mgs.carparking.model.LOGINVIEWMODEL;
import j9.c0;
import me.goldze.mvvmhabit.base.BaseApplication;
import s9.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class LoginActivity extends BaseActivity<ActivityLoginBinding, LOGINVIEWMODEL> {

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
            if (((String) ((LOGINVIEWMODEL) ((BaseActivity) LoginActivity.this).b).e.get()).length() <= 0 || ((String) ((LOGINVIEWMODEL) ((BaseActivity) LoginActivity.this).b).f.get()).length() <= 0) {
                ((ActivityLoginBinding) ((BaseActivity) LoginActivity.this).a).a.setEnabled(false);
                ((ActivityLoginBinding) ((BaseActivity) LoginActivity.this).a).a.setBackground(LoginActivity.this.getResources().getDrawable(R.drawable.shape_login_submit_no_click));
            } else {
                ((ActivityLoginBinding) ((BaseActivity) LoginActivity.this).a).a.setEnabled(true);
                ((ActivityLoginBinding) ((BaseActivity) LoginActivity.this).a).a.setBackground(LoginActivity.this.getResources().getDrawable(R.drawable.shape_login_submit_click));
            }
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_login;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(Void r2) {
        if (((ActivityLoginBinding) ((BaseActivity) this).a).b.getInputType() == 129) {
            ((ActivityLoginBinding) ((BaseActivity) this).a).b.setInputType(128);
            ((ActivityLoginBinding) ((BaseActivity) this).a).d.setImageResource(R.drawable.ic_login_password_show);
            if (o.b(((ActivityLoginBinding) ((BaseActivity) this).a).b.getText().toString().trim())) {
                return;
            }
            ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
            ((ActivityLoginBinding) viewDataBinding).b.setSelection(((ActivityLoginBinding) viewDataBinding).b.getText().toString().trim().length());
            return;
        }
        ((ActivityLoginBinding) ((BaseActivity) this).a).b.setInputType(129);
        ((ActivityLoginBinding) ((BaseActivity) this).a).d.setImageResource(R.drawable.ic_login_password_hint);
        if (o.b(((ActivityLoginBinding) ((BaseActivity) this).a).b.getText().toString().trim())) {
            return;
        }
        ViewDataBinding viewDataBinding2 = ((BaseActivity) this).a;
        ((ActivityLoginBinding) viewDataBinding2).b.setSelection(((ActivityLoginBinding) viewDataBinding2).b.getText().toString().trim().length());
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public LOGINVIEWMODEL m3initViewModel() {
        return new LOGINVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(c0 c0Var) throws Exception {
        finish();
    }

    public void initData() {
        super.initData();
        a aVar = new a();
        ((ActivityLoginBinding) ((BaseActivity) this).a).c.addTextChangedListener(aVar);
        ((ActivityLoginBinding) ((BaseActivity) this).a).b.addTextChangedListener(aVar);
    }

    public void initViewObservable() {
        super.initViewObservable();
        h(nj.a.a().d(c0.class).subscribe(new s9.a(this)));
        ((LOGINVIEWMODEL) ((BaseActivity) this).b).g.observe(this, new b(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
