package com.luck.picture.lib;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import c8.c0;
import com.luck.picture.lib.adapter.PicturePreviewAdapter;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewGalleryAdapter;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.HorizontalItemDecoration;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.magical.MagicalView;
import com.luck.picture.lib.magical.ViewParams;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.PreviewBottomNavBar;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.luck.picture.lib.widget.TitleBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PictureSelectorPreviewFragment extends PictureCommonFragment {
    public static final String P = PictureSelectorPreviewFragment.class.getSimpleName();
    public boolean A;
    public int B;
    public int C;
    public int D;
    public TextView F;
    public TextView G;
    public View H;
    public CompleteSelectView I;
    public RecyclerView L;
    public PreviewGalleryAdapter M;
    public MagicalView n;
    public ViewPager2 o;
    public PicturePreviewAdapter p;
    public PreviewBottomNavBar q;
    public PreviewTitleBar r;
    public int t;
    public boolean u;
    public boolean v;
    public String w;
    public boolean x;
    public boolean y;
    public boolean z;
    public ArrayList<LocalMedia> m = new ArrayList<>();
    public boolean s = true;
    public long E = -1L;
    public boolean J = true;
    public boolean K = false;
    public List<View> N = new ArrayList();
    public final ViewPager2.OnPageChangeCallback O = new n();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectorPreviewFragment.this.H.performClick();
        }
    }

    public class a0 implements View.OnClickListener {
        public a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.y) {
                pictureSelectorPreviewFragment.y1();
                return;
            }
            LocalMedia localMedia = pictureSelectorPreviewFragment.m.get(pictureSelectorPreviewFragment.o.getCurrentItem());
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment2.u(localMedia, pictureSelectorPreviewFragment2.F.isSelected()) == 0) {
                c0 c0Var = PictureSelectionConfig.n1;
                if (c0Var != null) {
                    c0Var.a(PictureSelectorPreviewFragment.this.F);
                } else {
                    PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                    pictureSelectorPreviewFragment3.F.startAnimation(AnimationUtils.loadAnimation(pictureSelectorPreviewFragment3.getContext(), R$anim.ps_anim_modal_in));
                }
            }
        }
    }

    public class b extends WrapContentLinearLayoutManager {

        public class a extends LinearSmoothScroller {
            public a(Context context) {
                super(context);
            }

            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 300.0f / displayMetrics.densityDpi;
            }
        }

        public b(Context context) {
            super(context);
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            super.smoothScrollToPosition(recyclerView, state, i);
            a aVar = new a(recyclerView.getContext());
            aVar.setTargetPosition(i);
            startSmoothScroll(aVar);
        }
    }

    public class b0 implements BasePreviewHolder.a {
        public b0() {
        }

        public /* synthetic */ b0(PictureSelectorPreviewFragment pictureSelectorPreviewFragment, k kVar) {
            this();
        }

        public void a(LocalMedia localMedia) {
            if (((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.O) {
                return;
            }
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.y) {
                pictureSelectorPreviewFragment.U1(localMedia);
            }
        }

        public void onBackPressed() {
            if (((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.K) {
                PictureSelectorPreviewFragment.this.b2();
                return;
            }
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.y) {
                if (((PictureCommonFragment) pictureSelectorPreviewFragment).e.L) {
                    PictureSelectorPreviewFragment.this.n.t();
                    return;
                } else {
                    PictureSelectorPreviewFragment.this.D1();
                    return;
                }
            }
            if (pictureSelectorPreviewFragment.u || !((PictureCommonFragment) pictureSelectorPreviewFragment).e.L) {
                PictureSelectorPreviewFragment.this.X();
            } else {
                PictureSelectorPreviewFragment.this.n.t();
            }
        }

        public void b(String str) {
            if (TextUtils.isEmpty(str)) {
                PictureSelectorPreviewFragment.this.r.setTitle((PictureSelectorPreviewFragment.this.t + 1) + "/" + PictureSelectorPreviewFragment.this.B);
                return;
            }
            PictureSelectorPreviewFragment.this.r.setTitle(str);
        }
    }

    public class c implements PreviewGalleryAdapter.c {

        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.L) {
                    PictureSelectorPreviewFragment.this.p.m(this.a);
                }
            }
        }

        public c() {
        }

        public void a(int i, LocalMedia localMedia, View view) {
            String string = TextUtils.isEmpty(((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.c0) ? PictureSelectorPreviewFragment.this.getString(R.string.ps_camera_roll) : ((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.c0;
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.u || TextUtils.equals(pictureSelectorPreviewFragment.w, string) || TextUtils.equals(localMedia.t(), PictureSelectorPreviewFragment.this.w)) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                if (!pictureSelectorPreviewFragment2.u) {
                    i = pictureSelectorPreviewFragment2.x ? localMedia.m - 1 : localMedia.m;
                }
                if (i == pictureSelectorPreviewFragment2.o.getCurrentItem() && localMedia.C()) {
                    return;
                }
                LocalMedia localMediaD = PictureSelectorPreviewFragment.this.p.d(i);
                if ((localMediaD == null || TextUtils.equals(localMedia.u(), localMediaD.u())) && localMedia.p() == localMediaD.p()) {
                    if (PictureSelectorPreviewFragment.this.o.getAdapter() != null) {
                        PictureSelectorPreviewFragment.this.o.setAdapter(null);
                        PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                        pictureSelectorPreviewFragment3.o.setAdapter(pictureSelectorPreviewFragment3.p);
                    }
                    PictureSelectorPreviewFragment.this.o.setCurrentItem(i, false);
                    PictureSelectorPreviewFragment.this.Q1(localMedia);
                    PictureSelectorPreviewFragment.this.o.post(new a(i));
                }
            }
        }
    }

    public class d extends ItemTouchHelper.Callback {

        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PictureSelectorPreviewFragment.this.K = true;
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PictureSelectorPreviewFragment.this.J = true;
            }
        }

        public boolean isLongPressDragEnabled() {
            return true;
        }

        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        }

        public d() {
        }

        public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            int iH;
            viewHolder.itemView.setAlpha(1.0f);
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.K) {
                pictureSelectorPreviewFragment.K = false;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.1f, 1.0f), ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.1f, 1.0f));
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.setDuration(50L);
                animatorSet.start();
                animatorSet.addListener(new b());
            }
            super.clearView(recyclerView, viewHolder);
            PictureSelectorPreviewFragment.this.M.notifyItemChanged(viewHolder.getAbsoluteAdapterPosition());
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment2.u && PictureSelectorPreviewFragment.this.o.getCurrentItem() != (iH = pictureSelectorPreviewFragment2.M.h()) && iH != -1) {
                if (PictureSelectorPreviewFragment.this.o.getAdapter() != null) {
                    PictureSelectorPreviewFragment.this.o.setAdapter(null);
                    PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                    pictureSelectorPreviewFragment3.o.setAdapter(pictureSelectorPreviewFragment3.p);
                }
                PictureSelectorPreviewFragment.this.o.setCurrentItem(iH, false);
            }
            if (!PictureSelectionConfig.S0.c().W() || l8.a.c(PictureSelectorPreviewFragment.this.getActivity())) {
                return;
            }
            List fragments = PictureSelectorPreviewFragment.this.getActivity().getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = (Fragment) fragments.get(i);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).z0(true);
                }
            }
        }

        public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            viewHolder.itemView.setAlpha(0.7f);
            return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
        }

        public void onChildDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.J) {
                pictureSelectorPreviewFragment.J = false;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.0f, 1.1f), ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.0f, 1.1f));
                animatorSet.setDuration(50L);
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.start();
                animatorSet.addListener(new a());
            }
            super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
        }

        public long getAnimationDuration(@NonNull RecyclerView recyclerView, int i, float f, float f2) {
            return super.getAnimationDuration(recyclerView, i, f, f2);
        }

        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            try {
                int absoluteAdapterPosition = viewHolder.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = viewHolder2.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition < absoluteAdapterPosition2) {
                    int i = absoluteAdapterPosition;
                    while (i < absoluteAdapterPosition2) {
                        int i2 = i + 1;
                        Collections.swap(PictureSelectorPreviewFragment.this.M.g(), i, i2);
                        Collections.swap(g8.a.n(), i, i2);
                        PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
                        if (pictureSelectorPreviewFragment.u) {
                            Collections.swap(pictureSelectorPreviewFragment.m, i, i2);
                        }
                        i = i2;
                    }
                } else {
                    for (int i3 = absoluteAdapterPosition; i3 > absoluteAdapterPosition2; i3--) {
                        int i4 = i3 - 1;
                        Collections.swap(PictureSelectorPreviewFragment.this.M.g(), i3, i4);
                        Collections.swap(g8.a.n(), i3, i4);
                        PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                        if (pictureSelectorPreviewFragment2.u) {
                            Collections.swap(pictureSelectorPreviewFragment2.m, i3, i4);
                        }
                    }
                }
                PictureSelectorPreviewFragment.this.M.notifyItemMoved(absoluteAdapterPosition, absoluteAdapterPosition2);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }

        public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i) {
            super.onSelectedChanged(viewHolder, i);
        }
    }

    public class e implements PreviewGalleryAdapter.d {
        public final /* synthetic */ ItemTouchHelper a;

        public e(ItemTouchHelper itemTouchHelper) {
            this.a = itemTouchHelper;
        }

        public void a(RecyclerView.ViewHolder viewHolder, int i, View view) {
            ((Vibrator) PictureSelectorPreviewFragment.this.getActivity().getSystemService("vibrator")).vibrate(50L);
            if (PictureSelectorPreviewFragment.this.M.getItemCount() != ((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.k) {
                this.a.startDrag(viewHolder);
            } else if (viewHolder.getLayoutPosition() != PictureSelectorPreviewFragment.this.M.getItemCount() - 1) {
                this.a.startDrag(viewHolder);
            }
        }
    }

    public class f extends BottomNavBar.b {
        public f() {
        }

        public void a() {
            PictureSelectorPreviewFragment.this.C0();
        }

        public void b() {
            if (PictureSelectionConfig.Y0 != null) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
                PictureSelectionConfig.Y0.a(PictureSelectorPreviewFragment.this, pictureSelectorPreviewFragment.m.get(pictureSelectorPreviewFragment.o.getCurrentItem()), 696);
            }
        }

        public void c() {
            int currentItem = PictureSelectorPreviewFragment.this.o.getCurrentItem();
            if (PictureSelectorPreviewFragment.this.m.size() > currentItem) {
                PictureSelectorPreviewFragment.this.u(PictureSelectorPreviewFragment.this.m.get(currentItem), false);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            pictureSelectorPreviewFragment.p.j(pictureSelectorPreviewFragment.t);
        }
    }

    public class h implements c8.d<int[]> {
        public h() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(int[] iArr) {
            PictureSelectorPreviewFragment.this.j2(iArr);
        }
    }

    public class i implements c8.d<int[]> {
        public i() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(int[] iArr) {
            PictureSelectorPreviewFragment.this.j2(iArr);
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ int[] a;

        public j(int[] iArr) {
            this.a = iArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            MagicalView magicalView = PictureSelectorPreviewFragment.this.n;
            int[] iArr = this.a;
            magicalView.K(iArr[0], iArr[1], false);
        }
    }

    public class k implements f8.c {
        public k() {
        }

        public void a(boolean z) {
            PictureSelectorPreviewFragment.this.Z1(z);
        }

        public void b(MagicalView magicalView, boolean z) {
            PictureSelectorPreviewFragment.this.X1(magicalView, z);
        }

        public void c() {
            PictureSelectorPreviewFragment.this.a2();
        }

        public void d(float f) {
            PictureSelectorPreviewFragment.this.W1(f);
        }

        public void e() {
            PictureSelectorPreviewFragment.this.Y1();
        }
    }

    public class l extends AnimatorListenerAdapter {
        public l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PictureSelectorPreviewFragment.this.A = false;
        }
    }

    public class m implements y7.b.a {
        public final /* synthetic */ LocalMedia a;

        public class a implements c8.d<String> {
            public a() {
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public void a(String str) {
                String string;
                PictureSelectorPreviewFragment.this.E();
                if (TextUtils.isEmpty(str)) {
                    if (x7.d.d(m.this.a.q())) {
                        string = PictureSelectorPreviewFragment.this.getString(R.string.ps_save_audio_error);
                    } else {
                        string = x7.d.i(m.this.a.q()) ? PictureSelectorPreviewFragment.this.getString(R.string.ps_save_video_error) : PictureSelectorPreviewFragment.this.getString(R.string.ps_save_image_error);
                    }
                    l8.r.c(PictureSelectorPreviewFragment.this.getContext(), string);
                    return;
                }
                new w7.g(PictureSelectorPreviewFragment.this.getActivity(), str);
                l8.r.c(PictureSelectorPreviewFragment.this.getContext(), PictureSelectorPreviewFragment.this.getString(R.string.ps_save_success) + "\n" + str);
            }
        }

        public m(LocalMedia localMedia) {
            this.a = localMedia;
        }

        public void a() {
            String strD = this.a.d();
            if (x7.d.g(strD)) {
                PictureSelectorPreviewFragment.this.I0();
            }
            l8.g.a(PictureSelectorPreviewFragment.this.getContext(), strD, this.a.q(), new a());
        }
    }

    public class n extends ViewPager2.OnPageChangeCallback {
        public n() {
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (PictureSelectorPreviewFragment.this.m.size() > i) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
                int i3 = pictureSelectorPreviewFragment.C / 2;
                ArrayList<LocalMedia> arrayList = pictureSelectorPreviewFragment.m;
                if (i2 >= i3) {
                    i++;
                }
                LocalMedia localMedia = arrayList.get(i);
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                pictureSelectorPreviewFragment2.F.setSelected(pictureSelectorPreviewFragment2.N1(localMedia));
                PictureSelectorPreviewFragment.this.Q1(localMedia);
                PictureSelectorPreviewFragment.this.S1(localMedia);
            }
        }

        public void onPageSelected(int i) {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            pictureSelectorPreviewFragment.t = i;
            pictureSelectorPreviewFragment.r.setTitle((PictureSelectorPreviewFragment.this.t + 1) + "/" + PictureSelectorPreviewFragment.this.B);
            if (PictureSelectorPreviewFragment.this.m.size() > i) {
                LocalMedia localMedia = PictureSelectorPreviewFragment.this.m.get(i);
                PictureSelectorPreviewFragment.this.S1(localMedia);
                if (PictureSelectorPreviewFragment.this.M1()) {
                    PictureSelectorPreviewFragment.this.v1(i);
                }
                if (((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.L) {
                    PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                    if (pictureSelectorPreviewFragment2.u && ((PictureCommonFragment) pictureSelectorPreviewFragment2).e.B0) {
                        PictureSelectorPreviewFragment.this.k2(i);
                    } else {
                        PictureSelectorPreviewFragment.this.p.m(i);
                    }
                } else if (((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.B0) {
                    PictureSelectorPreviewFragment.this.k2(i);
                }
                PictureSelectorPreviewFragment.this.Q1(localMedia);
                PictureSelectorPreviewFragment.this.q.i(x7.d.i(localMedia.q()) || x7.d.d(localMedia.q()));
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                if (pictureSelectorPreviewFragment3.y || pictureSelectorPreviewFragment3.u || ((PictureCommonFragment) pictureSelectorPreviewFragment3).e.o0 || !((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.e0) {
                    return;
                }
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment4 = PictureSelectorPreviewFragment.this;
                if (pictureSelectorPreviewFragment4.s) {
                    if (i == (pictureSelectorPreviewFragment4.p.getItemCount() - 1) - 10 || i == PictureSelectorPreviewFragment.this.p.getItemCount() - 1) {
                        PictureSelectorPreviewFragment.this.O1();
                    }
                }
            }
        }
    }

    public class o implements Runnable {
        public final /* synthetic */ int a;

        public o(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorPreviewFragment.this.p.n(this.a);
        }
    }

    public class p implements c8.d<int[]> {
        public final /* synthetic */ int a;

        public p(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(int[] iArr) {
            PictureSelectorPreviewFragment.this.h2(iArr[0], iArr[1], this.a);
        }
    }

    public class q implements c8.d<int[]> {
        public final /* synthetic */ int a;

        public q(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(int[] iArr) {
            PictureSelectorPreviewFragment.this.h2(iArr[0], iArr[1], this.a);
        }
    }

    public class r implements c8.d<a8.b> {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ c8.d b;

        public r(LocalMedia localMedia, c8.d dVar) {
            this.a = localMedia;
            this.b = dVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(a8.b bVar) {
            if (bVar.c() > 0) {
                this.a.u0(bVar.c());
            }
            if (bVar.b() > 0) {
                this.a.f0(bVar.b());
            }
            c8.d dVar = this.b;
            if (dVar != null) {
                dVar.a(new int[]{this.a.B(), this.a.o()});
            }
        }
    }

    public class s implements c8.d<a8.b> {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ c8.d b;

        public s(LocalMedia localMedia, c8.d dVar) {
            this.a = localMedia;
            this.b = dVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(a8.b bVar) {
            if (bVar.c() > 0) {
                this.a.u0(bVar.c());
            }
            if (bVar.b() > 0) {
                this.a.f0(bVar.b());
            }
            c8.d dVar = this.b;
            if (dVar != null) {
                dVar.a(new int[]{this.a.B(), this.a.o()});
            }
        }
    }

    public class t implements c8.d<int[]> {
        public t() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(int[] iArr) {
            PictureSelectorPreviewFragment.this.w1(iArr);
        }
    }

    public class u implements c8.d<int[]> {
        public u() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(int[] iArr) {
            PictureSelectorPreviewFragment.this.w1(iArr);
        }
    }

    public class v extends c8.u<LocalMedia> {
        public v() {
        }

        public void a(ArrayList<LocalMedia> arrayList, boolean z) {
            PictureSelectorPreviewFragment.this.E1(arrayList, z);
        }
    }

    public class w extends c8.u<LocalMedia> {
        public w() {
        }

        public void a(ArrayList<LocalMedia> arrayList, boolean z) {
            PictureSelectorPreviewFragment.this.E1(arrayList, z);
        }
    }

    public class x implements View.OnClickListener {
        public final /* synthetic */ SelectMainStyle a;

        public x(SelectMainStyle selectMainStyle) {
            this.a = selectMainStyle;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0027 */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            if (this.a.R() && g8.a.l() == 0) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
                if (pictureSelectorPreviewFragment.u(pictureSelectorPreviewFragment.m.get(pictureSelectorPreviewFragment.o.getCurrentItem()), false) != 0) {
                    z = false;
                }
            } else if (g8.a.l() <= 0) {
                z = false;
            }
            if (((PictureCommonFragment) PictureSelectorPreviewFragment.this).e.N && g8.a.l() == 0) {
                PictureSelectorPreviewFragment.this.f0();
            } else if (z) {
                PictureSelectorPreviewFragment.this.H();
            }
        }
    }

    public class y extends TitleBar.a {
        public y() {
        }

        public void a() {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.y) {
                if (((PictureCommonFragment) pictureSelectorPreviewFragment).e.L) {
                    PictureSelectorPreviewFragment.this.n.t();
                    return;
                } else {
                    PictureSelectorPreviewFragment.this.D1();
                    return;
                }
            }
            if (pictureSelectorPreviewFragment.u || !((PictureCommonFragment) pictureSelectorPreviewFragment).e.L) {
                PictureSelectorPreviewFragment.this.X();
            } else {
                PictureSelectorPreviewFragment.this.n.t();
            }
        }
    }

    public class z implements View.OnClickListener {
        public z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectorPreviewFragment.this.y1();
        }
    }

    public final void C1(LocalMedia localMedia, boolean z2, c8.d<int[]> dVar) {
        boolean z3;
        if (!z2 || ((localMedia.B() > 0 && localMedia.o() > 0 && localMedia.B() <= localMedia.o()) || !((PictureCommonFragment) this).e.G0)) {
            z3 = true;
        } else {
            this.o.setAlpha(0.0f);
            l8.j.m(getContext(), localMedia.d(), new s(localMedia, dVar));
            z3 = false;
        }
        if (z3) {
            dVar.a(new int[]{localMedia.B(), localMedia.o()});
        }
    }

    public final void F1() {
        for (int i2 = 0; i2 < this.N.size(); i2++) {
            this.N.get(i2).setEnabled(true);
        }
        this.q.getEditor().setEnabled(true);
    }

    public void W1(float f2) {
        for (int i2 = 0; i2 < this.N.size(); i2++) {
            if (!(this.N.get(i2) instanceof TitleBar)) {
                this.N.get(i2).setAlpha(f2);
            }
        }
    }

    public final void i2() {
        for (int i2 = 0; i2 < this.N.size(); i2++) {
            this.N.get(i2).setEnabled(false);
        }
        this.q.getEditor().setEnabled(false);
    }

    public static PictureSelectorPreviewFragment P1() {
        PictureSelectorPreviewFragment pictureSelectorPreviewFragment = new PictureSelectorPreviewFragment();
        pictureSelectorPreviewFragment.setArguments(new Bundle());
        return pictureSelectorPreviewFragment;
    }

    public String A1() {
        return P;
    }

    public final void H1() {
        this.q.f();
        this.q.h();
        this.q.setOnBottomNavBarListener(new f());
    }

    public final void I1() {
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        if (l8.q.c(selectMainStyleC.B())) {
            this.F.setBackgroundResource(selectMainStyleC.B());
        } else if (l8.q.c(selectMainStyleC.G())) {
            this.F.setBackgroundResource(selectMainStyleC.G());
        }
        if (l8.q.f(selectMainStyleC.D())) {
            this.G.setText(selectMainStyleC.D());
        } else {
            this.G.setText("");
        }
        if (l8.q.b(selectMainStyleC.F())) {
            this.G.setTextSize(selectMainStyleC.F());
        }
        if (l8.q.c(selectMainStyleC.E())) {
            this.G.setTextColor(selectMainStyleC.E());
        }
        if (l8.q.b(selectMainStyleC.C())) {
            if (this.F.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                if (this.F.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.F.getLayoutParams())).rightMargin = selectMainStyleC.C();
                }
            } else if (this.F.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.F.getLayoutParams()).rightMargin = selectMainStyleC.C();
            }
        }
        this.I.c();
        this.I.setSelectedChange(true);
        if (selectMainStyleC.R()) {
            if (this.I.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.I.getLayoutParams();
                int i2 = R.id.title_bar;
                layoutParams.topToTop = i2;
                ((ConstraintLayout.LayoutParams) this.I.getLayoutParams()).bottomToBottom = i2;
                if (((PictureCommonFragment) this).e.K) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.I.getLayoutParams())).topMargin = l8.e.i(getContext());
                }
            } else if ((this.I.getLayoutParams() instanceof RelativeLayout.LayoutParams) && ((PictureCommonFragment) this).e.K) {
                ((RelativeLayout.LayoutParams) this.I.getLayoutParams()).topMargin = l8.e.i(getContext());
            }
        }
        if (selectMainStyleC.V()) {
            if (this.F.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.F.getLayoutParams();
                int i3 = R.id.bottom_nar_bar;
                layoutParams2.topToTop = i3;
                ((ConstraintLayout.LayoutParams) this.F.getLayoutParams()).bottomToBottom = i3;
                ((ConstraintLayout.LayoutParams) this.G.getLayoutParams()).topToTop = i3;
                ((ConstraintLayout.LayoutParams) this.G.getLayoutParams()).bottomToBottom = i3;
                ((ConstraintLayout.LayoutParams) this.H.getLayoutParams()).topToTop = i3;
                ((ConstraintLayout.LayoutParams) this.H.getLayoutParams()).bottomToBottom = i3;
            }
        } else if (((PictureCommonFragment) this).e.K) {
            if (this.G.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.G.getLayoutParams())).topMargin = l8.e.i(getContext());
            } else if (this.G.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.G.getLayoutParams()).topMargin = l8.e.i(getContext());
            }
        }
        this.I.setOnClickListener(new x(selectMainStyleC));
    }

    public void J1(ViewGroup viewGroup) {
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        if (selectMainStyleC.T()) {
            this.L = new RecyclerView(getContext());
            if (l8.q.c(selectMainStyleC.n())) {
                this.L.setBackgroundResource(selectMainStyleC.n());
            } else {
                this.L.setBackgroundResource(R.drawable.ps_preview_gallery_bg);
            }
            viewGroup.addView(this.L);
            ViewGroup.LayoutParams layoutParams = this.L.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                layoutParams2.bottomToTop = R.id.bottom_nar_bar;
                layoutParams2.startToStart = 0;
                layoutParams2.endToEnd = 0;
            }
            b bVar = new b(getContext());
            RecyclerView.ItemAnimator itemAnimator = this.L.getItemAnimator();
            if (itemAnimator != null) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
            if (this.L.getItemDecorationCount() == 0) {
                this.L.addItemDecoration(new HorizontalItemDecoration(Integer.MAX_VALUE, l8.e.a(getContext(), 6.0f)));
            }
            bVar.setOrientation(0);
            this.L.setLayoutManager(bVar);
            if (g8.a.l() > 0) {
                this.L.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getContext(), R$anim.ps_anim_layout_fall_enter));
            }
            this.M = new PreviewGalleryAdapter(this.u, g8.a.n());
            Q1(this.m.get(this.t));
            this.L.setAdapter(this.M);
            this.M.m(new c());
            if (g8.a.l() > 0) {
                this.L.setVisibility(0);
            } else {
                this.L.setVisibility(4);
            }
            u1(this.L);
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new d());
            itemTouchHelper.attachToRecyclerView(this.L);
            this.M.n(new e(itemTouchHelper));
        }
    }

    public final void K1() {
        if (PictureSelectionConfig.S0.d().s()) {
            this.r.setVisibility(8);
        }
        this.r.d();
        this.r.setOnTitleBarListener(new y());
        this.r.setTitle((this.t + 1) + "/" + this.B);
        this.r.getImageDelete().setOnClickListener(new z());
        this.H.setOnClickListener(new a0());
        this.F.setOnClickListener(new a());
    }

    public final boolean M1() {
        return !this.u && ((PictureCommonFragment) this).e.L;
    }

    public final void O1() {
        int i2 = ((PictureCommonFragment) this).c + 1;
        ((PictureCommonFragment) this).c = i2;
        z7.e eVar = PictureSelectionConfig.Q0;
        if (eVar == null) {
            ((PictureCommonFragment) this).d.h(this.E, i2, ((PictureCommonFragment) this).e.d0, new w());
            return;
        }
        Context context = getContext();
        long j2 = this.E;
        int i3 = ((PictureCommonFragment) this).c;
        int i4 = ((PictureCommonFragment) this).e.d0;
        eVar.b(context, j2, i3, i4, i4, new v());
    }

    public final void Q1(LocalMedia localMedia) {
        if (this.M == null || !PictureSelectionConfig.S0.c().T()) {
            return;
        }
        this.M.i(localMedia);
    }

    public final void R1(boolean z2, LocalMedia localMedia) {
        if (this.M == null || !PictureSelectionConfig.S0.c().T()) {
            return;
        }
        if (this.L.getVisibility() == 4) {
            this.L.setVisibility(0);
        }
        if (z2) {
            if (((PictureCommonFragment) this).e.j == 1) {
                this.M.clear();
            }
            this.M.e(localMedia);
            this.L.smoothScrollToPosition(this.M.getItemCount() - 1);
            return;
        }
        this.M.l(localMedia);
        if (g8.a.l() == 0) {
            this.L.setVisibility(4);
        }
    }

    public void S1(LocalMedia localMedia) {
        if (PictureSelectionConfig.S0.c().U() && PictureSelectionConfig.S0.c().W()) {
            this.F.setText("");
            for (int i2 = 0; i2 < g8.a.l(); i2++) {
                LocalMedia localMedia2 = (LocalMedia) g8.a.n().get(i2);
                if (TextUtils.equals(localMedia2.u(), localMedia.u()) || localMedia2.p() == localMedia.p()) {
                    localMedia.j0(localMedia2.r());
                    localMedia2.o0(localMedia.v());
                    this.F.setText(l8.s.g(Integer.valueOf(localMedia.r())));
                }
            }
        }
    }

    public void T1() {
        if (this.y) {
            return;
        }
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

    public final void U1(LocalMedia localMedia) {
        String string;
        c8.g gVar = PictureSelectionConfig.W0;
        if (gVar == null || gVar.a(localMedia)) {
            return;
        }
        if (x7.d.d(localMedia.q()) || x7.d.l(localMedia.d())) {
            string = getString(R.string.ps_prompt_audio_content);
        } else {
            string = (x7.d.i(localMedia.q()) || x7.d.o(localMedia.d())) ? getString(R.string.ps_prompt_video_content) : getString(R.string.ps_prompt_image_content);
        }
        y7.b.c(getContext(), getString(R.string.ps_prompt), string).b(new m(localMedia));
    }

    public void X1(MagicalView magicalView, boolean z2) {
        int iB;
        int iO;
        BasePreviewHolder basePreviewHolderC = this.p.c(this.o.getCurrentItem());
        if (basePreviewHolderC == null) {
            return;
        }
        LocalMedia localMedia = this.m.get(this.o.getCurrentItem());
        if (!localMedia.E() || localMedia.i() <= 0 || localMedia.h() <= 0) {
            iB = localMedia.B();
            iO = localMedia.o();
        } else {
            iB = localMedia.i();
            iO = localMedia.h();
        }
        if (l8.j.n(iB, iO)) {
            basePreviewHolderC.g.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            basePreviewHolderC.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (basePreviewHolderC instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) basePreviewHolderC;
            if (((PictureCommonFragment) this).e.B0) {
                k2(this.o.getCurrentItem());
            } else {
                if (previewVideoHolder.i.getVisibility() != 8 || this.p.e(this.o.getCurrentItem())) {
                    return;
                }
                previewVideoHolder.i.setVisibility(0);
            }
        }
    }

    public void Y1() {
        BasePreviewHolder basePreviewHolderC = this.p.c(this.o.getCurrentItem());
        if (basePreviewHolderC == null) {
            return;
        }
        if (basePreviewHolderC.g.getVisibility() == 8) {
            basePreviewHolderC.g.setVisibility(0);
        }
        if (basePreviewHolderC instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) basePreviewHolderC;
            if (previewVideoHolder.i.getVisibility() == 0) {
                previewVideoHolder.i.setVisibility(8);
            }
        }
    }

    public void Z() {
        this.q.g();
    }

    public void Z1(boolean z2) {
        BasePreviewHolder basePreviewHolderC;
        ViewParams viewParamsD = f8.a.d(this.x ? this.t + 1 : this.t);
        if (viewParamsD == null || (basePreviewHolderC = this.p.c(this.o.getCurrentItem())) == null) {
            return;
        }
        basePreviewHolderC.g.getLayoutParams().width = viewParamsD.c;
        basePreviewHolderC.g.getLayoutParams().height = viewParamsD.d;
        basePreviewHolderC.g.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public void a2() {
        if (this.y && U() && M1()) {
            f0();
        } else {
            X();
        }
    }

    public final void b2() {
        if (this.A) {
            return;
        }
        boolean z2 = this.r.getTranslationY() == 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        float f2 = z2 ? 0.0f : -this.r.getHeight();
        float f3 = z2 ? -this.r.getHeight() : 0.0f;
        float f4 = z2 ? 1.0f : 0.0f;
        float f5 = z2 ? 0.0f : 1.0f;
        for (int i2 = 0; i2 < this.N.size(); i2++) {
            View view = this.N.get(i2);
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", f4, f5));
            if (view instanceof TitleBar) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, "translationY", f2, f3));
            }
        }
        animatorSet.setDuration(350L);
        animatorSet.start();
        this.A = true;
        animatorSet.addListener(new l());
        if (z2) {
            i2();
        } else {
            F1();
        }
    }

    public void c0(Intent intent) {
        if (this.m.size() > this.o.getCurrentItem()) {
            LocalMedia localMedia = this.m.get(this.o.getCurrentItem());
            Uri uriB = x7.a.b(intent);
            localMedia.Z(uriB != null ? uriB.getPath() : "");
            localMedia.T(x7.a.h(intent));
            localMedia.S(x7.a.e(intent));
            localMedia.U(x7.a.f(intent));
            localMedia.V(x7.a.g(intent));
            localMedia.W(x7.a.c(intent));
            localMedia.Y(!TextUtils.isEmpty(localMedia.k()));
            localMedia.X(x7.a.d(intent));
            localMedia.c0(localMedia.E());
            localMedia.q0(localMedia.k());
            if (g8.a.n().contains(localMedia)) {
                LocalMedia localMediaF = localMedia.f();
                if (localMediaF != null) {
                    localMediaF.Z(localMedia.k());
                    localMediaF.Y(localMedia.E());
                    localMediaF.c0(localMedia.F());
                    localMediaF.X(localMedia.j());
                    localMediaF.q0(localMedia.k());
                    localMediaF.T(x7.a.h(intent));
                    localMediaF.S(x7.a.e(intent));
                    localMediaF.U(x7.a.f(intent));
                    localMediaF.V(x7.a.g(intent));
                    localMediaF.W(x7.a.c(intent));
                }
                A0(localMedia);
            } else {
                u(localMedia, false);
            }
            this.p.notifyItemChanged(this.o.getCurrentItem());
            Q1(localMedia);
        }
    }

    public void c2(Bundle bundle) {
        if (bundle != null) {
            ((PictureCommonFragment) this).c = bundle.getInt("com.luck.picture.lib.current_page", 1);
            this.E = bundle.getLong("com.luck.picture.lib.current_bucketId", -1L);
            this.t = bundle.getInt("com.luck.picture.lib.current_preview_position", this.t);
            this.x = bundle.getBoolean("com.luck.picture.lib.display_camera", this.x);
            this.B = bundle.getInt("com.luck.picture.lib.current_album_total", this.B);
            this.y = bundle.getBoolean("com.luck.picture.lib.external_preview", this.y);
            this.z = bundle.getBoolean("com.luck.picture.lib.external_preview_display_delete", this.z);
            this.u = bundle.getBoolean("com.luck.picture.lib.bottom_preview", this.u);
            this.w = bundle.getString("com.luck.picture.lib.current_album_name", "");
            if (this.m.size() == 0) {
                this.m.addAll(new ArrayList(g8.a.m()));
            }
        }
    }

    public void d2(int i2, int i3, ArrayList<LocalMedia> arrayList, boolean z2) {
        this.m = arrayList;
        this.B = i3;
        this.t = i2;
        this.z = z2;
        this.y = true;
    }

    public void e0() {
        if (((PictureCommonFragment) this).e.K) {
            F1();
        }
    }

    public void e2(boolean z2, String str, boolean z3, int i2, int i3, int i4, long j2, ArrayList<LocalMedia> arrayList) {
        ((PictureCommonFragment) this).c = i4;
        this.E = j2;
        this.m = arrayList;
        this.B = i3;
        this.t = i2;
        this.w = str;
        this.x = z3;
        this.u = z2;
    }

    public void f0() {
        PicturePreviewAdapter picturePreviewAdapter = this.p;
        if (picturePreviewAdapter != null) {
            picturePreviewAdapter.destroy();
        }
        super.f0();
    }

    public final void g2() {
        ArrayList<LocalMedia> arrayList;
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        if (l8.q.c(selectMainStyleC.A())) {
            this.n.setBackgroundColor(selectMainStyleC.A());
            return;
        }
        if (((PictureCommonFragment) this).e.a == x7.e.b() || ((arrayList = this.m) != null && arrayList.size() > 0 && x7.d.d(this.m.get(0).q()))) {
            this.n.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.ps_color_white));
        } else {
            this.n.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.ps_color_black));
        }
    }

    public final void h2(int i2, int i3, int i4) {
        this.n.A(i2, i3, true);
        if (this.x) {
            i4++;
        }
        ViewParams viewParamsD = f8.a.d(i4);
        if (viewParamsD == null || i2 == 0 || i3 == 0) {
            this.n.F(0, 0, 0, 0, i2, i3);
        } else {
            this.n.F(viewParamsD.a, viewParamsD.b, viewParamsD.c, viewParamsD.d, i2, i3);
        }
    }

    public final void j2(int[] iArr) {
        int i2;
        this.n.A(iArr[0], iArr[1], false);
        ViewParams viewParamsD = f8.a.d(this.x ? this.t + 1 : this.t);
        if (viewParamsD == null || ((i2 = iArr[0]) == 0 && iArr[1] == 0)) {
            this.o.post(new j(iArr));
            this.n.setBackgroundAlpha(1.0f);
            for (int i3 = 0; i3 < this.N.size(); i3++) {
                this.N.get(i3).setAlpha(1.0f);
            }
        } else {
            this.n.F(viewParamsD.a, viewParamsD.b, viewParamsD.c, viewParamsD.d, i2, iArr[1]);
            this.n.J(false);
        }
        ObjectAnimator.ofFloat(this.o, "alpha", 0.0f, 1.0f).setDuration(50L).start();
    }

    public final void k2(int i2) {
        this.o.post(new o(i2));
    }

    public void l2(LocalMedia localMedia) {
        if (this.v || this.u || !((PictureCommonFragment) this).e.L) {
            return;
        }
        this.o.post(new g());
        if (x7.d.i(localMedia.q())) {
            C1(localMedia, !x7.d.g(localMedia.d()), new h());
        } else {
            B1(localMedia, !x7.d.g(localMedia.d()), new i());
        }
    }

    public void onDestroy() {
        PicturePreviewAdapter picturePreviewAdapter = this.p;
        if (picturePreviewAdapter != null) {
            picturePreviewAdapter.destroy();
        }
        ViewPager2 viewPager2 = this.o;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(this.O);
        }
        super.onDestroy();
    }

    public void r0(boolean z2, LocalMedia localMedia) {
        this.F.setSelected(g8.a.n().contains(localMedia));
        this.q.h();
        this.I.setSelectedChange(true);
        S1(localMedia);
        R1(z2, localMedia);
    }

    public void u1(View... viewArr) {
        Collections.addAll(this.N, viewArr);
    }

    public final void v1(int i2) {
        LocalMedia localMedia = this.m.get(i2);
        if (x7.d.i(localMedia.q())) {
            C1(localMedia, false, new p(i2));
        } else {
            B1(localMedia, false, new q(i2));
        }
    }

    public final void w1(int[] iArr) {
        int i2;
        int i3;
        ViewParams viewParamsD = f8.a.d(this.x ? this.t + 1 : this.t);
        if (viewParamsD == null || (i2 = iArr[0]) == 0 || (i3 = iArr[1]) == 0) {
            this.n.F(0, 0, 0, 0, iArr[0], iArr[1]);
            this.n.C(iArr[0], iArr[1], false);
        } else {
            this.n.F(viewParamsD.a, viewParamsD.b, viewParamsD.c, viewParamsD.d, i2, i3);
            this.n.B();
        }
    }

    public PicturePreviewAdapter x1() {
        return new PicturePreviewAdapter();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void y1() {
        c8.g gVar;
        if (!this.z || (gVar = PictureSelectionConfig.W0) == null) {
            return;
        }
        gVar.b(this.o.getCurrentItem());
        int currentItem = this.o.getCurrentItem();
        this.m.remove(currentItem);
        if (this.m.size() == 0) {
            D1();
            return;
        }
        this.r.setTitle(getString(R.string.ps_preview_image_num, new Object[]{Integer.valueOf(this.t + 1), Integer.valueOf(this.m.size())}));
        this.B = this.m.size();
        this.t = currentItem;
        if (this.o.getAdapter() != null) {
            this.o.setAdapter(null);
            this.o.setAdapter(this.p);
        }
        this.o.setCurrentItem(this.t, false);
    }

    public void z0(boolean z2) {
        if (PictureSelectionConfig.S0.c().U() && PictureSelectionConfig.S0.c().W()) {
            int i2 = 0;
            while (i2 < g8.a.l()) {
                LocalMedia localMedia = (LocalMedia) g8.a.n().get(i2);
                i2++;
                localMedia.j0(i2);
            }
        }
    }

    public final void z1() {
        this.r.getImageDelete().setVisibility(this.z ? 0 : 8);
        this.F.setVisibility(8);
        this.q.setVisibility(8);
        this.I.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064 */
    /* JADX WARN: Code duplicated, block: B:25:? */
    public final void B1(LocalMedia localMedia, boolean z2, c8.d<int[]> dVar) {
        int i2;
        int iH;
        boolean z3;
        if (l8.j.n(localMedia.B(), localMedia.o())) {
            i2 = this.C;
            iH = this.D;
        } else {
            int iB = localMedia.B();
            int iO = localMedia.o();
            if (z2 && ((iB <= 0 || iO <= 0 || iB > iO) && ((PictureCommonFragment) this).e.G0)) {
                this.o.setAlpha(0.0f);
                l8.j.g(getContext(), localMedia.d(), new r(localMedia, dVar));
                i2 = iB;
                iH = iO;
                z3 = false;
            } else {
                i2 = iB;
                iH = iO;
            }
            if (localMedia.E() && localMedia.i() > 0 && localMedia.h() > 0) {
                i2 = localMedia.i();
                iH = localMedia.h();
            }
            if (z3) {
                dVar.a(new int[]{i2, iH});
            }
        }
        z3 = true;
        if (localMedia.E()) {
            i2 = localMedia.i();
            iH = localMedia.h();
        }
        if (z3) {
            dVar.a(new int[]{i2, iH});
        }
    }

    public final void D1() {
        if (!l8.a.c(getActivity())) {
            if (((PictureCommonFragment) this).e.K) {
                F1();
            }
            f0();
        }
    }

    public final void E1(List<LocalMedia> list, boolean z2) {
        if (l8.a.c(getActivity())) {
            return;
        }
        this.s = z2;
        if (z2) {
            if (list.size() > 0) {
                int size = this.m.size();
                this.m.addAll(list);
                this.p.notifyItemRangeChanged(size, this.m.size());
                return;
            }
            O1();
        }
    }

    public final void G1() {
        float f2 = 1.0f;
        if (M1()) {
            if (!this.v) {
                f2 = 0.0f;
            }
            this.n.setBackgroundAlpha(f2);
            for (int i2 = 0; i2 < this.N.size(); i2++) {
                if (!(this.N.get(i2) instanceof TitleBar)) {
                    this.N.get(i2).setAlpha(f2);
                }
            }
            return;
        }
        this.n.setBackgroundAlpha(1.0f);
    }

    public final void L1(ArrayList<LocalMedia> arrayList) {
        boolean z2;
        PicturePreviewAdapter picturePreviewAdapterX1 = x1();
        this.p = picturePreviewAdapterX1;
        picturePreviewAdapterX1.k(arrayList);
        this.p.l(new b0(this, null));
        this.o.setOrientation(0);
        this.o.setAdapter(this.p);
        g8.a.g();
        if (arrayList.size() != 0 && this.t <= arrayList.size()) {
            LocalMedia localMedia = arrayList.get(this.t);
            PreviewBottomNavBar previewBottomNavBar = this.q;
            if (!x7.d.i(localMedia.q()) && !x7.d.d(localMedia.q())) {
                z2 = false;
            } else {
                z2 = true;
            }
            previewBottomNavBar.i(z2);
            this.F.setSelected(g8.a.n().contains(arrayList.get(this.o.getCurrentItem())));
            this.o.registerOnPageChangeCallback(this.O);
            this.o.setPageTransformer(new MarginPageTransformer(l8.e.a(getContext(), 3.0f)));
            this.o.setCurrentItem(this.t, false);
            z0(false);
            S1(arrayList.get(this.t));
            l2(localMedia);
            return;
        }
        j0();
    }

    public int N() {
        int iA = x7.b.a(getContext(), 2);
        if (iA != 0) {
            return iA;
        }
        return R.layout.ps_fragment_preview;
    }

    public boolean N1(LocalMedia localMedia) {
        return g8.a.n().contains(localMedia);
    }

    public final void V1() {
        if (!l8.a.c(getActivity())) {
            if (this.y) {
                if (((PictureCommonFragment) this).e.L) {
                    this.n.t();
                    return;
                } else {
                    f0();
                    return;
                }
            }
            if (this.u) {
                X();
            } else if (((PictureCommonFragment) this).e.L) {
                this.n.t();
            } else {
                X();
            }
        }
    }

    public void f2() {
        if (M1()) {
            this.n.setOnMojitoViewCallback(new k());
        }
    }

    public void j0() {
        V1();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (M1()) {
            int size = this.m.size();
            int i2 = this.t;
            if (size > i2) {
                LocalMedia localMedia = this.m.get(i2);
                if (x7.d.i(localMedia.q())) {
                    C1(localMedia, false, new t());
                } else {
                    B1(localMedia, false, new u());
                }
            }
        }
    }

    @Nullable
    public Animation onCreateAnimation(int i2, boolean z2, int i3) {
        int i4;
        if (M1()) {
            return null;
        }
        PictureWindowAnimationStyle pictureWindowAnimationStyleE = PictureSelectionConfig.S0.e();
        if (pictureWindowAnimationStyleE.c != 0 && pictureWindowAnimationStyleE.d != 0) {
            FragmentActivity activity = getActivity();
            if (z2) {
                i4 = pictureWindowAnimationStyleE.c;
            } else {
                i4 = pictureWindowAnimationStyleE.d;
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, i4);
            if (z2) {
                d0();
            } else {
                e0();
            }
            return animationLoadAnimation;
        }
        return super.onCreateAnimation(i2, z2, i3);
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("com.luck.picture.lib.current_page", ((PictureCommonFragment) this).c);
        bundle.putLong("com.luck.picture.lib.current_bucketId", this.E);
        bundle.putInt("com.luck.picture.lib.current_preview_position", this.t);
        bundle.putInt("com.luck.picture.lib.current_album_total", this.B);
        bundle.putBoolean("com.luck.picture.lib.external_preview", this.y);
        bundle.putBoolean("com.luck.picture.lib.external_preview_display_delete", this.z);
        bundle.putBoolean("com.luck.picture.lib.display_camera", this.x);
        bundle.putBoolean("com.luck.picture.lib.bottom_preview", this.u);
        bundle.putString("com.luck.picture.lib.current_album_name", this.w);
        g8.a.d(this.m);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        boolean z2;
        super.onViewCreated(view, bundle);
        c2(bundle);
        if (bundle != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v = z2;
        this.C = l8.e.e(getContext());
        this.D = l8.e.g(getContext());
        this.r = (PreviewTitleBar) view.findViewById(R.id.title_bar);
        this.F = (TextView) view.findViewById(R.id.ps_tv_selected);
        this.G = (TextView) view.findViewById(R.id.ps_tv_selected_word);
        this.H = view.findViewById(R.id.select_click_area);
        this.I = (CompleteSelectView) view.findViewById(R.id.ps_complete_select);
        this.n = (MagicalView) view.findViewById(R.id.magical);
        this.o = new ViewPager2(getContext());
        this.q = (PreviewBottomNavBar) view.findViewById(R.id.bottom_nar_bar);
        this.n.setMagicalContent(this.o);
        g2();
        f2();
        u1(this.r, this.F, this.G, this.H, this.I, this.q);
        T1();
        K1();
        L1(this.m);
        if (this.y) {
            z1();
        } else {
            H1();
            J1((ViewGroup) view);
            I1();
        }
        G1();
    }
}
