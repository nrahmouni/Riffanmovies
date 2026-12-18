package lm;

import lm.k;

/* JADX INFO: compiled from: StreamClient.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface j<C extends k> {
    org.fourthline.cling.model.message.c a(org.fourthline.cling.model.message.b bVar) throws InterruptedException;

    C getConfiguration();

    void stop();
}
