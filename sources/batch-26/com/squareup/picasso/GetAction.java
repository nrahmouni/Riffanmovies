package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class GetAction extends Action<Void> {
    public GetAction(Picasso picasso, Request request, int i, int i2, Object obj, String str) {
        super(picasso, null, request, i, i2, 0, null, str, obj, false);
    }

    public void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
    }

    public void error(Exception exc) {
    }
}
