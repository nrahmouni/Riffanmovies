package com.mgs.carparking.ui.channelcontent;

import ak.m;
import ak.o;
import ak.r;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.google.android.material.appbar.AppBarLayout;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.FragmentChannelBinding;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.model.CHANNELVIEWMODEL;
import com.mgs.carparking.widgets.AppBarStateChangeListener;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import l9.d;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseViewModel;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ChannelFragment extends BaseActivity<FragmentChannelBinding, CHANNELVIEWMODEL> {
    public String f;
    public int g;
    public TypeChannelAdapter h;

    public class a extends AppBarStateChangeListener {
        public a() {
        }

        @Override // com.mgs.carparking.widgets.AppBarStateChangeListener
        public void a(AppBarLayout appBarLayout, AppBarStateChangeListener.State state) {
            if (state == AppBarStateChangeListener.State.EXPANDED) {
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).m.setText(ShapeEntity.ShapeArgs.DEFAULT_D);
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).j.setVisibility(8);
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).h.setVisibility(0);
            } else if (state == AppBarStateChangeListener.State.COLLAPSED) {
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).m.setText(((CHANNELVIEWMODEL) ((BaseActivity) ChannelFragment.this).b).F());
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).j.setVisibility(0);
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).h.setVisibility(8);
            } else {
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).m.setText(ShapeEntity.ShapeArgs.DEFAULT_D);
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).j.setVisibility(8);
                ((FragmentChannelBinding) ((BaseActivity) ChannelFragment.this).a).h.setVisibility(0);
            }
        }
    }

    public class b implements g {
        public b() {
        }

        public void c(@NonNull f fVar) {
            ((CHANNELVIEWMODEL) ((BaseActivity) ChannelFragment.this).b).S(true);
        }
    }

    public class c implements e {
        public c() {
        }

        public void b(@NonNull f fVar) {
            ((CHANNELVIEWMODEL) ((BaseActivity) ChannelFragment.this).b).S(false);
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.fragment_channel;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Void r1) {
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Void r2) {
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.s();
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).l.set(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Void r1) {
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(Void r1) {
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Void r2) {
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.J(false);
    }

    public final void C() {
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(this);
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(this).u(12.0f);
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.L(new b());
        ((FragmentChannelBinding) ((BaseActivity) this).a).i.K(new c());
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public CHANNELVIEWMODEL m0initViewModel() {
        return new CHANNELVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Integer num) {
        if (num.intValue() - 3 >= 0) {
            ((FragmentChannelBinding) ((BaseActivity) this).a).k.scrollToPosition(num.intValue() - 3);
        }
    }

    public void initData() {
        super.initData();
        this.f = getIntent().getStringExtra(VideoLookHistoryEntry.NAME);
        int intExtra = getIntent().getIntExtra("video_type", 0);
        this.g = intExtra;
        if (intExtra > 0) {
            BaseViewModel baseViewModel = ((BaseActivity) this).b;
            ((CHANNELVIEWMODEL) baseViewModel).f = intExtra;
            if (intExtra == 1) {
                ((CHANNELVIEWMODEL) baseViewModel).g.set(r.a().getResources().getString(R.string.text_movie));
            } else if (intExtra == 2) {
                ((CHANNELVIEWMODEL) baseViewModel).g.set(r.a().getResources().getString(R.string.text_tv));
            } else if (intExtra == 4) {
                ((CHANNELVIEWMODEL) baseViewModel).g.set(r.a().getResources().getString(R.string.text_dongman));
            } else if (intExtra == 3) {
                ((CHANNELVIEWMODEL) baseViewModel).g.set(r.a().getResources().getString(R.string.text_zongyi));
            }
        }
        if (!o.b(this.f)) {
            ((CHANNELVIEWMODEL) ((BaseActivity) this).b).i = this.f;
        }
        ((FragmentChannelBinding) ((BaseActivity) this).a).a.addOnOffsetChangedListener(new a());
        C();
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((FragmentChannelBinding) ((BaseActivity) this).a).f);
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((FragmentChannelBinding) ((BaseActivity) this).a).g);
        TypeChannelAdapter typeChannelAdapter = new TypeChannelAdapter();
        this.h = typeChannelAdapter;
        ((FragmentChannelBinding) ((BaseActivity) this).a).k.setAdapter(typeChannelAdapter);
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).R();
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).S(true);
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).u.observe(this, new l9.a(this));
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).r.observe(this, new l9.b(this));
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).t.observe(this, new l9.c(this));
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).s.observe(this, new d(this));
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).v.observe(this, new l9.e(this));
        ((CHANNELVIEWMODEL) ((BaseActivity) this).b).w.observe(this, new l9.f(this));
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m.d(this);
        m.c(this);
    }
}
