package com.mgs.carparking.widgets.dialog;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.widgets.dialog.cling.DeviceAdapter;
import da.v;
import x.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ClingDeviceDialog extends AppCompatDialog implements View.OnClickListener {
    public Context a;
    public RecyclerView b;
    public VideoPlayDetailActivity c;
    public DeviceAdapter d;
    public TextView e;
    public LinearLayout f;
    public TextView g;
    public TextView h;
    public LinearLayout i;
    public ImageView j;
    public r8.a k;
    public x.l l;
    public ql.a<?, ?, ?> m;
    public b n;

    public class a implements DeviceAdapter.a {

        /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.ClingDeviceDialog$a$a, reason: collision with other inner class name */
        public class C0021a implements o {
            public C0021a() {
            }

            public void a(@NonNull dm.b<?> bVar) {
                Log.e("DLNACastManager", "onEventChanged");
            }

            public void b(@NonNull ql.a<?, ?, ?> aVar) {
                Log.e("DLNACastManager", "onDisconnected");
                ClingDeviceDialog.this.i();
            }

            public void c(@NonNull ql.a<?, ?, ?> aVar) {
                Log.e("DLNACastManager", "onConnected");
                ClingDeviceDialog clingDeviceDialog = ClingDeviceDialog.this;
                b bVar = clingDeviceDialog.n;
                if (bVar != null) {
                    bVar.a(clingDeviceDialog.l, aVar);
                }
            }
        }

        public a() {
        }

        public void a() {
            Log.e("onDeviceAdded", "onItemAdd ");
            ClingDeviceDialog.this.b.setVisibility(0);
            ClingDeviceDialog.this.e.setVisibility(0);
            ClingDeviceDialog.this.i.setVisibility(8);
            ClingDeviceDialog.this.f.setVisibility(8);
        }

        public void b(@NonNull ql.a<?, ?, ?> aVar) {
            ClingDeviceDialog.this.m = aVar;
            w.a aVar2 = w.a.a;
            if (aVar2.o(aVar)) {
                aVar2.j(aVar);
            }
            ClingDeviceDialog.this.l = aVar2.i(aVar, new C0021a());
            ClingDeviceDialog.this.dismiss();
        }
    }

    public interface b {
        void a(x.l lVar, ql.a<?, ?, ?> aVar);
    }

    public void g(b bVar) {
        this.n = bVar;
    }

    public void i() {
        try {
            w.a.a.j(this.m);
        } catch (Exception unused) {
        }
    }

    public ClingDeviceDialog(Context context, VideoPlayDetailActivity videoPlayDetailActivity, r8.a aVar) {
        super(context, R.style.dialog_center);
        requestWindowFeature(1);
        this.a = context;
        this.c = videoPlayDetailActivity;
        this.k = aVar;
    }

    public final void f(View view) {
        this.b = (RecyclerView) view.findViewById(R.id.rv_list);
        this.f = (LinearLayout) view.findViewById(R.id.llEmpty);
        this.e = (TextView) view.findViewById(R.id.tv_tig);
        this.g = (TextView) view.findViewById(R.id.tv_Cancel);
        this.h = (TextView) view.findViewById(R.id.tv_help);
        this.i = (LinearLayout) view.findViewById(R.id.ll_loading);
        this.j = (ImageView) view.findViewById(R.id.iv_loading);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
        ua.c.b(this.a, R.drawable.ic_video_lelink_loading, this.j, true);
        this.b.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
        DeviceAdapter deviceAdapter = new DeviceAdapter(this.a, new a());
        this.d = deviceAdapter;
        w.a.a.p(deviceAdapter);
        if (q8.c.e().d().size() > 0) {
            this.b.setVisibility(0);
            this.e.setVisibility(0);
            this.i.setVisibility(8);
            this.f.setVisibility(8);
        }
        this.b.setAdapter(this.d);
    }

    public final void h() {
        getWindow().setGravity(80);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_Cancel) {
            if (s8.a.c().f() != null) {
                s8.a.c().d().x(this.k);
            }
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.a, R.layout.dialog_cling_device, null);
        f(viewGroup);
        setContentView(viewGroup);
        h();
        if (v.a(this.a) == -1 || v.a(this.a) == 1) {
            this.i.setVisibility(8);
            this.f.setVisibility(0);
        }
    }
}
