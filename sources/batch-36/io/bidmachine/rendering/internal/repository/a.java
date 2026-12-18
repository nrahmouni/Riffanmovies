package io.bidmachine.rendering.internal.repository;

import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface a {

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a, reason: collision with other inner class name */
    public interface InterfaceC0007a {
        void onError(Error error);

        void onSuccess(Object obj);
    }

    void a(MediaSource mediaSource, InterfaceC0007a interfaceC0007a);

    void b(MediaSource mediaSource, InterfaceC0007a interfaceC0007a);

    void c(MediaSource mediaSource, InterfaceC0007a interfaceC0007a);
}
