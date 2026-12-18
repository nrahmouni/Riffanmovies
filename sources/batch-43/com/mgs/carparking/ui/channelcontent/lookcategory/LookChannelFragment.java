package com.mgs.carparking.ui.channelcontent.lookcategory;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.esmoviecine.movie_es.R;
import com.google.android.material.appbar.AppBarLayout;
import com.mgs.carparking.databinding.FragmentChannelLookBinding;
import com.mgs.carparking.model.LOOKCHANNELVIEWMODEL;
import com.mgs.carparking.ui.channelcontent.TypeChannelAdapter;
import com.mgs.carparking.widgets.AppBarStateChangeListener;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import lb.f;
import m9.d;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class LookChannelFragment extends BaseFragment<FragmentChannelLookBinding, LOOKCHANNELVIEWMODEL> {
    private TypeChannelAdapter typeChannelAdapter;

    public class a extends AppBarStateChangeListener {
        public a() {
        }

        public void a(AppBarLayout appBarLayout, AppBarStateChangeListener.State state) {
            if (state == AppBarStateChangeListener.State.EXPANDED) {
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).m.setText("");
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).j.setVisibility(8);
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).h.setVisibility(0);
            } else if (state == AppBarStateChangeListener.State.COLLAPSED) {
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).m.setText(((LOOKCHANNELVIEWMODEL) LookChannelFragment.this.viewModel).H());
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).j.setVisibility(0);
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).h.setVisibility(8);
            } else {
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).m.setText("");
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).j.setVisibility(8);
                ((FragmentChannelLookBinding) LookChannelFragment.this.binding).h.setVisibility(0);
            }
        }
    }

    public class b implements g {
        public b() {
        }

        public void c(@NonNull f fVar) {
            ((LOOKCHANNELVIEWMODEL) LookChannelFragment.this.viewModel).V(true);
        }
    }

    public class c implements e {
        public c() {
        }

        public void b(@NonNull f fVar) {
            ((LOOKCHANNELVIEWMODEL) LookChannelFragment.this.viewModel).V(false);
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_channel_look;
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public int initVariableId() {
        return 7;
    }

    private void initRefresh() {
        ((FragmentChannelLookBinding) this.binding).i.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(getActivity());
        ((FragmentChannelLookBinding) this.binding).i.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(getActivity()).u(12.0f);
        ((FragmentChannelLookBinding) this.binding).i.L(new b());
        ((FragmentChannelLookBinding) this.binding).i.K(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(Void r1) {
        ((FragmentChannelLookBinding) this.binding).i.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(Void r2) {
        ((FragmentChannelLookBinding) this.binding).i.s();
        ((LOOKCHANNELVIEWMODEL) this.viewModel).k.set(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r1) {
        ((FragmentChannelLookBinding) this.binding).i.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(Void r1) {
        ((FragmentChannelLookBinding) this.binding).i.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$4(Void r2) {
        ((FragmentChannelLookBinding) this.binding).i.J(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$6(Void r2) {
        ((FragmentChannelLookBinding) this.binding).a.setExpanded(true);
    }

    public static LookChannelFragment newInstance(int i) {
        LookChannelFragment lookChannelFragment = new LookChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i);
        lookChannelFragment.setArguments(bundle);
        return lookChannelFragment;
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public LOOKCHANNELVIEWMODEL initViewModel() {
        return new LOOKCHANNELVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$5(Integer num) {
        if (num.intValue() - 3 >= 0) {
            ((FragmentChannelLookBinding) this.binding).k.scrollToPosition(num.intValue() - 3);
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void initData() {
        super.initData();
        ((FragmentChannelLookBinding) this.binding).a.addOnOffsetChangedListener(new a());
        initRefresh();
        RequestManager requestManagerWith = Glide.with(this);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_is_loading);
        requestManagerWith.load(numValueOf).into(((FragmentChannelLookBinding) this.binding).f);
        Glide.with(this).load(numValueOf).into(((FragmentChannelLookBinding) this.binding).g);
        TypeChannelAdapter typeChannelAdapter = new TypeChannelAdapter();
        this.typeChannelAdapter = typeChannelAdapter;
        ((FragmentChannelLookBinding) this.binding).k.setAdapter(typeChannelAdapter);
        ((LOOKCHANNELVIEWMODEL) this.viewModel).U();
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void initViewObservable() {
        super.initViewObservable();
        ((LOOKCHANNELVIEWMODEL) this.viewModel).s.observe(this, new m9.a(this));
        ((LOOKCHANNELVIEWMODEL) this.viewModel).p.observe(this, new m9.b(this));
        ((LOOKCHANNELVIEWMODEL) this.viewModel).r.observe(this, new m9.c(this));
        ((LOOKCHANNELVIEWMODEL) this.viewModel).q.observe(this, new d(this));
        ((LOOKCHANNELVIEWMODEL) this.viewModel).t.observe(this, new m9.e(this));
        ((LOOKCHANNELVIEWMODEL) this.viewModel).u.observe(this, new m9.f(this));
        ((LOOKCHANNELVIEWMODEL) this.viewModel).v.observe(this, new m9.g(this));
    }
}
