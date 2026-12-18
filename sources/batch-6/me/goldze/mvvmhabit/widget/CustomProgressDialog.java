package me.goldze.mvvmhabit.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.AnimationDrawable;
import android.widget.TextView;
import me.goldze.mvvmhabit.R;
import me.goldze.mvvmhabit.R$style;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CustomProgressDialog extends Dialog {
    public CustomProgressDialog(Context context) {
        this(context, R$style.Custom_Progress);
    }

    public CustomProgressDialog(Context context, int i) {
        super(context, i);
    }

    public static CustomProgressDialog getInstance(Context context, CharSequence charSequence, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        CustomProgressDialog customProgressDialog = new CustomProgressDialog(context, R$style.Custom_Progress);
        customProgressDialog.setTitle("");
        customProgressDialog.setContentView(R.layout.dialog_progress_custom);
        if (charSequence == null || charSequence.length() == 0) {
            customProgressDialog.findViewById(R.id.message).setVisibility(8);
        } else {
            ((TextView) customProgressDialog.findViewById(R.id.message)).setText(charSequence);
        }
        customProgressDialog.setCancelable(z);
        if (onCancelListener != null) {
            customProgressDialog.setOnCancelListener(onCancelListener);
        }
        if (customProgressDialog.getWindow() != null) {
            customProgressDialog.getWindow().getAttributes().gravity = 17;
        }
        customProgressDialog.setCanceledOnTouchOutside(false);
        return customProgressDialog;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        AnimationDrawable animationDrawable = (AnimationDrawable) findViewById(R.id.loadingImageView).getBackground();
        if (z) {
            animationDrawable.start();
        } else {
            animationDrawable.stop();
        }
    }

    public CustomProgressDialog setMessage(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 0) {
            int i = R.id.message;
            findViewById(i).setVisibility(0);
            TextView textView = (TextView) findViewById(i);
            textView.setText(charSequence);
            textView.invalidate();
        }
        return this;
    }

    @Override // android.app.Dialog
    public void hide() {
        dismiss();
    }
}
