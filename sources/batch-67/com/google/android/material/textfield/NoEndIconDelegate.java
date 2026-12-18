package com.google.android.material.textfield;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
class NoEndIconDelegate extends EndIconDelegate {
    public void initialize() {
        ((EndIconDelegate) this).textInputLayout.setEndIconOnClickListener(null);
        ((EndIconDelegate) this).textInputLayout.setEndIconDrawable(null);
        ((EndIconDelegate) this).textInputLayout.setEndIconContentDescription(null);
    }

    public NoEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }
}
