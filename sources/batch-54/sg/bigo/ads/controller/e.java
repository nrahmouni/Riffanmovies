package sg.bigo.ads.controller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface e<Request, Response, U> {
    void a(int i, int i2, int i3, @NonNull String str, @Nullable U u);

    void a(int i, @NonNull Request request, @NonNull Response... responseArr);
}
