package b;

import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class d {
    public static void a(Exception exc, StringBuilder sb, Exception exc2) {
        sb.append(exc.getMessage());
        AdLog.e(sb.toString(), exc2);
    }
}
