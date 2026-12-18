package com.mgs.carparking.widgets.dialog;

import ak.p;
import ak.r;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoShareDataEntry;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ShareDialog extends AppCompatDialog implements View.OnClickListener {
    public LinearLayout a;
    public LinearLayout b;
    public TextView c;
    public RecommandVideosEntity d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VideoShareDataEntry f24e;
    public int f;
    public int g;
    public boolean h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25i;
    public sa.d j;
    public Context k;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public ShareDialog(Context context, sa.d dVar, RecommandVideosEntity recommandVideosEntity, VideoShareDataEntry videoShareDataEntry, int i2, int i4) {
        super(context, R.style.dialog_center);
        requestWindowFeature(1);
        this.k = context;
        this.j = dVar;
        this.d = recommandVideosEntity;
        this.f24e = videoShareDataEntry;
        this.f = i2;
        this.g = i4;
    }

    public final void b(View view) {
        this.a = (LinearLayout) view.findViewById(R.id.ll_wx);
        this.b = (LinearLayout) view.findViewById(R.id.ll_pyq);
        this.c = (TextView) view.findViewById(R.id.tv_cancel);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }

    public final void c() {
        getWindow().setGravity(80);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        setCancelable(true);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.ll_pyq) {
            if (id != R.id.ll_wx) {
                if (id == R.id.tv_cancel) {
                    dismiss();
                    return;
                }
                return;
            } else {
                if (!sj.b.a(this.k)) {
                    p.b(r.a().getResources().getString(R.string.str_no_net));
                    return;
                }
                this.h = true;
                this.f25i = false;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SENDTO");
                intent.setData(Uri.parse("smsto:"));
                intent.putExtra("sms_body", this.f24e.getApp_share_url());
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533((Activity) this.k, intent);
                dismiss();
                return;
            }
        }
        if (!sj.b.a(this.k)) {
            p.b(r.a().getResources().getString(R.string.str_no_net));
            return;
        }
        this.f25i = true;
        this.h = false;
        da.e.c(this.f24e.getApp_share_url());
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.k, R.layout.dialog_share, null);
        b(viewGroup);
        setContentView(viewGroup);
        c();
    }
}
