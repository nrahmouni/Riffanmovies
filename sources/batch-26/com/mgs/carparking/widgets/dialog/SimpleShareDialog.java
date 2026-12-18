package com.mgs.carparking.widgets.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialog;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.ExtensionShareEntry;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.utils.Logger;
import da.e0;
import da.j0;
import da.l0;
import da.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class SimpleShareDialog extends AppCompatDialog implements View.OnClickListener {
    public LinearLayout a;
    public LinearLayout b;
    public TextView c;
    public ExtensionShareEntry d;
    public Bitmap e;
    public Bitmap f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public sa.d l;
    public Activity m;
    public Context n;

    public class a extends SimpleTarget<Bitmap> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            SimpleShareDialog.this.e = bitmap;
            SimpleShareDialog.this.g = true;
            if (SimpleShareDialog.this.h && SimpleShareDialog.this.l != null && SimpleShareDialog.this.l.isShowing()) {
                SimpleShareDialog.this.l.d.stop();
                SimpleShareDialog.this.l.dismiss();
                if (SimpleShareDialog.this.i) {
                    e0.d(SimpleShareDialog.this.n, SimpleShareDialog.m(SimpleShareDialog.this.e, SimpleShareDialog.this.f), 2);
                } else if (SimpleShareDialog.this.j) {
                    e0.d(SimpleShareDialog.this.n, SimpleShareDialog.m(SimpleShareDialog.this.e, SimpleShareDialog.this.f), 1);
                } else if (SimpleShareDialog.this.k) {
                    o.c(SimpleShareDialog.this.m, SimpleShareDialog.m(SimpleShareDialog.this.e, SimpleShareDialog.this.f));
                }
            }
            Log.i("wangyi", "加载完成1");
        }
    }

    public static Bitmap m(Bitmap bitmap, Bitmap bitmap2) {
        String str;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        bitmap2.getWidth();
        bitmap2.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        if (ak.o.b(l0.W())) {
            str = "官网地址: http://dg10.tv";
        } else {
            str = "官网地址: " + l0.W();
        }
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-65536);
        paint.setTextSize(40.0f);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, 122.0f, 1478.0f, (Paint) null);
        canvas.drawText(str, 250.0f, 40.0f, paint);
        canvas.drawText(str, 420.0f, 1725.0f, paint);
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public SimpleShareDialog(Activity activity, Context context, ExtensionShareEntry extensionShareEntry) {
        super(context, R.style.dialog_center);
        requestWindowFeature(1);
        this.m = activity;
        this.n = context;
        this.d = extensionShareEntry;
    }

    public final void n(View view) {
        this.c = (TextView) view.findViewById(R.id.tv_cancel);
        this.a = (LinearLayout) view.findViewById(R.id.ll_copyUrl);
        this.b = (LinearLayout) view.findViewById(R.id.ll_savePhoto);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
    }

    public final void o() {
        getWindow().setGravity(80);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.ll_copyUrl) {
            if (id != R.id.ll_savePhoto) {
                if (id == R.id.tv_cancel) {
                    dismiss();
                    return;
                }
                return;
            }
            this.i = false;
            this.j = false;
            this.k = true;
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SENDTO");
            intent.setData(Uri.parse("smsto:"));
            intent.putExtra("sms_body", this.d.getApp_share_url() + ShapeEntity.ShapeArgs.DEFAULT_D);
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533((Activity) this.n, intent);
            dismiss();
            return;
        }
        if (this.d != null) {
            da.e.c(this.d.getApp_share_url() + ShapeEntity.ShapeArgs.DEFAULT_D);
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.n, R.layout.dialog_simple_share, null);
        n(viewGroup);
        setContentView(viewGroup);
        o();
        if (!ak.o.b(this.d.getWx_app_url())) {
            this.f = wc.a.a(this.d.getWx_app_url(), j0.a(this.n, 80.0f), j0.a(this.n, 80.0f), BitmapFactory.decodeResource(this.n.getResources(), R.mipmap.ic_launcher));
            this.h = true;
        }
        Glide.with(this.n).asBitmap().load(this.d.getShare_pic_url()).into(new a());
    }
}
