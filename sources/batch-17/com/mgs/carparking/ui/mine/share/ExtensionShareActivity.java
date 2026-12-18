package com.mgs.carparking.ui.mine.share;

import ak.n;
import ak.o;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityExtensionShareBinding;
import com.mgs.carparking.model.EXTENSIONSHAREVIEWMODEL;
import com.mgs.carparking.netbean.ExtensionShareEntry;
import com.mgs.carparking.widgets.dialog.SimpleShareDialog;
import da.j0;
import me.goldze.mvvmhabit.base.BaseApplication;
import wc.a;
import z9.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ExtensionShareActivity extends BaseActivity<ActivityExtensionShareBinding, EXTENSIONSHAREVIEWMODEL> {
    public SimpleShareDialog f;
    public ExtensionShareEntry g;

    @Override // com.mgs.carparking.app.BaseActivity
    public int initContentView(Bundle bundle) {
        return R.layout.activity_extension_share;
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(Void r2) {
        if (this.g != null) {
            if (this.f == null) {
                this.f = new SimpleShareDialog(this, this, this.g);
            }
            this.f.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(ExtensionShareEntry extensionShareEntry) {
        this.g = extensionShareEntry;
        if (!o.b(extensionShareEntry.getWx_app_url())) {
            Bitmap bitmapA = a.a(extensionShareEntry.getWx_app_url(), j0.a(this, 180.0f), j0.a(this, 180.0f), BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher));
            ((ActivityExtensionShareBinding) this.a).c.setImageBitmap(bitmapA);
            ((ActivityExtensionShareBinding) this.a).c.setImageBitmap(bitmapA);
        }
        if (extensionShareEntry.getInvited_conf() == null || extensionShareEntry.getInvited_conf().size() <= 0) {
            return;
        }
        ((ActivityExtensionShareBinding) this.a).d.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        int i = R.layout.extension_share_tv;
        ViewGroup viewGroup = null;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.extension_share_tv, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.tv_name)).setText(getResources().getString(R.string.str_share_intro1, (((int) extensionShareEntry.getInvited_reward()) / 86400) + ""));
        ((ActivityExtensionShareBinding) this.a).d.addView(viewInflate);
        int i2 = 0;
        while (i2 < extensionShareEntry.getInvited_conf().size()) {
            View viewInflate2 = LayoutInflater.from(this).inflate(i, viewGroup);
            TextView textView = (TextView) viewInflate2.findViewById(R.id.tv_name);
            if (((ExtensionShareEntry.InvitedConf) extensionShareEntry.getInvited_conf().get(i2)).getInvited_reward_vip() == 0.0f) {
                StringBuilder sb = new StringBuilder();
                sb.append(i2 + 2);
                sb.append(".");
                sb.append(getResources().getString(R.string.str_share_intro2, ((ExtensionShareEntry.InvitedConf) extensionShareEntry.getInvited_conf().get(i2)).getInvited_user() + ""));
                textView.setText(sb.toString());
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i2 + 2);
                sb2.append(".");
                sb2.append(getResources().getString(R.string.str_share_intro3, ((ExtensionShareEntry.InvitedConf) extensionShareEntry.getInvited_conf().get(i2)).getInvited_user() + "", (((int) ((ExtensionShareEntry.InvitedConf) extensionShareEntry.getInvited_conf().get(i2)).getInvited_reward_vip()) / 86400) + ""));
                textView.setText(sb2.toString());
            }
            ((ActivityExtensionShareBinding) this.a).d.addView(viewInflate2);
            i2++;
            i = R.layout.extension_share_tv;
            viewGroup = null;
        }
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public EXTENSIONSHAREVIEWMODEL initViewModel() {
        return new EXTENSIONSHAREVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public void initData() {
        super.initData();
        ((EXTENSIONSHAREVIEWMODEL) this.b).p();
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public void initViewObservable() {
        super.initViewObservable();
        ((EXTENSIONSHAREVIEWMODEL) this.b).o.observe(this, new z9.a(this));
        ((EXTENSIONSHAREVIEWMODEL) this.b).n.observe(this, new b(this));
    }

    @Override // com.mgs.carparking.app.BaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
