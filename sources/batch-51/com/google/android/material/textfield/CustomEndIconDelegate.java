package com.google.android.material.textfield;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class CustomEndIconDelegate extends EndIconDelegate {
    public void initialize() {
        ((EndIconDelegate) this).textInputLayout.setEndIconOnClickListener(null);
        ((EndIconDelegate) this).textInputLayout.setEndIconOnLongClickListener(null);
    }

    public CustomEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }
}
