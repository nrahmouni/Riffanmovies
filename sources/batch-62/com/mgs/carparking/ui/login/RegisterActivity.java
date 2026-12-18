package com.mgs.carparking.ui.login;

import ak.n;
import ak.o;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityRegisterBinding;
import com.mgs.carparking.model.REGISTERVIEWMODEL;
import com.unity3d.ads.R;
import da.s;
import me.goldze.mvvmhabit.base.BaseApplication;
import s9.c;
import s9.d;
import s9.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class RegisterActivity extends BaseActivity<ActivityRegisterBinding, REGISTERVIEWMODEL> {

    public class a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i4, int i5) {
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (o.b((CharSequence) ((REGISTERVIEWMODEL) ((BaseActivity) RegisterActivity.this).b).p.get()) || o.b((CharSequence) ((REGISTERVIEWMODEL) ((BaseActivity) RegisterActivity.this).b).q.get()) || o.b((CharSequence) ((REGISTERVIEWMODEL) ((BaseActivity) RegisterActivity.this).b).r.get())) {
                ((ActivityRegisterBinding) ((BaseActivity) RegisterActivity.this).a).b.setBackground(RegisterActivity.this.getResources().getDrawable(R.drawable.shape_login_submit_no_click));
                ((ActivityRegisterBinding) ((BaseActivity) RegisterActivity.this).a).b.setEnabled(false);
            } else {
                ((ActivityRegisterBinding) ((BaseActivity) RegisterActivity.this).a).b.setBackground(RegisterActivity.this.getResources().getDrawable(R.drawable.shape_login_submit_click));
                ((ActivityRegisterBinding) ((BaseActivity) RegisterActivity.this).a).b.setEnabled(true);
            }
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_register;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Void r2) {
        if (((ActivityRegisterBinding) ((BaseActivity) this).a).c.getInputType() == 129) {
            ((ActivityRegisterBinding) ((BaseActivity) this).a).c.setInputType(128);
            ((ActivityRegisterBinding) ((BaseActivity) this).a).f.setImageResource(R.drawable.ic_login_password_show);
            if (o.b(((ActivityRegisterBinding) ((BaseActivity) this).a).c.getText().toString().trim())) {
                return;
            }
            ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
            ((ActivityRegisterBinding) viewDataBinding).c.setSelection(((ActivityRegisterBinding) viewDataBinding).c.getText().toString().trim().length());
            return;
        }
        ((ActivityRegisterBinding) ((BaseActivity) this).a).c.setInputType(129);
        ((ActivityRegisterBinding) ((BaseActivity) this).a).f.setImageResource(R.drawable.ic_login_password_hint);
        if (o.b(((ActivityRegisterBinding) ((BaseActivity) this).a).c.getText().toString().trim())) {
            return;
        }
        ViewDataBinding viewDataBinding2 = ((BaseActivity) this).a;
        ((ActivityRegisterBinding) viewDataBinding2).c.setSelection(((ActivityRegisterBinding) viewDataBinding2).c.getText().toString().trim().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Void r2) {
        if (((ActivityRegisterBinding) ((BaseActivity) this).a).d.getInputType() == 129) {
            ((ActivityRegisterBinding) ((BaseActivity) this).a).d.setInputType(128);
            ((ActivityRegisterBinding) ((BaseActivity) this).a).g.setImageResource(R.drawable.ic_login_password_show);
            if (o.b(((ActivityRegisterBinding) ((BaseActivity) this).a).d.getText().toString().trim())) {
                return;
            }
            ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
            ((ActivityRegisterBinding) viewDataBinding).d.setSelection(((ActivityRegisterBinding) viewDataBinding).d.getText().toString().trim().length());
            return;
        }
        ((ActivityRegisterBinding) ((BaseActivity) this).a).d.setInputType(129);
        ((ActivityRegisterBinding) ((BaseActivity) this).a).g.setImageResource(R.drawable.ic_login_password_hint);
        if (o.b(((ActivityRegisterBinding) ((BaseActivity) this).a).d.getText().toString().trim())) {
            return;
        }
        ViewDataBinding viewDataBinding2 = ((BaseActivity) this).a;
        ((ActivityRegisterBinding) viewDataBinding2).d.setSelection(((ActivityRegisterBinding) viewDataBinding2).d.getText().toString().trim().length());
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public REGISTERVIEWMODEL m2initViewModel() {
        return new REGISTERVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Void r1) {
        s.b().a(this);
        ((REGISTERVIEWMODEL) ((BaseActivity) this).b).v();
    }

    public void initData() {
        super.initData();
        s.b().d(((ActivityRegisterBinding) ((BaseActivity) this).a).e);
        a aVar = new a();
        ((ActivityRegisterBinding) ((BaseActivity) this).a).e.addTextChangedListener(aVar);
        ((ActivityRegisterBinding) ((BaseActivity) this).a).c.addTextChangedListener(aVar);
        ((ActivityRegisterBinding) ((BaseActivity) this).a).d.addTextChangedListener(aVar);
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((REGISTERVIEWMODEL) ((BaseActivity) this).b).n.observe(this, new c(this));
        ((REGISTERVIEWMODEL) ((BaseActivity) this).b).o.observe(this, new d(this));
        ((REGISTERVIEWMODEL) ((BaseActivity) this).b).s.observe(this, new e(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
