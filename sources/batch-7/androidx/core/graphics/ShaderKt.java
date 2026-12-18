package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;

/* JADX INFO: compiled from: Shader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShaderKt {
    public static final void transform(Shader shader, vh.l<? super Matrix, ih.s> lVar) {
        wh.p.g(shader, "<this>");
        wh.p.g(lVar, "block");
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        lVar.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}
