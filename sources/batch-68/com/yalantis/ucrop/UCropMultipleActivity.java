package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yalantis.ucrop.decoration.GridSpacingItemDecoration;
import com.yalantis.ucrop.model.AspectRatio;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import sc.c;
import sc.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class UCropMultipleActivity extends AppCompatActivity implements b {
    public String a;
    public int b;
    public int c;
    public int d;

    @DrawableRes
    public int e;

    @DrawableRes
    public int f;
    public int g;
    public boolean h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public UCropFragment f32j;
    public int k;
    public ArrayList<String> l;
    public ArrayList<String> m;
    public String o;
    public UCropGalleryAdapter p;
    public boolean q;
    public boolean r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList<AspectRatio> f33s;
    public final List<UCropFragment> i = new ArrayList();
    public final LinkedHashMap<String, JSONObject> n = new LinkedHashMap<>();
    public final HashSet<String> t = new HashSet<>();

    public class a implements UCropGalleryAdapter.b {
        public a() {
        }

        public void a(int i, View view) {
            if (UCropMultipleActivity.this.r) {
                return;
            }
            if (UCropMultipleActivity.this.t.contains(UCropMultipleActivity.this.p((String) UCropMultipleActivity.this.l.get(i)))) {
                Toast.makeText(UCropMultipleActivity.this.getApplicationContext(), UCropMultipleActivity.this.getString(R.string.ucrop_not_crop), 0).show();
                return;
            }
            if (UCropMultipleActivity.this.p.d() == i) {
                return;
            }
            UCropMultipleActivity.this.p.notifyItemChanged(UCropMultipleActivity.this.p.d());
            UCropMultipleActivity.this.p.g(i);
            UCropMultipleActivity.this.p.notifyItemChanged(i);
            UCropMultipleActivity.this.A((UCropFragment) UCropMultipleActivity.this.i.get(i), i);
        }
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    public void loadingProgress(boolean z) {
        this.h = z;
        supportInvalidateOptionsMenu();
    }

    public void onCropFinish(UCropFragment.i iVar) {
        int i = iVar.a;
        if (i != -1) {
            if (i != 96) {
                return;
            }
            r(iVar.b);
            return;
        }
        int size = this.k + this.m.size();
        boolean z = true;
        int size2 = (this.m.size() + this.l.size()) - 1;
        u(iVar.b);
        if (size == size2) {
            v();
            return;
        }
        int i3 = this.k + 1;
        String strP = p(this.l.get(i3));
        while (true) {
            if (!this.t.contains(strP)) {
                z = false;
                break;
            } else {
                if (i3 == size2) {
                    break;
                }
                i3++;
                strP = p(this.l.get(i3));
            }
        }
        if (z) {
            v();
            return;
        }
        A(this.i.get(i3), i3);
        UCropGalleryAdapter uCropGalleryAdapter = this.p;
        uCropGalleryAdapter.notifyItemChanged(uCropGalleryAdapter.d());
        this.p.g(i3);
        UCropGalleryAdapter uCropGalleryAdapter2 = this.p;
        uCropGalleryAdapter2.notifyItemChanged(uCropGalleryAdapter2.d());
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R.id.menu_crop).setVisible(!this.h);
        menu.findItem(R.id.menu_loader).setVisible(this.h);
        return super.onPrepareOptionsMenu(menu);
    }

    public final void u(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CropInputOriginal");
            JSONObject jSONObject = this.n.get(stringExtra);
            Uri uriC = com.yalantis.ucrop.a.c(intent);
            jSONObject.put("outPutPath", uriC != null ? uriC.getPath() : "");
            jSONObject.put("imageWidth", com.yalantis.ucrop.a.h(intent));
            jSONObject.put("imageHeight", com.yalantis.ucrop.a.e(intent));
            jSONObject.put("offsetX", com.yalantis.ucrop.a.f(intent));
            jSONObject.put("offsetY", com.yalantis.ucrop.a.g(intent));
            jSONObject.put("aspectRatio", com.yalantis.ucrop.a.d(intent));
            this.n.put(stringExtra, jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void v() {
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<String, JSONObject>> it = this.n.entrySet().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getValue());
        }
        Intent intent = new Intent();
        intent.putExtra("output", jSONArray.toString());
        setResult(-1, intent);
        finish();
    }

    public final void w() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_gallery);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new GridSpacingItemDecoration(Integer.MAX_VALUE, c.a(this, 6.0f), true));
        }
        recyclerView.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(this, R.anim.ucrop_layout_animation_fall_down));
        recyclerView.setBackgroundResource(getIntent().getIntExtra("com.yalantis.ucrop.GalleryBarBackground", R.drawable.ucrop_gallery_bg));
        UCropGalleryAdapter uCropGalleryAdapter = new UCropGalleryAdapter(this.l);
        this.p = uCropGalleryAdapter;
        uCropGalleryAdapter.h(new a());
        recyclerView.setAdapter(this.p);
    }

    public final void y() {
        x(this.d);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setBackgroundColor(this.c);
        toolbar.setTitleTextColor(this.g);
        TextView textView = (TextView) toolbar.findViewById(R.id.toolbar_title);
        textView.setTextColor(this.g);
        textView.setText(this.a);
        textView.setTextSize(this.b);
        Drawable drawableMutate = AppCompatResources.getDrawable(this, this.e).mutate();
        drawableMutate.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.g, BlendModeCompat.SRC_ATOP));
        toolbar.setNavigationIcon(drawableMutate);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
    }

    public final void A(UCropFragment uCropFragment, int i) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (!uCropFragment.isAdded()) {
            UCropFragment uCropFragment2 = this.f32j;
            if (uCropFragment2 != null) {
                fragmentTransactionBeginTransaction.hide(uCropFragment2);
            }
            fragmentTransactionBeginTransaction.add(R.id.fragment_container, uCropFragment, UCropFragment.A + "-" + i);
        } else {
            fragmentTransactionBeginTransaction.hide(this.f32j).show(uCropFragment);
            uCropFragment.p();
        }
        this.k = i;
        this.f32j = uCropFragment;
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final int o() {
        ArrayList<String> stringArrayList = getIntent().getExtras().getStringArrayList("com.yalantis.ucrop.SkipCropMimeType");
        if (stringArrayList == null || stringArrayList.size() <= 0) {
            return 0;
        }
        this.t.addAll(stringArrayList);
        int i = -1;
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            i++;
            if (!this.t.contains(p(this.l.get(i3)))) {
                break;
            }
        }
        if (i == -1 || i > this.i.size()) {
            return 0;
        }
        return i;
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        s();
        setContentView(R.layout.ucrop_activity_multiple);
        z(getIntent());
        t();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.ucrop_menu_activity, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_loader);
        Drawable icon = menuItemFindItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.g, BlendModeCompat.SRC_ATOP));
                menuItemFindItem.setIcon(icon);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            ((Animatable) menuItemFindItem.getIcon()).start();
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.menu_crop);
        Drawable drawable = ContextCompat.getDrawable(this, this.f);
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.g, BlendModeCompat.SRC_ATOP));
            menuItemFindItem2.setIcon(drawable);
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        nc.b.a();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_crop) {
            UCropFragment uCropFragment = this.f32j;
            if (uCropFragment != null && uCropFragment.isAdded()) {
                this.f32j.o();
            }
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final String p(String str) {
        if (j.j(str)) {
            return j.f(this, Uri.parse(str));
        }
        return j.f(this, Uri.fromFile(new File(str)));
    }

    public final String q() {
        File file;
        String stringExtra = getIntent().getStringExtra("com.yalantis.ucrop.CropOutputDir");
        if (stringExtra != null && !"".equals(stringExtra)) {
            file = new File(stringExtra);
        } else {
            file = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath(), "Sandbox");
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator;
    }

    public final void r(@NonNull Intent intent) {
        Throwable thA = com.yalantis.ucrop.a.a(intent);
        if (thA != null) {
            Toast.makeText(this, thA.getMessage(), 1).show();
        } else {
            Toast.makeText(this, "Unexpected error", 0).show();
        }
    }

    public final void s() {
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("com.yalantis.ucrop.isDarkStatusBarBlack", false);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R.color.ucrop_color_statusbar));
        this.d = intExtra;
        qc.a.a(this, intExtra, intExtra, booleanExtra);
    }

    public final void t() {
        String strG;
        Uri uriFromFile;
        String str;
        AspectRatio aspectRatio;
        float fB;
        this.r = getIntent().getBooleanExtra("com.yalantis.ucrop.ForbidSkipCrop", false);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("com.yalantis.ucrop.CropTotalDataSource");
        if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
            this.l = new ArrayList<>();
            this.m = new ArrayList<>();
            for (int i = 0; i < stringArrayListExtra.size(); i++) {
                String str2 = stringArrayListExtra.get(i);
                this.n.put(str2, new JSONObject());
                if (j.j(str2)) {
                    strG = j.g(this, Uri.parse(str2));
                } else {
                    strG = str2;
                }
                String strP = p(str2);
                if (!j.s(strG) && !j.q(strP) && !j.o(strP)) {
                    this.l.add(str2);
                    Bundle extras = getIntent().getExtras();
                    if (!j.j(str2) && !j.p(str2)) {
                        uriFromFile = Uri.fromFile(new File(str2));
                    } else {
                        uriFromFile = Uri.parse(str2);
                    }
                    String strI = j.i(this, this.q, uriFromFile);
                    if (TextUtils.isEmpty(this.o)) {
                        str = j.c("CROP_") + strI;
                    } else {
                        str = j.b() + "_" + this.o;
                    }
                    Uri uriFromFile2 = Uri.fromFile(new File(q(), str));
                    extras.putParcelable("com.yalantis.ucrop.InputUri", uriFromFile);
                    extras.putParcelable("com.yalantis.ucrop.OutputUri", uriFromFile2);
                    ArrayList<AspectRatio> arrayList = this.f33s;
                    if (arrayList != null && arrayList.size() > i) {
                        aspectRatio = this.f33s.get(i);
                    } else {
                        aspectRatio = null;
                    }
                    float fC = -1.0f;
                    if (aspectRatio != null) {
                        fB = aspectRatio.b();
                    } else {
                        fB = -1.0f;
                    }
                    extras.putFloat("com.yalantis.ucrop.AspectRatioX", fB);
                    if (aspectRatio != null) {
                        fC = aspectRatio.c();
                    }
                    extras.putFloat("com.yalantis.ucrop.AspectRatioY", fC);
                    this.i.add(UCropFragment.t(extras));
                } else {
                    this.m.add(str2);
                }
            }
            if (this.l.size() != 0) {
                w();
                A(this.i.get(o()), o());
                this.p.g(o());
                return;
            }
            throw new IllegalArgumentException("No clipping data sources are available");
        }
        throw new IllegalArgumentException("Missing required parameters, count cannot be less than 1");
    }

    @TargetApi(21)
    public final void x(@ColorInt int i) {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    public final void z(@NonNull Intent intent) {
        this.f33s = getIntent().getParcelableArrayListExtra("com.yalantis.ucrop.MultipleAspectRatio");
        this.q = intent.getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false);
        this.o = intent.getStringExtra("com.yalantis.ucrop.CropOutputFileName");
        this.d = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R.color.ucrop_color_statusbar));
        this.c = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", ContextCompat.getColor(this, R.color.ucrop_color_toolbar));
        this.g = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", ContextCompat.getColor(this, R.color.ucrop_color_toolbar_widget));
        this.e = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", R.drawable.ucrop_ic_cross);
        this.f = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", R.drawable.ucrop_ic_done);
        this.a = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.b = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarTitleTextSize", 18);
        String string = this.a;
        if (string == null) {
            string = getResources().getString(R.string.ucrop_label_edit_photo);
        }
        this.a = string;
        y();
    }
}
