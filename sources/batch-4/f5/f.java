package f5;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: VideoDecoderRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f implements GLSurfaceView.Renderer, e {
    public static final float[] k = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
    public static final float[] l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
    public static final float[] m = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
    public static final String[] n = {"y_tex", "u_tex", "v_tex"};
    public static final FloatBuffer o = e5.i.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public final GLSurfaceView a;
    public int e;
    public int g;

    @Nullable
    public VideoDecoderOutputBuffer j;
    public final int[] b = new int[3];
    public final AtomicReference<VideoDecoderOutputBuffer> c = new AtomicReference<>();
    public FloatBuffer[] d = new FloatBuffer[3];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f22f = new int[3];
    public int[] h = new int[3];
    public int[] i = new int[3];

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    public final void a() {
        GLES20.glGenTextures(3, this.b, 0);
        for (int i = 0; i < 3; i++) {
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.e, n[i]), i);
            GLES20.glActiveTexture(33984 + i);
            GLES20.glBindTexture(3553, this.b[i]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        e5.i.b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        VideoDecoderOutputBuffer andSet = this.c.getAndSet(null);
        if (andSet == null && this.j == null) {
            return;
        }
        if (andSet != null) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.j;
            if (videoDecoderOutputBuffer != null) {
                videoDecoderOutputBuffer.release();
            }
            this.j = andSet;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.j;
        float[] fArr = l;
        int i = videoDecoderOutputBuffer2.colorspace;
        if (i == 1) {
            fArr = k;
        } else if (i == 3) {
            fArr = m;
        }
        GLES20.glUniformMatrix3fv(this.g, 1, false, fArr, 0);
        int i2 = 0;
        while (i2 < 3) {
            int i3 = i2 == 0 ? videoDecoderOutputBuffer2.height : (videoDecoderOutputBuffer2.height + 1) / 2;
            GLES20.glActiveTexture(33984 + i2);
            GLES20.glBindTexture(3553, this.b[i2]);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, 6409, videoDecoderOutputBuffer2.yuvStrides[i2], i3, 0, 6409, 5121, videoDecoderOutputBuffer2.yuvPlanes[i2]);
            i2++;
        }
        int i4 = videoDecoderOutputBuffer2.width;
        int i5 = (i4 + 1) / 2;
        int[] iArr = {i4, i5, i5};
        for (int i6 = 0; i6 < 3; i6++) {
            if (this.h[i6] != iArr[i6] || this.i[i6] != videoDecoderOutputBuffer2.yuvStrides[i6]) {
                e5.a.f(videoDecoderOutputBuffer2.yuvStrides[i6] != 0);
                float f2 = iArr[i6] / videoDecoderOutputBuffer2.yuvStrides[i6];
                this.d[i6] = e5.i.e(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f2, 0.0f, f2, 1.0f});
                GLES20.glVertexAttribPointer(this.f22f[i6], 2, 5126, false, 0, (Buffer) this.d[i6]);
                this.h[i6] = iArr[i6];
                this.i[i6] = videoDecoderOutputBuffer2.yuvStrides[i6];
            }
        }
        GLES20.glClear(16384);
        GLES20.glDrawArrays(5, 0, 4);
        e5.i.b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int iC = e5.i.c("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
        this.e = iC;
        GLES20.glUseProgram(iC);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.e, "in_pos");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) o);
        this.f22f[0] = GLES20.glGetAttribLocation(this.e, "in_tc_y");
        GLES20.glEnableVertexAttribArray(this.f22f[0]);
        this.f22f[1] = GLES20.glGetAttribLocation(this.e, "in_tc_u");
        GLES20.glEnableVertexAttribArray(this.f22f[1]);
        this.f22f[2] = GLES20.glGetAttribLocation(this.e, "in_tc_v");
        GLES20.glEnableVertexAttribArray(this.f22f[2]);
        e5.i.b();
        this.g = GLES20.glGetUniformLocation(this.e, "mColorConversion");
        e5.i.b();
        a();
        e5.i.b();
    }

    public f(GLSurfaceView gLSurfaceView) {
        this.a = gLSurfaceView;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.h;
            this.i[i] = -1;
            iArr[i] = -1;
        }
    }
}
