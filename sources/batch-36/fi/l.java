package fi;

import kotlin.text.Regex;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class l implements vh.a {
    public final /* synthetic */ Regex a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ int c;

    public /* synthetic */ l(Regex regex, CharSequence charSequence, int i) {
        this.a = regex;
        this.b = charSequence;
        this.c = i;
    }

    public final Object invoke() {
        return Regex.a(this.a, this.b, this.c);
    }
}
