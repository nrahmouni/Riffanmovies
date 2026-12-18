package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.player.enums.b f141a;
    public final /* synthetic */ q b;

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        try {
            try {
                Iterator it = this.b.b.iterator();
                while (it.hasNext()) {
                    ((p) it.next()).a(this.f141a);
                }
                com.fyber.inneractive.sdk.player.enums.b bVar = this.f141a;
                if (bVar == com.fyber.inneractive.sdk.player.enums.b.Idle || bVar == com.fyber.inneractive.sdk.player.enums.b.Error) {
                    AbstractC0026t.a(this.b.j);
                    qVar = this.b;
                    qVar.j = null;
                    qVar.k = null;
                }
            } catch (Exception e) {
                if (IAlog.a <= 3) {
                    q qVar2 = this.b;
                    qVar2.getClass();
                    IAlog.a("%sonPlayerStateChanged callback threw an exception!", e, new Object[]{IAlog.a(qVar2)});
                }
                com.fyber.inneractive.sdk.player.enums.b bVar2 = this.f141a;
                if (bVar2 != com.fyber.inneractive.sdk.player.enums.b.Idle && bVar2 != com.fyber.inneractive.sdk.player.enums.b.Error) {
                    return;
                }
                AbstractC0026t.a(this.b.j);
                qVar = this.b;
                qVar.j = null;
            }
        } catch (Throwable th) {
            com.fyber.inneractive.sdk.player.enums.b bVar3 = this.f141a;
            if (bVar3 == com.fyber.inneractive.sdk.player.enums.b.Idle || bVar3 == com.fyber.inneractive.sdk.player.enums.b.Error) {
                AbstractC0026t.a(this.b.j);
                q qVar3 = this.b;
                qVar3.j = null;
                qVar3.k = null;
            }
            throw th;
        }
    }

    public m(q qVar, com.fyber.inneractive.sdk.player.enums.b bVar) {
        this.b = qVar;
        this.f141a = bVar;
    }
}
