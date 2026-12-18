package com.mgs.carparking.ui.mine;

import ak.l;
import ak.o;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.databinding.FragmentMineBinding;
import com.mgs.carparking.model.MINEVIEWMODEL;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.ui.mine.languageswitching.LanguageSwitchingDialog;
import da.g;
import da.l0;
import j9.c0;
import j9.d0;
import j9.g0;
import j9.m;
import j9.n;
import j9.w;
import java.util.ArrayList;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import ua.c;
import v9.q;
import v9.r;
import v9.s;
import v9.t;
import v9.u;
import v9.v;
import v9.x;
import v9.y;
import v9.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MineFragment extends BaseFragment<FragmentMineBinding, MINEVIEWMODEL> implements va.a {
    public ArrayList<Object> nulllist = new ArrayList<>();

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            g.f("CACHE_HOME_TITLE_LIST", MineFragment.this.nulllist);
            g.f("CACHE_RANK_TITLE_LIST", MineFragment.this.nulllist);
            if (z) {
                l0.Q0(1);
            } else {
                l0.Q0(0);
            }
            nj.a.a().b(new w());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initViewObservable$4(Void r0) {
    }

    public BaseFragment getFragment() {
        return this;
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_mine;
    }

    public int initVariableId() {
        return 7;
    }

    public void onMenuItemClick() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(g0 g0Var) throws Exception {
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(c0 c0Var) throws Exception {
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).e.set(Boolean.TRUE);
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).h.set(l0.S());
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).i.set("ID:" + l0.Q());
        if (o.b(l0.P())) {
            ((FragmentMineBinding) ((BaseFragment) this).binding).a.setImageResource(R.drawable.ic_avatar_login_default);
        } else {
            c.c(getActivity(), l0.P(), R.drawable.ic_avatar_default, R.drawable.ic_avatar_default, ((FragmentMineBinding) ((BaseFragment) this).binding).a, false);
        }
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$5(n nVar) throws Exception {
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).k.set(Boolean.valueOf(nVar.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$6(m mVar) throws Exception {
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).h.set(l0.S());
        if (o.b(l0.P())) {
            ((FragmentMineBinding) ((BaseFragment) this).binding).a.setImageResource(R.drawable.ic_avatar_login_default);
        } else {
            c.c(getActivity(), l0.P(), R.drawable.ic_avatar_default, R.drawable.ic_avatar_default, ((FragmentMineBinding) ((BaseFragment) this).binding).a, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$7(d0 d0Var) throws Exception {
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).e.set(Boolean.FALSE);
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).A("logout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$9(Void r2) {
        new LanguageSwitchingDialog(getContext()).show();
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public MINEVIEWMODEL m329initViewModel() {
        return new MINEVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(Void r7) {
        if (!o.b(l0.P())) {
            c.c(getActivity(), l0.P(), R.drawable.ic_avatar_default, R.drawable.ic_avatar_default, ((FragmentMineBinding) ((BaseFragment) this).binding).a, false);
        } else {
            ((FragmentMineBinding) ((BaseFragment) this).binding).a.setImageResource(R.drawable.ic_avatar_login_default);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(Void r4) {
        da.w.a(getActivity(), VideoPlayDetailActivity.class, "", "", 21365);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$8(Void r2) {
        if (!TextUtils.isEmpty(l0.q())) {
            try {
                da.a.a(getContext(), l0.q());
            } catch (Exception unused) {
            }
        }
    }

    public void initData() {
        super.initData();
        if (l0.E().equals("none")) {
            ((FragmentMineBinding) ((BaseFragment) this).binding).j.setVisibility(8);
        } else {
            ((FragmentMineBinding) ((BaseFragment) this).binding).j.setVisibility(0);
        }
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).P();
    }

    public void initViewObservable() {
        super.initViewObservable();
        if (l0.J() == 0) {
            ((FragmentMineBinding) ((BaseFragment) this).binding).d.setChecked(false);
        } else {
            ((FragmentMineBinding) ((BaseFragment) this).binding).d.setChecked(true);
        }
        ((FragmentMineBinding) ((BaseFragment) this).binding).d.setOnCheckedChangeListener(new a());
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).l.observe(this, new q(this));
        addSubscribe(nj.a.a().d(g0.class).subscribe(new r(this)));
        addSubscribe(nj.a.a().d(c0.class).subscribe(new s(this)));
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).o.observe(this, new t(this));
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).n.observe(this, new u());
        addSubscribe(nj.a.a().e(n.class).subscribe(new v(this)));
        addSubscribe(nj.a.a().d(m.class).subscribe(new v9.w(this)));
        addSubscribe(nj.a.a().d(d0.class).subscribe(new x(this)));
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).m.observe(this, new y(this));
        ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).t.observe(this, new z(this));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l.d(getActivity(), false, R.color.color_1b202b);
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            ((MINEVIEWMODEL) ((BaseFragment) this).viewModel).P();
        }
    }
}
