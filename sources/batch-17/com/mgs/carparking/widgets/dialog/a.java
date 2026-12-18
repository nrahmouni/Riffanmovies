package com.mgs.carparking.widgets.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.widgets.dialog.cling.DeviceAdapter;
import da.v;
import x.o;

/* JADX INFO: compiled from: ClingDeviceHorizalPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends PopupWindow implements View.OnClickListener {
    public Context a;
    public VideoPlayDetailActivity b;
    public DeviceAdapter c;
    public RecyclerView d;
    public TextView e;
    public LinearLayout f;
    public LinearLayout g;
    public ImageView h;
    public ClingDeviceDialog.b i;
    public r8.a j;
    public x.l k;
    public ql.a<?, ?, ?> l;

    /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClingDeviceHorizalPop.java */
    public class C0031a implements DeviceAdapter.a {

        /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClingDeviceHorizalPop.java */
        public class C0032a implements o {
            public C0032a() {
            }

            @Override // x.o
            public void a(@NonNull dm.b<?> bVar) {
                Log.e("DLNACastManager", "onEventChanged");
            }

            @Override // x.o
            public void b(@NonNull ql.a<?, ?, ?> aVar) {
                Log.e("DLNACastManager", "onDisconnected");
                a.this.f();
            }

            @Override // x.o
            public void c(@NonNull ql.a<?, ?, ?> aVar) {
                Log.e("DLNACastManager", "onConnected");
                a aVar2 = a.this;
                ClingDeviceDialog.b bVar = aVar2.i;
                if (bVar != null) {
                    bVar.a(aVar2.k, aVar);
                }
            }
        }

        public C0031a() {
        }

        public void a() {
            Log.e("onDeviceAdded", "onItemAdd ");
            a.this.d.setVisibility(0);
            a.this.e.setVisibility(0);
            a.this.g.setVisibility(8);
            a.this.f.setVisibility(8);
        }

        public void b(@NonNull ql.a<?, ?, ?> aVar) {
            a.this.l = aVar;
            w.a aVar2 = w.a.a;
            if (aVar2.o(aVar)) {
                aVar2.j(aVar);
            }
            a.this.k = aVar2.i(aVar, new C0032a());
            a.this.dismiss();
        }
    }

    public void e(ClingDeviceDialog.b bVar) {
        this.i = bVar;
    }

    public void f() {
        try {
            w.a.a.j(this.l);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public a(VideoPlayDetailActivity videoPlayDetailActivity, Context context, r8.a aVar) {
        super(context);
        this.b = videoPlayDetailActivity;
        this.a = context;
        this.j = aVar;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_cling_device_horizal, (ViewGroup) null);
        this.d = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.f = (LinearLayout) viewInflate.findViewById(R.id.llEmpty);
        this.e = (TextView) viewInflate.findViewById(R.id.tv_tig);
        this.g = (LinearLayout) viewInflate.findViewById(R.id.ll_loading);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_loading);
        this.h = imageView;
        ua.c.b(context, R.drawable.ic_video_lelink_loading, imageView, true);
        this.d.setLayoutManager(new LinearLayoutManager(context, 1, false));
        DeviceAdapter deviceAdapter = new DeviceAdapter(context, new C0031a());
        this.c = deviceAdapter;
        w.a.a.p(deviceAdapter);
        if (q8.c.e().d().size() > 0) {
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            this.g.setVisibility(8);
            this.f.setVisibility(8);
        }
        this.d.setAdapter(this.c);
        if (v.a(context) == -1 || v.a(context) == 1) {
            this.g.setVisibility(8);
            this.f.setVisibility(0);
        }
        if (s8.a.c().f() != null) {
            s8.a.c().d().k(aVar);
        }
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(false);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.translucent));
        getContentView().setSystemUiVisibility(5894);
        viewInflate.measure(0, 0);
        setSoftInputMode(3);
        update();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }
}
