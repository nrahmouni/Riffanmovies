package io.bidmachine;

import android.content.Context;
import io.bidmachine.protobuf.InitResponse;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e2 implements Executable {
    public final /* synthetic */ j2 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InitResponse c;
    public final /* synthetic */ String d;

    public /* synthetic */ e2(j2 j2Var, String str, InitResponse initResponse, String str2) {
        this.a = j2Var;
        this.b = str;
        this.c = initResponse;
        this.d = str2;
    }

    public final void execute(Object obj) {
        j2.c(this.a, this.b, this.c, this.d, (Context) obj);
    }
}
