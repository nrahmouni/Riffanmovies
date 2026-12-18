package io.bidmachine.media3.exoplayer.video.spherical;

import io.bidmachine.media3.common.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public SubMesh getSubMesh(int i) {
            return this.subMeshes[i];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }

        public Mesh(SubMesh... subMeshArr) {
            this.subMeshes = subMeshArr;
        }
    }

    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public int getVertexCount() {
            return this.vertices.length / 3;
        }

        public SubMesh(int i, float[] fArr, float[] fArr2, int i2) {
            boolean z;
            this.textureId = i;
            if (((long) fArr.length) * 2 == ((long) fArr2.length) * 3) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z);
            this.vertices = fArr;
            this.textureCoords = fArr2;
            this.mode = i2;
        }
    }

    public Projection(Mesh mesh, int i) {
        this(mesh, mesh, i);
    }

    public static Projection createEquirectangular(int i) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i) {
        this.leftMesh = mesh;
        this.rightMesh = mesh2;
        this.stereoMode = i;
        this.singleMesh = mesh == mesh2;
    }

    public static Projection createEquirectangular(float f2, int i, int i2, float f3, float f4, int i3) {
        int i5;
        int i6;
        int i7;
        float[] fArr;
        int i8;
        int i10 = i;
        int i11 = i2;
        Assertions.checkArgument(f2 > 0.0f);
        Assertions.checkArgument(i10 >= 1);
        Assertions.checkArgument(i11 >= 1);
        Assertions.checkArgument(f3 > 0.0f && f3 <= 180.0f);
        Assertions.checkArgument(f4 > 0.0f && f4 <= 360.0f);
        float radians = (float) Math.toRadians(f3);
        float radians2 = (float) Math.toRadians(f4);
        float f5 = radians / i10;
        float f6 = radians2 / i11;
        int i12 = i11 + 1;
        int i13 = ((i12 * 2) + 2) * i10;
        float[] fArr2 = new float[i13 * 3];
        float[] fArr3 = new float[i13 * 2];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i10) {
            float f7 = radians / 2.0f;
            float f8 = (i14 * f5) - f7;
            int i17 = i14 + 1;
            float f9 = (i17 * f5) - f7;
            int i18 = 0;
            while (i18 < i12) {
                float f10 = f8;
                int i19 = i17;
                int i20 = 0;
                int i21 = 2;
                while (i20 < i21) {
                    float f11 = i18 * f6;
                    float f12 = f6;
                    int i22 = i15 + 1;
                    int i23 = i18;
                    double d = f2;
                    float f13 = f5;
                    double d2 = (f11 + 3.1415927f) - (radians2 / 2.0f);
                    int i24 = i20;
                    double d3 = i20 == 0 ? f10 : f9;
                    float[] fArr4 = fArr3;
                    float f14 = f9;
                    fArr2[i15] = -((float) (Math.sin(d2) * d * Math.cos(d3)));
                    int i25 = i22 + 1;
                    int i26 = i14;
                    fArr2[i22] = (float) (d * Math.sin(d3));
                    int i27 = i25 + 1;
                    fArr2[i25] = (float) (d * Math.cos(d2) * Math.cos(d3));
                    int i28 = i16 + 1;
                    fArr4[i16] = f11 / radians2;
                    int i29 = i28 + 1;
                    fArr4[i28] = ((i26 + i24) * f13) / radians;
                    if (i23 == 0 && i24 == 0) {
                        i5 = i2;
                        i6 = i23;
                        i7 = i24;
                    } else {
                        i5 = i2;
                        i6 = i23;
                        i7 = i24;
                        if (i6 != i5 || i7 != 1) {
                            fArr = fArr4;
                            i8 = 2;
                        }
                        i16 = i29;
                        i15 = i27;
                        i20 = i7 + 1;
                        i11 = i5;
                        i18 = i6;
                        fArr3 = fArr;
                        i21 = i8;
                        i14 = i26;
                        i12 = i12;
                        f6 = f12;
                        f5 = f13;
                        f9 = f14;
                    }
                    System.arraycopy(fArr2, i27 - 3, fArr2, i27, 3);
                    i27 += 3;
                    fArr = fArr4;
                    i8 = 2;
                    System.arraycopy(fArr, i29 - 2, fArr, i29, 2);
                    i29 += 2;
                    i16 = i29;
                    i15 = i27;
                    i20 = i7 + 1;
                    i11 = i5;
                    i18 = i6;
                    fArr3 = fArr;
                    i21 = i8;
                    i14 = i26;
                    i12 = i12;
                    f6 = f12;
                    f5 = f13;
                    f9 = f14;
                }
                float f15 = f5;
                int i30 = i18;
                int i31 = i11;
                int i32 = i30 + 1;
                f8 = f10;
                i17 = i19;
                i12 = i12;
                f5 = f15;
                f9 = f9;
                i11 = i31;
                i18 = i32;
            }
            i10 = i;
            i14 = i17;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr2, fArr3, 1)), i3);
    }
}
