package com.mgs.carparking.ui.channelcontent;

import ak.n;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivitySpecialDetailNewBinding;
import com.mgs.carparking.model.SPECIALDETAILNEWVIEWMODEL;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.unity3d.ads.R;
import l9.h;
import l9.i;
import l9.j;
import l9.k;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class SpecialDetailNewActivity extends BaseActivity<ActivitySpecialDetailNewBinding, SPECIALDETAILNEWVIEWMODEL> {
    public int f;
    public int g;

    public class a implements g {
        public a() {
        }

        public void c(@NonNull f fVar) {
            ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) SpecialDetailNewActivity.this).b).x(SpecialDetailNewActivity.this.f, true);
        }
    }

    public class b implements e {
        public b() {
        }

        public void b(@NonNull f fVar) {
            ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) SpecialDetailNewActivity.this).b).x(SpecialDetailNewActivity.this.f, false);
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_special_detail_new;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(Void r3) {
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).x(this.f, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Integer num) {
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).z(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Void r1) {
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Void r1) {
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(Void r1) {
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.r();
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public SPECIALDETAILNEWVIEWMODEL m0initViewModel() {
        return new SPECIALDETAILNEWVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public final void s() {
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(this);
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(this).u(12.0f);
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.L(new a());
        ((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).c.K(new b());
    }

    public void initData() {
        super.initData();
        this.f = getIntent().getIntExtra("id", 0);
        int intExtra = getIntent().getIntExtra("flag", 0);
        this.g = intExtra;
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).f = intExtra;
        s();
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).x(this.f, true);
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((ActivitySpecialDetailNewBinding) ((BaseActivity) this).a).b);
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).p.observe(this, new l9.g(this));
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).q.observe(this, new h(this));
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).r.observe(this, new i(this));
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).t.observe(this, new j(this));
        ((SPECIALDETAILNEWVIEWMODEL) ((BaseActivity) this).b).s.observe(this, new k(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
