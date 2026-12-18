package zm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: TextureRenderView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@SuppressLint({"ViewConstructor"})
public class d extends TextureView implements a, TextureView.SurfaceTextureListener {
    public final b a;
    public SurfaceTexture b;

    @Nullable
    public xyz.doikki.videoplayer.player.a c;
    public Surface d;

    @Override // zm.a
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // zm.a
    public void a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.a.d(i, i2);
        requestLayout();
    }

    @Override // zm.a
    public void c(@NonNull xyz.doikki.videoplayer.player.a aVar) {
        this.c = aVar;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int[] iArrA = this.a.a(i, i2);
        setMeasuredDimension(iArrA[0], iArrA[1]);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.b;
        if (surfaceTexture2 != null) {
            setSurfaceTexture(surfaceTexture2);
            return;
        }
        this.b = surfaceTexture;
        Surface surface = new Surface(surfaceTexture);
        this.d = surface;
        xyz.doikki.videoplayer.player.a aVar = this.c;
        if (aVar != null) {
            aVar.setSurface(surface);
        }
    }

    @Override // zm.a
    public void release() {
        Surface surface = this.d;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // zm.a
    public void setScaleType(int i) {
        this.a.b(i);
        requestLayout();
    }

    @Override // zm.a
    public void setVideoRotation(int i) {
        this.a.c(i);
        setRotation(i);
    }

    public d(Context context) {
        super(context);
        this.a = new b();
        setSurfaceTextureListener(this);
    }

    @Override // zm.a
    public Bitmap b() {
        return getBitmap();
    }
}
