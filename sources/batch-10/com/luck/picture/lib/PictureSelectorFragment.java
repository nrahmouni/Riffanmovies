package com.luck.picture.lib;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import c8.a0;
import c8.c0;
import c8.x;
import c8.y;
import c8.z;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.animators.AlphaInAnimationAdapter;
import com.luck.picture.lib.animators.SlideInBottomAnimationAdapter;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.luck.picture.lib.widget.SlideSelectTouchListener;
import com.luck.picture.lib.widget.TitleBar;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PictureSelectorFragment extends PictureCommonFragment implements x {
    public static final String B = PictureSelectorFragment.class.getSimpleName();
    public static int C = 135;
    public static final Object D = new Object();
    public SlideSelectTouchListener A;
    public RecyclerPreloadView m;
    public TextView n;
    public TitleBar o;
    public BottomNavBar p;
    public CompleteSelectView q;
    public TextView r;
    public int t;
    public boolean v;
    public boolean w;
    public boolean x;
    public PictureImageGridAdapter y;
    public y7.a z;
    public long s = 0L;
    public int u = -1;

    public class a implements c8.t<LocalMediaFolder> {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public void a(List<LocalMediaFolder> list) {
            PictureSelectorFragment.this.K1(this.a, list);
        }
    }

    public class b extends c8.u<LocalMedia> {
        public b() {
        }

        public void a(ArrayList<LocalMedia> arrayList, boolean z) {
            PictureSelectorFragment.this.L1(arrayList, z);
        }
    }

    public class c extends c8.u<LocalMedia> {
        public c() {
        }

        public void a(ArrayList<LocalMedia> arrayList, boolean z) {
            PictureSelectorFragment.this.L1(arrayList, z);
        }
    }

    public class d implements c8.s<LocalMediaFolder> {
        public d() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(LocalMediaFolder localMediaFolder) {
            PictureSelectorFragment.this.M1(localMediaFolder);
        }
    }

    public class e implements c8.s<LocalMediaFolder> {
        public e() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(LocalMediaFolder localMediaFolder) {
            PictureSelectorFragment.this.M1(localMediaFolder);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.m.scrollToPosition(PictureSelectorFragment.this.u);
            PictureSelectorFragment.this.m.setLastVisiblePosition(PictureSelectorFragment.this.u);
        }
    }

    public class g implements PictureImageGridAdapter.b {
        public g() {
        }

        public int a(View view, int i, LocalMedia localMedia) {
            int iU = PictureSelectorFragment.this.u(localMedia, view.isSelected());
            if (iU == 0) {
                c0 c0Var = PictureSelectionConfig.n1;
                if (c0Var != null) {
                    long jA = c0Var.a(view);
                    if (jA > 0) {
                        int unused = PictureSelectorFragment.C = (int) jA;
                    }
                } else {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(PictureSelectorFragment.this.getContext(), R$anim.ps_anim_modal_in);
                    int unused2 = PictureSelectorFragment.C = (int) animationLoadAnimation.getDuration();
                    view.startAnimation(animationLoadAnimation);
                }
            }
            return iU;
        }

        public void c(View view, int i, LocalMedia localMedia) {
            if (((PictureCommonFragment) PictureSelectorFragment.this).e.j != 1 || !((PictureCommonFragment) PictureSelectorFragment.this).e.c) {
                if (l8.f.a()) {
                    return;
                }
                PictureSelectorFragment.this.f2(i, false);
            } else {
                g8.a.h();
                if (PictureSelectorFragment.this.u(localMedia, false) == 0) {
                    PictureSelectorFragment.this.H();
                }
            }
        }

        public void d(View view, int i) {
            if (PictureSelectorFragment.this.A == null || !((PictureCommonFragment) PictureSelectorFragment.this).e.z0) {
                return;
            }
            ((Vibrator) PictureSelectorFragment.this.getActivity().getSystemService("vibrator")).vibrate(50L);
            PictureSelectorFragment.this.A.p(i);
        }

        public void b() {
            if (l8.f.a()) {
                return;
            }
            PictureSelectorFragment.this.u0();
        }
    }

    public class h implements z {
        public h() {
        }

        public void a() {
            z7.f fVar = PictureSelectionConfig.J0;
            if (fVar != null) {
                fVar.d(PictureSelectorFragment.this.getContext());
            }
        }

        public void b() {
            z7.f fVar = PictureSelectionConfig.J0;
            if (fVar != null) {
                fVar.b(PictureSelectorFragment.this.getContext());
            }
        }
    }

    public class i implements y {
        public void a(int i) {
            if (i == 1) {
                PictureSelectorFragment.this.p2();
            } else if (i == 0) {
                PictureSelectorFragment.this.Q1();
            }
        }

        public i() {
        }

        public void b(int i, int i2) {
            PictureSelectorFragment.this.o2();
        }
    }

    public class j implements com.luck.picture.lib.widget.a.a {
        public final /* synthetic */ HashSet a;

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public HashSet<Integer> getSelection() {
            for (int i = 0; i < g8.a.l(); i++) {
                this.a.add(Integer.valueOf(((LocalMedia) g8.a.n().get(i)).m));
            }
            return this.a;
        }

        public j(HashSet hashSet) {
            this.a = hashSet;
        }

        public void a(int i, int i2, boolean z, boolean z2) {
            ArrayList arrayListD = PictureSelectorFragment.this.y.d();
            if (arrayListD.size() == 0 || i > arrayListD.size()) {
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayListD.get(i);
            PictureSelectorFragment.this.A.m(PictureSelectorFragment.this.u(localMedia, g8.a.n().contains(localMedia)) != -1);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.y.notifyDataSetChanged();
        }
    }

    public class l implements Runnable {
        public final /* synthetic */ ArrayList a;

        public l(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.n2(this.a);
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.a2();
        }
    }

    public class n extends c8.u<LocalMedia> {
        public n() {
        }

        public void a(ArrayList<LocalMedia> arrayList, boolean z) {
            PictureSelectorFragment.this.N1(arrayList, z);
        }
    }

    public class o extends c8.u<LocalMedia> {
        public o() {
        }

        public void a(ArrayList<LocalMedia> arrayList, boolean z) {
            PictureSelectorFragment.this.N1(arrayList, z);
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PictureCommonFragment) PictureSelectorFragment.this).e.N && g8.a.l() == 0) {
                PictureSelectorFragment.this.f0();
            } else {
                PictureSelectorFragment.this.H();
            }
        }
    }

    public class q extends TitleBar.a {
        public q() {
        }

        public void a() {
            if (PictureSelectorFragment.this.z.isShowing()) {
                PictureSelectorFragment.this.z.dismiss();
            } else {
                PictureSelectorFragment.this.j0();
            }
        }

        public void b(View view) {
            PictureSelectorFragment.this.z.showAsDropDown(view);
        }

        public void c() {
            if (((PictureCommonFragment) PictureSelectorFragment.this).e.i0) {
                if (SystemClock.uptimeMillis() - PictureSelectorFragment.this.s < 500 && PictureSelectorFragment.this.y.getItemCount() > 0) {
                    PictureSelectorFragment.this.m.scrollToPosition(0);
                } else {
                    PictureSelectorFragment.this.s = SystemClock.uptimeMillis();
                }
            }
        }
    }

    public class r implements y7.a.d {
        public r() {
        }

        public void a() {
            if (((PictureCommonFragment) PictureSelectorFragment.this).e.o0) {
                return;
            }
            l8.b.a(PictureSelectorFragment.this.o.getImageArrow(), true);
        }

        public void b() {
            if (((PictureCommonFragment) PictureSelectorFragment.this).e.o0) {
                return;
            }
            l8.b.a(PictureSelectorFragment.this.o.getImageArrow(), false);
        }
    }

    public class s implements i8.c {
        public final /* synthetic */ String[] a;

        public s(String[] strArr) {
            this.a = strArr;
        }

        public void a() {
            PictureSelectorFragment.this.Q(this.a);
        }

        public void onGranted() {
            PictureSelectorFragment.this.I1();
        }
    }

    public class t implements a0 {
        public t() {
        }
    }

    public class u implements c8.a {

        public class a extends c8.u<LocalMedia> {
            public a() {
            }

            public void a(ArrayList<LocalMedia> arrayList, boolean z) {
                PictureSelectorFragment.this.P1(arrayList, z);
            }
        }

        public class b extends c8.u<LocalMedia> {
            public b() {
            }

            public void a(ArrayList<LocalMedia> arrayList, boolean z) {
                PictureSelectorFragment.this.P1(arrayList, z);
            }
        }

        public u() {
        }

        public void a(int i, LocalMediaFolder localMediaFolder) {
            PictureSelectorFragment pictureSelectorFragment = PictureSelectorFragment.this;
            pictureSelectorFragment.x = ((PictureCommonFragment) pictureSelectorFragment).e.D && localMediaFolder.a() == -1;
            PictureSelectorFragment.this.y.l(PictureSelectorFragment.this.x);
            PictureSelectorFragment.this.o.setTitle(localMediaFolder.f());
            LocalMediaFolder localMediaFolderJ = g8.a.j();
            long jA = localMediaFolderJ.a();
            if (((PictureCommonFragment) PictureSelectorFragment.this).e.e0) {
                if (localMediaFolder.a() != jA) {
                    localMediaFolderJ.l(PictureSelectorFragment.this.y.d());
                    localMediaFolderJ.k(((PictureCommonFragment) PictureSelectorFragment.this).c);
                    localMediaFolderJ.q(PictureSelectorFragment.this.m.a());
                    if (localMediaFolder.c().size() <= 0 || localMediaFolder.h()) {
                        ((PictureCommonFragment) PictureSelectorFragment.this).c = 1;
                        z7.e eVar = PictureSelectionConfig.Q0;
                        if (eVar != null) {
                            eVar.c(PictureSelectorFragment.this.getContext(), localMediaFolder.a(), ((PictureCommonFragment) PictureSelectorFragment.this).c, ((PictureCommonFragment) PictureSelectorFragment.this).e.d0, new a());
                        } else {
                            ((PictureCommonFragment) PictureSelectorFragment.this).d.h(localMediaFolder.a(), ((PictureCommonFragment) PictureSelectorFragment.this).c, ((PictureCommonFragment) PictureSelectorFragment.this).e.d0, new b());
                        }
                    } else {
                        PictureSelectorFragment.this.m2(localMediaFolder.c());
                        ((PictureCommonFragment) PictureSelectorFragment.this).c = localMediaFolder.b();
                        PictureSelectorFragment.this.m.setEnabledLoadMore(localMediaFolder.h());
                        PictureSelectorFragment.this.m.smoothScrollToPosition(0);
                    }
                }
            } else if (localMediaFolder.a() != jA) {
                PictureSelectorFragment.this.m2(localMediaFolder.c());
                PictureSelectorFragment.this.m.smoothScrollToPosition(0);
            }
            g8.a.p(localMediaFolder);
            PictureSelectorFragment.this.z.dismiss();
            if (PictureSelectorFragment.this.A == null || !((PictureCommonFragment) PictureSelectorFragment.this).e.z0) {
                return;
            }
            PictureSelectorFragment.this.A.n(PictureSelectorFragment.this.y.g() ? 1 : 0);
        }
    }

    public class v extends BottomNavBar.b {
        public v() {
        }

        public void a() {
            PictureSelectorFragment.this.C0();
        }

        public void d() {
            PictureSelectorFragment.this.f2(0, true);
        }
    }

    public class w implements c8.t<LocalMediaFolder> {
        public w() {
        }

        public void a(List<LocalMediaFolder> list) {
            PictureSelectorFragment.this.K1(false, list);
        }
    }

    public final void I1() {
        m0(false, null);
        if (((PictureCommonFragment) this).e.o0) {
            b2();
        } else {
            Y1();
        }
    }

    public void R(String[] strArr) {
        m0(false, null);
        boolean z = strArr.length > 0 && TextUtils.equals(strArr[0], i8.b.b[0]);
        c8.p pVar = PictureSelectionConfig.Z0;
        if (pVar != null ? pVar.a(this, strArr) : i8.a.h(getContext(), strArr)) {
            if (z) {
                u0();
            } else {
                I1();
            }
        } else if (z) {
            l8.r.c(getContext(), getString(R.string.ps_camera));
        } else {
            l8.r.c(getContext(), getString(R.string.ps_jurisdiction));
            j0();
        }
        i8.b.a = new String[0];
    }

    public void W(int i2, String[] strArr) {
        if (i2 != -1) {
            super.W(i2, strArr);
        } else {
            PictureSelectionConfig.Z0.b(this, strArr, new t());
        }
    }

    public final boolean X1(int i2) {
        int i3;
        return i2 != 0 && (i3 = this.t) > 0 && i3 < i2;
    }

    public final void k2(List<LocalMedia> list) {
        try {
            try {
                if (((PictureCommonFragment) this).e.e0 && this.v) {
                    synchronized (D) {
                        Iterator<LocalMedia> it = list.iterator();
                        while (it.hasNext()) {
                            if (this.y.d().contains(it.next())) {
                                it.remove();
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.v = false;
        } catch (Throwable th) {
            this.v = false;
            throw th;
        }
    }

    public static PictureSelectorFragment d2() {
        PictureSelectorFragment pictureSelectorFragment = new PictureSelectorFragment();
        pictureSelectorFragment.setArguments(new Bundle());
        return pictureSelectorFragment;
    }

    public void F(LocalMedia localMedia) {
        if (!X1(this.z.g())) {
            this.y.d().add(0, localMedia);
            this.v = true;
        }
        PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
        if (pictureSelectionConfig.j == 1 && pictureSelectionConfig.c) {
            g8.a.h();
            if (u(localMedia, false) == 0) {
                H();
            }
        } else {
            u(localMedia, false);
        }
        this.y.notifyItemInserted(((PictureCommonFragment) this).e.D ? 1 : 0);
        PictureImageGridAdapter pictureImageGridAdapter = this.y;
        boolean z = ((PictureCommonFragment) this).e.D;
        pictureImageGridAdapter.notifyItemRangeChanged(z ? 1 : 0, pictureImageGridAdapter.d().size());
        if (((PictureCommonFragment) this).e.o0) {
            LocalMediaFolder localMediaFolderJ = g8.a.j();
            if (localMediaFolderJ == null) {
                localMediaFolderJ = new LocalMediaFolder();
            }
            localMediaFolderJ.j(l8.s.e(Integer.valueOf(localMedia.t().hashCode())));
            localMediaFolderJ.o(localMedia.t());
            localMediaFolderJ.n(localMedia.q());
            localMediaFolderJ.m(localMedia.u());
            localMediaFolderJ.p(this.y.d().size());
            localMediaFolderJ.k(((PictureCommonFragment) this).c);
            localMediaFolderJ.q(false);
            localMediaFolderJ.l(this.y.d());
            this.m.setEnabledLoadMore(false);
            g8.a.p(localMediaFolderJ);
        } else {
            c2(localMedia);
        }
        this.t = 0;
        if (this.y.d().size() > 0 || ((PictureCommonFragment) this).e.c) {
            R1();
        } else {
            q2();
        }
    }

    public final void G1() {
        this.z.k(new u());
    }

    public final void H1() {
        this.y.m(new g());
        this.m.setOnRecyclerViewScrollStateListener(new h());
        this.m.setOnRecyclerViewScrollListener(new i());
        if (((PictureCommonFragment) this).e.z0) {
            SlideSelectTouchListener slideSelectTouchListenerR = new SlideSelectTouchListener().n(this.y.g() ? 1 : 0).r(new com.luck.picture.lib.widget.a(new j(new HashSet())));
            this.A = slideSelectTouchListenerR;
            this.m.addOnItemTouchListener(slideSelectTouchListenerR);
        }
    }

    public final boolean J1(boolean z) {
        PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
        if (!pictureSelectionConfig.g0) {
            return false;
        }
        if (pictureSelectionConfig.P) {
            if (pictureSelectionConfig.j == 1) {
                return false;
            }
            if (g8.a.l() != ((PictureCommonFragment) this).e.k && (z || g8.a.l() != ((PictureCommonFragment) this).e.k - 1)) {
                return false;
            }
        } else if (g8.a.l() != 0 && (!z || g8.a.l() != 1)) {
            if (x7.d.i(g8.a.o())) {
                PictureSelectionConfig pictureSelectionConfig2 = ((PictureCommonFragment) this).e;
                int i2 = pictureSelectionConfig2.m;
                if (i2 <= 0) {
                    i2 = pictureSelectionConfig2.k;
                }
                if (g8.a.l() != i2 && (z || g8.a.l() != i2 - 1)) {
                    return false;
                }
            } else if (g8.a.l() != ((PictureCommonFragment) this).e.k && (z || g8.a.l() != ((PictureCommonFragment) this).e.k - 1)) {
                return false;
            }
        }
        return true;
    }

    public final void Q1() {
        if (!((PictureCommonFragment) this).e.y0 || this.y.d().size() <= 0) {
            return;
        }
        this.r.animate().setDuration(250L).alpha(0.0f).start();
    }

    public final void R1() {
        if (this.n.getVisibility() == 0) {
            this.n.setVisibility(8);
        }
    }

    public final void T1() {
        this.p.f();
        this.p.setOnBottomNavBarListener(new v());
        this.p.h();
    }

    public final void U1() {
        PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
        if (pictureSelectionConfig.j == 1 && pictureSelectionConfig.c) {
            PictureSelectionConfig.S0.d().u(false);
            this.o.getTitleCancelView().setVisibility(0);
            this.q.setVisibility(8);
            return;
        }
        this.q.c();
        this.q.setSelectedChange(false);
        if (PictureSelectionConfig.S0.c().R()) {
            if (this.q.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.q.getLayoutParams();
                int i2 = R.id.title_bar;
                layoutParams.topToTop = i2;
                ((ConstraintLayout.LayoutParams) this.q.getLayoutParams()).bottomToBottom = i2;
                if (((PictureCommonFragment) this).e.K) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.q.getLayoutParams())).topMargin = l8.e.i(getContext());
                }
            } else if ((this.q.getLayoutParams() instanceof RelativeLayout.LayoutParams) && ((PictureCommonFragment) this).e.K) {
                ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).topMargin = l8.e.i(getContext());
            }
        }
        this.q.setOnClickListener(new p());
    }

    public final void V1(View view) {
        this.m = (RecyclerPreloadView) view.findViewById(R.id.recycler);
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        int iY = selectMainStyleC.y();
        if (l8.q.c(iY)) {
            this.m.setBackgroundColor(iY);
        } else {
            this.m.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.ps_color_black));
        }
        int i2 = ((PictureCommonFragment) this).e.w;
        if (i2 <= 0) {
            i2 = 4;
        }
        if (this.m.getItemDecorationCount() == 0) {
            if (l8.q.b(selectMainStyleC.m())) {
                this.m.addItemDecoration(new GridSpacingItemDecoration(i2, selectMainStyleC.m(), selectMainStyleC.Q()));
            } else {
                this.m.addItemDecoration(new GridSpacingItemDecoration(i2, l8.e.a(view.getContext(), 1.0f), selectMainStyleC.Q()));
            }
        }
        this.m.setLayoutManager(new GridLayoutManager(getContext(), i2));
        RecyclerView.ItemAnimator itemAnimator = this.m.getItemAnimator();
        if (itemAnimator != null) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            this.m.setItemAnimator(null);
        }
        if (((PictureCommonFragment) this).e.e0) {
            this.m.setReachBottomRow(2);
            this.m.setOnRecyclerViewPreloadListener(this);
        } else {
            this.m.setHasFixedSize(true);
        }
        PictureImageGridAdapter pictureImageGridAdapter = new PictureImageGridAdapter(getContext(), ((PictureCommonFragment) this).e);
        this.y = pictureImageGridAdapter;
        pictureImageGridAdapter.l(this.x);
        int i3 = ((PictureCommonFragment) this).e.h0;
        if (i3 == 1) {
            this.m.setAdapter(new AlphaInAnimationAdapter(this.y));
        } else if (i3 != 2) {
            this.m.setAdapter(this.y);
        } else {
            this.m.setAdapter(new SlideInBottomAnimationAdapter(this.y));
        }
        H1();
    }

    public final void W1() {
        if (PictureSelectionConfig.S0.d().s()) {
            this.o.setVisibility(8);
        }
        this.o.d();
        this.o.setOnTitleBarListener(new q());
    }

    public void Y1() {
        z7.e eVar = PictureSelectionConfig.Q0;
        if (eVar != null) {
            eVar.d(getContext(), new w());
        } else {
            ((PictureCommonFragment) this).d.f(new a(g2()));
        }
    }

    public void Z() {
        this.p.g();
    }

    public void Z1(long j2) {
        ((PictureCommonFragment) this).c = 1;
        this.m.setEnabledLoadMore(true);
        z7.e eVar = PictureSelectionConfig.Q0;
        if (eVar != null) {
            Context context = getContext();
            int i2 = ((PictureCommonFragment) this).c;
            eVar.c(context, j2, i2, i2 * ((PictureCommonFragment) this).e.d0, new b());
        } else {
            e8.a aVar = ((PictureCommonFragment) this).d;
            int i3 = ((PictureCommonFragment) this).c;
            aVar.h(j2, i3, i3 * ((PictureCommonFragment) this).e.d0, new c());
        }
    }

    public void a() {
        if (this.w) {
            requireView().postDelayed(new m(), 350L);
        } else {
            a2();
        }
    }

    public void a2() {
        if (this.m.a()) {
            ((PictureCommonFragment) this).c++;
            LocalMediaFolder localMediaFolderJ = g8.a.j();
            long jA = localMediaFolderJ != null ? localMediaFolderJ.a() : 0L;
            z7.e eVar = PictureSelectionConfig.Q0;
            if (eVar == null) {
                ((PictureCommonFragment) this).d.h(jA, ((PictureCommonFragment) this).c, ((PictureCommonFragment) this).e.d0, new o());
                return;
            }
            Context context = getContext();
            int i2 = ((PictureCommonFragment) this).c;
            int i3 = ((PictureCommonFragment) this).e.d0;
            eVar.b(context, jA, i2, i3, i3, new n());
        }
    }

    public void b2() {
        z7.e eVar = PictureSelectionConfig.Q0;
        if (eVar != null) {
            eVar.a(getContext(), new d());
        } else {
            ((PictureCommonFragment) this).d.g(new e());
        }
    }

    public final void c2(LocalMedia localMedia) {
        LocalMediaFolder localMediaFolderH;
        List listF = this.z.f();
        if (this.z.i() == 0) {
            localMediaFolderH = new LocalMediaFolder();
            localMediaFolderH.o(TextUtils.isEmpty(((PictureCommonFragment) this).e.c0) ? getString(((PictureCommonFragment) this).e.a == x7.e.b() ? R.string.ps_all_audio : R.string.ps_camera_roll) : ((PictureCommonFragment) this).e.c0);
            localMediaFolderH.m("");
            localMediaFolderH.j(-1L);
            listF.add(0, localMediaFolderH);
        } else {
            localMediaFolderH = this.z.h(0);
        }
        localMediaFolderH.m(localMedia.u());
        localMediaFolderH.n(localMedia.q());
        localMediaFolderH.l(this.y.d());
        localMediaFolderH.j(-1L);
        localMediaFolderH.p(X1(localMediaFolderH.g()) ? localMediaFolderH.g() : localMediaFolderH.g() + 1);
        LocalMediaFolder localMediaFolderJ = g8.a.j();
        if (localMediaFolderJ == null || localMediaFolderJ.g() == 0) {
            g8.a.p(localMediaFolderH);
        }
        LocalMediaFolder localMediaFolder = null;
        for (int i2 = 0; i2 < listF.size(); i2++) {
            LocalMediaFolder localMediaFolder2 = (LocalMediaFolder) listF.get(i2);
            if (TextUtils.equals(localMediaFolder2.f(), localMedia.t())) {
                localMediaFolder = localMediaFolder2;
                break;
            }
        }
        if (localMediaFolder == null) {
            localMediaFolder = new LocalMediaFolder();
            listF.add(localMediaFolder);
        }
        localMediaFolder.o(localMedia.t());
        if (localMediaFolder.a() == -1 || localMediaFolder.a() == 0) {
            localMediaFolder.j(localMedia.e());
        }
        if (((PictureCommonFragment) this).e.e0) {
            localMediaFolder.q(true);
        } else if (!X1(localMediaFolderH.g()) || !TextUtils.isEmpty(((PictureCommonFragment) this).e.W) || !TextUtils.isEmpty(((PictureCommonFragment) this).e.X)) {
            localMediaFolder.c().add(0, localMedia);
        }
        localMediaFolder.p(X1(localMediaFolderH.g()) ? localMediaFolder.g() : localMediaFolder.g() + 1);
        localMediaFolder.m(((PictureCommonFragment) this).e.a0);
        localMediaFolder.n(localMedia.q());
        this.z.c(listF);
    }

    public void e2() {
        w7.b bVar = PictureSelectionConfig.k1;
        if (bVar != null) {
            e8.a aVarA = bVar.a();
            ((PictureCommonFragment) this).d = aVarA;
            if (aVarA == null) {
                throw new NullPointerException("No available " + e8.a.class + " loader found");
            }
        } else {
            ((PictureCommonFragment) this).d = ((PictureCommonFragment) this).e.e0 ? new e8.d() : new e8.b();
        }
        ((PictureCommonFragment) this).d.e(getContext(), ((PictureCommonFragment) this).e);
    }

    public void g0(LocalMedia localMedia) {
        this.y.h(localMedia.m);
    }

    public final boolean g2() {
        Context contextRequireContext;
        int i2;
        PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
        if (!pictureSelectionConfig.e0 || !pictureSelectionConfig.I0) {
            return false;
        }
        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
        localMediaFolder.j(-1L);
        if (TextUtils.isEmpty(((PictureCommonFragment) this).e.c0)) {
            TitleBar titleBar = this.o;
            if (((PictureCommonFragment) this).e.a == x7.e.b()) {
                contextRequireContext = requireContext();
                i2 = R.string.ps_all_audio;
            } else {
                contextRequireContext = requireContext();
                i2 = R.string.ps_camera_roll;
            }
            titleBar.setTitle(contextRequireContext.getString(i2));
        } else {
            this.o.setTitle(((PictureCommonFragment) this).e.c0);
        }
        localMediaFolder.o(this.o.getTitleText());
        g8.a.p(localMediaFolder);
        Z1(localMediaFolder.a());
        return true;
    }

    public void h2(Bundle bundle) {
        if (bundle == null) {
            this.x = ((PictureCommonFragment) this).e.D;
            return;
        }
        this.t = bundle.getInt("com.luck.picture.lib.all_folder_size");
        ((PictureCommonFragment) this).c = bundle.getInt("com.luck.picture.lib.current_page", ((PictureCommonFragment) this).c);
        this.u = bundle.getInt("com.luck.picture.lib.current_preview_position", this.u);
        this.x = bundle.getBoolean("com.luck.picture.lib.display_camera", ((PictureCommonFragment) this).e.D);
    }

    public final void i2() {
        this.y.l(this.x);
        D0(0L);
        if (((PictureCommonFragment) this).e.o0) {
            M1(g8.a.j());
        } else {
            O1(new ArrayList(g8.a.i()));
        }
    }

    public final void j2() {
        if (this.u > 0) {
            this.m.post(new f());
        }
    }

    public final void l2() {
        this.y.l(this.x);
        if (i8.a.f(((PictureCommonFragment) this).e.a, getContext())) {
            I1();
            return;
        }
        String[] strArrA = i8.b.a(((PictureCommonFragment) this).e.a);
        m0(true, strArrA);
        if (PictureSelectionConfig.Z0 != null) {
            W(-1, strArrA);
        } else {
            i8.a.b().requestPermissions(this, strArrA, new s(strArrA));
        }
    }

    public final void n2(ArrayList<LocalMedia> arrayList) {
        D0(0L);
        z0(false);
        this.y.k(arrayList);
        g8.a.e();
        g8.a.f();
        j2();
        if (this.y.f()) {
            q2();
        } else {
            R1();
        }
    }

    public final void o2() {
        int firstVisiblePosition;
        if (!((PictureCommonFragment) this).e.y0 || (firstVisiblePosition = this.m.getFirstVisiblePosition()) == -1) {
            return;
        }
        ArrayList arrayListD = this.y.d();
        if (arrayListD.size() <= firstVisiblePosition || ((LocalMedia) arrayListD.get(firstVisiblePosition)).l() <= 0) {
            return;
        }
        this.r.setText(l8.d.e(getContext(), ((LocalMedia) arrayListD.get(firstVisiblePosition)).l()));
    }

    public final void p2() {
        if (((PictureCommonFragment) this).e.y0 && this.y.d().size() > 0 && this.r.getAlpha() == 0.0f) {
            this.r.animate().setDuration(150L).alphaBy(1.0f).start();
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void r0(boolean z, LocalMedia localMedia) {
        this.p.h();
        this.q.setSelectedChange(false);
        if (J1(z)) {
            this.y.h(localMedia.m);
            this.m.postDelayed(new k(), C);
        } else {
            this.y.h(localMedia.m);
        }
        if (z) {
            return;
        }
        z0(true);
    }

    public void z0(boolean z) {
        if (PictureSelectionConfig.S0.c().W()) {
            int i2 = 0;
            while (i2 < g8.a.l()) {
                LocalMedia localMedia = (LocalMedia) g8.a.n().get(i2);
                i2++;
                localMedia.j0(i2);
                if (z) {
                    this.y.h(localMedia.m);
                }
            }
        }
    }

    public final void K1(boolean z, List<LocalMediaFolder> list) {
        LocalMediaFolder localMediaFolderJ;
        if (l8.a.c(getActivity())) {
            return;
        }
        if (list.size() > 0) {
            if (z) {
                LocalMediaFolder localMediaFolder = list.get(0);
                g8.a.p(localMediaFolder);
                localMediaFolderJ = localMediaFolder;
            } else if (g8.a.j() != null) {
                localMediaFolderJ = g8.a.j();
            } else {
                LocalMediaFolder localMediaFolder2 = list.get(0);
                g8.a.p(localMediaFolder2);
                localMediaFolderJ = localMediaFolder2;
            }
            this.o.setTitle(localMediaFolderJ.f());
            this.z.c(list);
            PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
            if (pictureSelectionConfig.e0) {
                if (pictureSelectionConfig.I0) {
                    this.m.setEnabledLoadMore(true);
                    return;
                } else {
                    Z1(localMediaFolderJ.a());
                    return;
                }
            }
            m2(localMediaFolderJ.c());
            return;
        }
        q2();
    }

    public final void L1(ArrayList<LocalMedia> arrayList, boolean z) {
        if (l8.a.c(getActivity())) {
            return;
        }
        this.m.setEnabledLoadMore(z);
        if (this.m.a() && arrayList.size() == 0) {
            a();
        } else {
            m2(arrayList);
        }
    }

    public final void M1(LocalMediaFolder localMediaFolder) {
        boolean z;
        String name;
        if (!l8.a.c(getActivity())) {
            String str = ((PictureCommonFragment) this).e.Y;
            if (localMediaFolder != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                name = localMediaFolder.f();
            } else {
                name = new File(str).getName();
            }
            this.o.setTitle(name);
            if (z) {
                g8.a.p(localMediaFolder);
                m2(localMediaFolder.c());
            } else {
                q2();
            }
        }
    }

    public int N() {
        int iA = x7.b.a(getContext(), 1);
        if (iA != 0) {
            return iA;
        }
        return R.layout.ps_fragment_selector;
    }

    public final void N1(List<LocalMedia> list, boolean z) {
        if (l8.a.c(getActivity())) {
            return;
        }
        this.m.setEnabledLoadMore(z);
        if (this.m.a()) {
            k2(list);
            if (list.size() > 0) {
                int size = this.y.d().size();
                this.y.d().addAll(list);
                PictureImageGridAdapter pictureImageGridAdapter = this.y;
                pictureImageGridAdapter.notifyItemRangeChanged(size, pictureImageGridAdapter.getItemCount());
                R1();
            } else {
                a();
            }
            if (list.size() < 10) {
                RecyclerPreloadView recyclerPreloadView = this.m;
                recyclerPreloadView.onScrolled(recyclerPreloadView.getScrollX(), this.m.getScrollY());
            }
        }
    }

    public final void O1(List<LocalMediaFolder> list) {
        LocalMediaFolder localMediaFolderJ;
        if (l8.a.c(getActivity())) {
            return;
        }
        if (list.size() > 0) {
            if (g8.a.j() != null) {
                localMediaFolderJ = g8.a.j();
            } else {
                LocalMediaFolder localMediaFolder = list.get(0);
                g8.a.p(localMediaFolder);
                localMediaFolderJ = localMediaFolder;
            }
            this.o.setTitle(localMediaFolderJ.f());
            this.z.c(list);
            if (((PictureCommonFragment) this).e.e0) {
                L1(new ArrayList<>(g8.a.k()), true);
                return;
            } else {
                m2(localMediaFolderJ.c());
                return;
            }
        }
        q2();
    }

    public final void P1(ArrayList<LocalMedia> arrayList, boolean z) {
        if (l8.a.c(getActivity())) {
            return;
        }
        this.m.setEnabledLoadMore(z);
        if (arrayList.size() == 0) {
            this.y.d().clear();
        }
        m2(arrayList);
        this.m.onScrolled(0, 0);
        this.m.smoothScrollToPosition(0);
    }

    public final void S1() {
        y7.a aVarD = y7.a.d(getContext());
        this.z = aVarD;
        aVarD.l(new r());
        G1();
    }

    public final void f2(int i2, boolean z) {
        ArrayList<LocalMedia> arrayList;
        int iG;
        long jA;
        int i3;
        FragmentActivity activity = getActivity();
        String str = PictureSelectorPreviewFragment.P;
        if (l8.a.b(activity, str)) {
            if (z) {
                ArrayList<LocalMedia> arrayList2 = new ArrayList<>(g8.a.n());
                jA = 0;
                arrayList = arrayList2;
                iG = arrayList2.size();
            } else {
                arrayList = new ArrayList<>(this.y.d());
                iG = g8.a.j().g();
                jA = g8.a.j().a();
            }
            if (!z) {
                PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
                if (pictureSelectionConfig.L) {
                    RecyclerPreloadView recyclerPreloadView = this.m;
                    if (pictureSelectionConfig.K) {
                        i3 = 0;
                    } else {
                        i3 = l8.e.i(getContext());
                    }
                    f8.a.c(recyclerPreloadView, i3);
                }
            }
            c8.r rVar = PictureSelectionConfig.b1;
            if (rVar != null) {
                rVar.a(getContext(), i2, iG, ((PictureCommonFragment) this).c, jA, this.o.getTitleText(), this.y.g(), arrayList, z);
            } else if (l8.a.b(getActivity(), str)) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragmentP1 = PictureSelectorPreviewFragment.P1();
                pictureSelectorPreviewFragmentP1.e2(z, this.o.getTitleText(), this.y.g(), i2, iG, ((PictureCommonFragment) this).c, jA, arrayList);
                w7.a.a(getActivity(), str, pictureSelectorPreviewFragmentP1);
            }
        }
    }

    public void h0() {
        G0(requireView());
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void m2(ArrayList<LocalMedia> arrayList) {
        long jL = L();
        if (jL > 0) {
            requireView().postDelayed(new l(arrayList), jL);
        } else {
            n2(arrayList);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        SlideSelectTouchListener slideSelectTouchListener = this.A;
        if (slideSelectTouchListener != null) {
            slideSelectTouchListener.q();
        }
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("com.luck.picture.lib.all_folder_size", this.t);
        bundle.putInt("com.luck.picture.lib.current_page", ((PictureCommonFragment) this).c);
        bundle.putInt("com.luck.picture.lib.current_preview_position", this.m.getLastVisiblePosition());
        bundle.putBoolean("com.luck.picture.lib.display_camera", this.y.g());
        g8.a.p(g8.a.j());
        g8.a.a(this.z.f());
        g8.a.b(this.y.d());
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        boolean z;
        super.onViewCreated(view, bundle);
        h2(bundle);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.n = (TextView) view.findViewById(R.id.tv_data_empty);
        this.q = (CompleteSelectView) view.findViewById(R.id.ps_complete_select);
        this.o = (TitleBar) view.findViewById(R.id.title_bar);
        this.p = (BottomNavBar) view.findViewById(R.id.bottom_nar_bar);
        this.r = (TextView) view.findViewById(R.id.tv_current_data_time);
        e2();
        S1();
        W1();
        U1();
        V1(view);
        T1();
        if (this.w) {
            i2();
        } else {
            l2();
        }
    }

    public final void q2() {
        int i2;
        if (g8.a.j() == null || g8.a.j().a() == -1) {
            if (this.n.getVisibility() == 8) {
                this.n.setVisibility(0);
            }
            this.n.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ps_ic_no_data, 0, 0);
            if (((PictureCommonFragment) this).e.a == x7.e.b()) {
                i2 = R.string.ps_audio_empty;
            } else {
                i2 = R.string.ps_empty;
            }
            this.n.setText(getString(i2));
        }
    }
}
