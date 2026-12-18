package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import sc.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class UCropFragment extends Fragment {
    public com.yalantis.ucrop.b a;
    public boolean b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @ColorInt
    public int f101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f102e;
    public boolean f;
    public Transition g;
    public UCropView h;
    public GestureCropImageView i;
    public OverlayView j;
    public ViewGroup k;
    public ViewGroup l;
    public ViewGroup m;
    public ViewGroup n;
    public ViewGroup o;
    public ViewGroup p;
    public TextView r;
    public TextView s;
    public View t;
    public static final Bitmap.CompressFormat z = Bitmap.CompressFormat.JPEG;
    public static final String A = UCropFragment.class.getSimpleName();
    public final List<ViewGroup> q = new ArrayList();
    public Bitmap.CompressFormat u = z;
    public int v = 90;
    public int[] w = {1, 2, 3};
    public final TransformImageView.c x = new a();
    public final View.OnClickListener y = new g();

    public class a implements TransformImageView.c {
        public a() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.c
        public void a() {
            UCropFragment.this.h.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.t.setClickable(false);
            UCropFragment.this.a.loadingProgress(false);
            if (UCropFragment.this.getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
                String strF = j.f(UCropFragment.this.getContext(), (Uri) UCropFragment.this.getArguments().getParcelable("com.yalantis.ucrop.InputUri"));
                if (j.m(strF) || j.t(strF)) {
                    UCropFragment.this.t.setClickable(true);
                }
            }
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.c
        public void b(@NonNull Exception exc) {
            UCropFragment.this.a.onCropFinish(UCropFragment.this.q(exc));
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.c
        public void c(float f) {
            UCropFragment.this.C(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.c
        public void d(float f) {
            UCropFragment.this.y(f);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.i.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).b(view.isSelected()));
            UCropFragment.this.i.y();
            if (view.isSelected()) {
                return;
            }
            for (ViewGroup viewGroup : UCropFragment.this.q) {
                viewGroup.setSelected(viewGroup == view);
            }
        }
    }

    public class c implements HorizontalProgressWheelView.a {
        public c() {
        }

        public void a() {
            UCropFragment.this.i.y();
        }

        public void b() {
            UCropFragment.this.i.s();
        }

        public void c(float f, float f2) {
            UCropFragment.this.i.w(f / 42.0f);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.v();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.w(90);
        }
    }

    public class f implements HorizontalProgressWheelView.a {
        public void c(float f, float f2) {
            if (f > 0.0f) {
                UCropFragment.this.i.B(UCropFragment.this.i.getCurrentScale() + (f * ((UCropFragment.this.i.getMaxScale() - UCropFragment.this.i.getMinScale()) / 15000.0f)));
            } else {
                UCropFragment.this.i.D(UCropFragment.this.i.getCurrentScale() + (f * ((UCropFragment.this.i.getMaxScale() - UCropFragment.this.i.getMinScale()) / 15000.0f)));
            }
        }

        public f() {
        }

        public void a() {
            UCropFragment.this.i.y();
        }

        public void b() {
            UCropFragment.this.i.s();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.E(view.getId());
            }
        }
    }

    public class h implements oc.a {
        public h() {
        }

        @Override // oc.a
        public void a(@NonNull Uri uri, int i, int i2, int i3, int i5) {
            com.yalantis.ucrop.b bVar = UCropFragment.this.a;
            UCropFragment uCropFragment = UCropFragment.this;
            bVar.onCropFinish(uCropFragment.r(uri, uCropFragment.i.getTargetAspectRatio(), i, i2, i3, i5));
            UCropFragment.this.a.loadingProgress(false);
        }

        @Override // oc.a
        public void b(@NonNull Throwable th) {
            UCropFragment.this.a.onCropFinish(UCropFragment.this.q(th));
        }
    }

    public static class i {
        public int a;
        public Intent b;

        public i(int i, Intent intent) {
            this.a = i;
            this.b = intent;
        }
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    public static UCropFragment t(Bundle bundle) {
        UCropFragment uCropFragment = new UCropFragment();
        uCropFragment.setArguments(bundle);
        return uCropFragment;
    }

    public final void A(@NonNull Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) bundle.getParcelable("com.yalantis.ucrop.OutputUri");
        u(bundle);
        if (uri == null || uri2 == null) {
            this.a.onCropFinish(q(new NullPointerException(getString(R.string.ucrop_error_input_data_is_absent))));
            return;
        }
        try {
            this.i.k(uri, j.u(getContext(), bundle.getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false), uri, uri2), this.b);
        } catch (Exception e2) {
            this.a.onCropFinish(q(e2));
        }
    }

    public final void B() {
        if (!this.f) {
            x(0);
        } else if (this.k.getVisibility() == 0) {
            E(R.id.state_aspect_ratio);
        } else {
            E(R.id.state_scale);
        }
    }

    public final void C(float f2) {
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f2 * 100.0f))));
        }
    }

    public final void D(int i2) {
        TextView textView = this.s;
        if (textView != null) {
            textView.setTextColor(i2);
        }
    }

    public final void E(@IdRes int i2) {
        if (this.f) {
            ViewGroup viewGroup = this.k;
            int i3 = R.id.state_aspect_ratio;
            viewGroup.setSelected(i2 == i3);
            ViewGroup viewGroup2 = this.l;
            int i5 = R.id.state_rotate;
            viewGroup2.setSelected(i2 == i5);
            ViewGroup viewGroup3 = this.m;
            int i6 = R.id.state_scale;
            viewGroup3.setSelected(i2 == i6);
            this.n.setVisibility(i2 == i3 ? 0 : 8);
            this.o.setVisibility(i2 == i5 ? 0 : 8);
            this.p.setVisibility(i2 == i6 ? 0 : 8);
            n(i2);
            if (i2 == i6) {
                x(0);
            } else if (i2 == i5) {
                x(1);
            } else {
                x(2);
            }
        }
    }

    public final void F(@NonNull Bundle bundle, View view) {
        int i2 = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList<AspectRatio> parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            i2 = 2;
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayList.add(new AspectRatio(getString(R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayList.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        for (AspectRatio aspectRatio : parcelableArrayList) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R$layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.c);
            aspectRatioTextView.setAspectRatio(aspectRatio);
            linearLayout.addView(frameLayout);
            this.q.add(frameLayout);
        }
        this.q.get(i2).setSelected(true);
        Iterator<ViewGroup> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().setOnClickListener(new b());
        }
    }

    public final void G(View view) {
        this.r = (TextView) view.findViewById(R.id.text_view_rotate);
        int i2 = R.id.rotate_scroll_wheel;
        ((HorizontalProgressWheelView) view.findViewById(i2)).setScrollingListener(new c());
        ((HorizontalProgressWheelView) view.findViewById(i2)).setMiddleLineColor(this.c);
        view.findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new d());
        view.findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new e());
        z(this.c);
    }

    public final void H(View view) {
        this.s = (TextView) view.findViewById(R.id.text_view_scale);
        int i2 = R.id.scale_scroll_wheel;
        ((HorizontalProgressWheelView) view.findViewById(i2)).setScrollingListener(new f());
        ((HorizontalProgressWheelView) view.findViewById(i2)).setMiddleLineColor(this.c);
        D(this.c);
    }

    public final void I(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.image_view_state_scale);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new sc.i(imageView.getDrawable(), this.c));
        imageView2.setImageDrawable(new sc.i(imageView2.getDrawable(), this.c));
        imageView3.setImageDrawable(new sc.i(imageView3.getDrawable(), this.c));
    }

    public final void m(View view) {
        if (this.t == null) {
            this.t = new View(getContext());
            this.t.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.t.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(R.id.ucrop_photobox)).addView(this.t);
    }

    public void o() {
        this.t.setClickable(true);
        this.a.loadingProgress(true);
        this.i.t(this.u, this.v, new h());
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.ucrop_fragment_photobox, viewGroup, false);
        Bundle arguments = getArguments();
        J(viewInflate, arguments);
        A(arguments);
        B();
        m(viewInflate);
        return viewInflate;
    }

    public i q(Throwable th) {
        return new i(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    public final void s(View view) {
        UCropView uCropView = (UCropView) view.findViewById(R.id.ucrop);
        this.h = uCropView;
        this.i = uCropView.getCropImageView();
        this.j = this.h.getOverlayView();
        this.i.setTransformImageListener(this.x);
        ((ImageView) view.findViewById(R.id.image_view_logo)).setColorFilter(this.f102e, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(R.id.ucrop_frame).setBackgroundColor(this.f101d);
    }

    public final void u(@NonNull Bundle bundle) {
        String string = bundle.getString("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat compressFormatValueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (compressFormatValueOf == null) {
            compressFormatValueOf = z;
        }
        this.u = compressFormatValueOf;
        this.v = bundle.getInt("com.yalantis.ucrop.CompressionQuality", 90);
        this.b = bundle.getBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
        int[] intArray = bundle.getIntArray("com.yalantis.ucrop.AllowedGestures");
        if (intArray != null && intArray.length == 3) {
            this.w = intArray;
        }
        this.i.setMaxBitmapSize(bundle.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.i.setMaxScaleMultiplier(bundle.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.i.setImageToWrapCropBoundsAnimDuration(bundle.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.j.setFreestyleCropEnabled(bundle.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
        this.j.setDragSmoothToCenter(bundle.getBoolean("com.yalantis.ucrop.DragSmoothToCenter", false));
        OverlayView overlayView = this.j;
        Resources resources = getResources();
        int i2 = R.color.ucrop_color_default_dimmed;
        overlayView.setDimmedColor(bundle.getInt("com.yalantis.ucrop.DimmedLayerColor", resources.getColor(i2)));
        this.j.setCircleStrokeColor(bundle.getInt("com.yalantis.ucrop.CircleStrokeColor", getResources().getColor(i2)));
        this.j.setCircleDimmedLayer(bundle.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.j.setShowCropFrame(bundle.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
        this.j.setCropFrameColor(bundle.getInt("com.yalantis.ucrop.CropFrameColor", getResources().getColor(R.color.ucrop_color_default_crop_frame)));
        this.j.setCropFrameStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.j.setShowCropGrid(bundle.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
        this.j.setCropGridRowCount(bundle.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
        this.j.setCropGridColumnCount(bundle.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.j.setCropGridColor(bundle.getInt("com.yalantis.ucrop.CropGridColor", getResources().getColor(R.color.ucrop_color_default_crop_grid)));
        OverlayView overlayView2 = this.j;
        Resources resources2 = getResources();
        int i3 = R.dimen.ucrop_default_crop_grid_stoke_width;
        overlayView2.setCropGridStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropGridStrokeWidth", resources2.getDimensionPixelSize(i3)));
        this.j.setDimmedStrokeWidth(bundle.getInt("com.yalantis.ucrop.CircleStrokeWidth", getResources().getDimensionPixelSize(i3)));
        float f2 = bundle.getFloat("com.yalantis.ucrop.AspectRatioX", -1.0f);
        float f3 = bundle.getFloat("com.yalantis.ucrop.AspectRatioY", -1.0f);
        int i5 = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (f2 >= 0.0f && f3 >= 0.0f) {
            ViewGroup viewGroup = this.k;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            float f4 = f2 / f3;
            this.i.setTargetAspectRatio(Float.isNaN(f4) ? 0.0f : f4);
        } else if (parcelableArrayList == null || i5 >= parcelableArrayList.size()) {
            this.i.setTargetAspectRatio(0.0f);
        } else {
            float fB = ((AspectRatio) parcelableArrayList.get(i5)).b() / ((AspectRatio) parcelableArrayList.get(i5)).c();
            this.i.setTargetAspectRatio(Float.isNaN(fB) ? 0.0f : fB);
        }
        int i6 = bundle.getInt("com.yalantis.ucrop.MaxSizeX", 0);
        int i7 = bundle.getInt("com.yalantis.ucrop.MaxSizeY", 0);
        if (i6 <= 0 || i7 <= 0) {
            return;
        }
        this.i.setMaxResultImageSizeX(i6);
        this.i.setMaxResultImageSizeY(i7);
    }

    public final void v() {
        GestureCropImageView gestureCropImageView = this.i;
        gestureCropImageView.w(-gestureCropImageView.getCurrentAngle());
        this.i.y();
    }

    public final void w(int i2) {
        this.i.w(i2);
        this.i.y();
    }

    public final void x(int i2) {
        GestureCropImageView gestureCropImageView = this.i;
        int i3 = this.w[i2];
        gestureCropImageView.setScaleEnabled(i3 == 3 || i3 == 1);
        GestureCropImageView gestureCropImageView2 = this.i;
        int i5 = this.w[i2];
        gestureCropImageView2.setRotateEnabled(i5 == 3 || i5 == 2);
        this.i.setGestureEnabled(getArguments().getBoolean("com.yalantis.ucrop.isDragImages", true));
    }

    public final void y(float f2) {
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f2)));
        }
    }

    public final void z(int i2) {
        TextView textView = this.r;
        if (textView != null) {
            textView.setTextColor(i2);
        }
    }

    public void J(View view, Bundle bundle) {
        this.c = bundle.getInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", ContextCompat.getColor(getContext(), R.color.ucrop_color_active_controls_color));
        this.f102e = bundle.getInt("com.yalantis.ucrop.UcropLogoColor", ContextCompat.getColor(getContext(), R.color.ucrop_color_default_logo));
        this.f = !bundle.getBoolean("com.yalantis.ucrop.HideBottomControls", false);
        this.f101d = bundle.getInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", ContextCompat.getColor(getContext(), R.color.ucrop_color_crop_background));
        s(view);
        this.a.loadingProgress(true);
        if (this.f) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.controls_wrapper);
            viewGroup.setVisibility(0);
            LayoutInflater.from(getContext()).inflate(R$layout.ucrop_controls, viewGroup, true);
            AutoTransition autoTransition = new AutoTransition();
            this.g = autoTransition;
            autoTransition.setDuration(50L);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.state_aspect_ratio);
            this.k = viewGroup2;
            viewGroup2.setOnClickListener(this.y);
            ViewGroup viewGroup3 = (ViewGroup) view.findViewById(R.id.state_rotate);
            this.l = viewGroup3;
            viewGroup3.setOnClickListener(this.y);
            ViewGroup viewGroup4 = (ViewGroup) view.findViewById(R.id.state_scale);
            this.m = viewGroup4;
            viewGroup4.setOnClickListener(this.y);
            this.n = (ViewGroup) view.findViewById(R.id.layout_aspect_ratio);
            this.o = (ViewGroup) view.findViewById(R.id.layout_rotate_wheel);
            this.p = (ViewGroup) view.findViewById(R.id.layout_scale_wheel);
            F(bundle, view);
            G(view);
            H(view);
            I(view);
            return;
        }
        int i2 = R.id.ucrop_frame;
        ((RelativeLayout.LayoutParams) view.findViewById(i2).getLayoutParams()).bottomMargin = 0;
        view.findViewById(i2).requestLayout();
    }

    public final void n(int i2) {
        int i3;
        int i5;
        if (getView() != null) {
            TransitionManager.beginDelayedTransition((ViewGroup) getView().findViewById(R.id.ucrop_photobox), this.g);
        }
        View viewFindViewById = this.m.findViewById(R.id.text_view_scale);
        int i6 = 0;
        if (i2 == R.id.state_scale) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        viewFindViewById.setVisibility(i3);
        View viewFindViewById2 = this.k.findViewById(R.id.text_view_crop);
        if (i2 == R.id.state_aspect_ratio) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        viewFindViewById2.setVisibility(i5);
        View viewFindViewById3 = this.l.findViewById(R.id.text_view_rotate);
        if (i2 != R.id.state_rotate) {
            i6 = 8;
        }
        viewFindViewById3.setVisibility(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() instanceof com.yalantis.ucrop.b) {
            this.a = (com.yalantis.ucrop.b) getParentFragment();
        } else {
            if (context instanceof com.yalantis.ucrop.b) {
                this.a = (com.yalantis.ucrop.b) context;
                return;
            }
            throw new IllegalArgumentException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    public void p() {
        A(getArguments());
        this.h.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
        boolean z2 = false;
        this.a.loadingProgress(false);
        if (getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
            String strF = j.f(getContext(), (Uri) getArguments().getParcelable("com.yalantis.ucrop.InputUri"));
            if (j.m(strF) || j.t(strF)) {
                z2 = true;
            }
        }
        this.t.setClickable(z2);
    }

    public i r(Uri uri, float f2, int i2, int i3, int i5, int i6) {
        return new i(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f2).putExtra("com.yalantis.ucrop.ImageWidth", i5).putExtra("com.yalantis.ucrop.ImageHeight", i6).putExtra("com.yalantis.ucrop.OffsetX", i2).putExtra("com.yalantis.ucrop.OffsetY", i3).putExtra("com.yalantis.ucrop.CropInputOriginal", j.e((Uri) getArguments().getParcelable("com.yalantis.ucrop.InputUri"))));
    }
}
