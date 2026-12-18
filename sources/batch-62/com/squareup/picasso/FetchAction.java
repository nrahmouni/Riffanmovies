package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class FetchAction extends Action<Object> {
    private Callback callback;
    private final Object target;

    public FetchAction(Picasso picasso, Request request, int i2, int i4, Object obj, String str, Callback callback) {
        super(picasso, null, request, i2, i4, 0, null, str, obj, false);
        this.target = new Object();
        this.callback = callback;
    }

    public void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onSuccess();
        }
    }

    public void error(Exception exc) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onError(exc);
        }
    }

    public Object getTarget() {
        return this.target;
    }

    public void cancel() {
        super.cancel();
        this.callback = null;
    }
}
