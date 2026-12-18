package com.fyber.inneractive.sdk.player;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class p implements com.fyber.inneractive.sdk.player.controller.p {
    public final com.fyber.inneractive.sdk.measurement.g a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;

    public final void a(com.fyber.inneractive.sdk.player.mediaplayer.o oVar) {
    }

    public final void c(boolean z) {
    }

    public final void d() {
    }

    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar) {
        IAlog.a("MeasurementHelper onPlayerStateChanged=%s mBuffering=%s mPrepared=%s", new Object[]{bVar, String.valueOf(this.b), String.valueOf(this.d)});
        if (this.a != null) {
            int i = o.a[bVar.ordinal()];
            if (i == 1) {
                this.d = true;
                return;
            }
            if (i == 2) {
                if (this.d) {
                    com.fyber.inneractive.sdk.measurement.g gVar = this.a;
                    if (gVar.c != null) {
                        IAlog.a("%s bufferStart", new Object[]{"OMVideo"});
                        try {
                            gVar.c.bufferStart();
                        } catch (Throwable th) {
                            gVar.a(th);
                        }
                    }
                    this.b = true;
                    return;
                }
                return;
            }
            if (i != 3) {
                if (i == 4) {
                    com.fyber.inneractive.sdk.measurement.g gVar2 = this.a;
                    if (gVar2.c != null) {
                        IAlog.a("%s pause", new Object[]{"OMVideo"});
                        try {
                            gVar2.c.pause();
                        } catch (Throwable th2) {
                            gVar2.a(th2);
                        }
                    }
                    this.c = true;
                    return;
                }
                if (i != 5) {
                    return;
                }
                com.fyber.inneractive.sdk.measurement.g gVar3 = this.a;
                if (gVar3.c != null) {
                    IAlog.a("%s complete", new Object[]{"OMVideo"});
                    try {
                        gVar3.c.complete();
                        return;
                    } catch (Throwable th3) {
                        gVar3.a(th3);
                        return;
                    }
                }
                return;
            }
            if (this.b) {
                this.b = false;
                com.fyber.inneractive.sdk.measurement.g gVar4 = this.a;
                if (gVar4.c != null) {
                    IAlog.a("%s bufferEnd", new Object[]{"OMVideo"});
                    try {
                        gVar4.c.bufferFinish();
                        return;
                    } catch (Throwable th4) {
                        gVar4.a(th4);
                        return;
                    }
                }
                return;
            }
            if (this.c) {
                com.fyber.inneractive.sdk.measurement.g gVar5 = this.a;
                if (gVar5.c != null) {
                    IAlog.a("%s resume", new Object[]{"OMVideo"});
                    try {
                        gVar5.c.resume();
                    } catch (Throwable th5) {
                        gVar5.a(th5);
                    }
                }
                this.c = false;
            }
        }
    }

    public p(com.fyber.inneractive.sdk.measurement.g gVar) {
        this.a = gVar;
    }
}
