package com.mgs.carparking.ui.mine.collection;

import ak.n;
import ak.o;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.basecommon.ui.BarActivity;
import com.mgs.carparking.netbean.VideoCollectionBeanEntry;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class CollectionActivity extends BarActivity implements w9.b {
    public w9.a h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CollectionListAdapter f16i;
    public RecyclerView j;
    public ImageView k;
    public ConstraintLayout l;
    public TextView m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CollectionActivity.this.h != null) {
                CollectionActivity.this.h.c();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CollectionActivity.this.h != null) {
                CollectionActivity.this.h.delete();
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CollectionActivity.this.h != null) {
                CollectionActivity.this.h.a();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CollectionActivity.this.finish();
        }
    }

    public static void safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(ComponentActivity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public void showToast(String str) {
    }

    @Override // w9.b
    public void delete() {
        w9.a aVar = this.h;
        if (aVar != null) {
            aVar.a();
        }
        refresh(-1);
    }

    @Override // w9.b
    public void refresh(int i2) {
        CollectionListAdapter collectionListAdapter = this.f16i;
        if (collectionListAdapter != null) {
            if (i2 == -1) {
                collectionListAdapter.notifyDataSetChanged();
            } else {
                collectionListAdapter.notifyItemChanged(i2);
            }
        }
    }

    @Override // w9.b
    public void setEdits(int i2) {
        this.l.setVisibility(this.h.b() ? 0 : 8);
        this.k.setImageDrawable(ContextCompat.getDrawable(getApplication(), i2));
        refresh(-1);
    }

    @Override // w9.b
    public void showData(List<VideoCollectionBeanEntry> list) {
        CollectionListAdapter collectionListAdapter = this.f16i;
        if (collectionListAdapter != null) {
            collectionListAdapter.d(this.h);
            this.f16i.c(list);
            refresh(-1);
        }
    }

    public final void j() {
        this.m = (TextView) findViewById(R.id.tv_add);
        this.l = (ConstraintLayout) findViewById(R.id.cl_bottom);
        this.m.setOnClickListener(new a());
        ((TextView) findViewById(R.id.tv_delete)).setOnClickListener(new b());
        ImageView imageView = (ImageView) findViewById(R.id.collectionRightImage);
        this.k = imageView;
        imageView.setOnClickListener(new c());
        ((ImageView) findViewById(R.id.collectionLeftImage)).setOnClickListener(new d());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerview);
        this.j = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        if (this.f16i == null) {
            this.f16i = new CollectionListAdapter();
        }
        this.j.setItemAnimator(null);
        this.j.setAdapter(this.f16i);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_collection, false);
        n.a(this);
        j();
        if (this.h == null) {
            this.h = new w9.c(this);
        }
        this.h.e();
    }

    @Override // w9.b
    public void video(String str) {
        if (!o.c(str)) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", Integer.parseInt(str));
            Intent intent = new Intent(this, (Class<?>) VideoPlayDetailActivity.class);
            intent.putExtras(bundle);
            safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(this, intent, 1);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }
    }

    @Override // w9.b
    public void whole(String str) {
        if (!o.c(str)) {
            this.m.setText(str);
        }
    }
}
