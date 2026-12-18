package com.bytedance.sdk.component.adexpress.tV;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import c0.a;
import c0.b;
import c0.c;
import c0.d;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class IlO {
    public static Bitmap IlO(Context context, Bitmap bitmap, int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
            if (com.bytedance.sdk.component.adexpress.tV.tV() == 0) {
                return MY(context, bitmapCreateScaledBitmap, i);
            }
            return com.bytedance.sdk.component.adexpress.tV.tV() == 1 ? IlO(bitmapCreateScaledBitmap, i) : MY(bitmapCreateScaledBitmap, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? */
    /* JADX WARN: Code duplicated, block: B:46:0x0086 */
    /* JADX WARN: Code duplicated, block: B:48:0x008c */
    /* JADX WARN: Code duplicated, block: B:49:0x008e */
    /* JADX WARN: Code duplicated, block: B:51:0x0093 */
    /* JADX WARN: Code duplicated, block: B:53:0x0098 */
    /* JADX WARN: Code duplicated, block: B:55:0x009d */
    /* JADX WARN: Code duplicated, block: B:98:? */
    /* JADX WARN: Code duplicated, block: B:99:? */
    public static Bitmap MY(Context context, Bitmap bitmap, int i) {
        Throwable th;
        RenderScript renderScriptCreate;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate;
        Allocation allocationCreateFromBitmap;
        com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO;
        boolean zCl;
        Allocation allocationCreateFromBitmap2 = null;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            renderScriptCreate = RenderScript.create(context);
            if (renderScriptCreate == null) {
                try {
                    com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO2 = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
                    if (EO2 != null && EO2.cl() && renderScriptCreate != null) {
                        RenderScript.releaseAllContexts();
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
                return null;
            }
            try {
                scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                try {
                    allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmap);
                    try {
                        allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                        try {
                            scriptIntrinsicBlurCreate.setRadius(i);
                            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap2);
                            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap);
                            allocationCreateFromBitmap.copyTo(bitmapCreateBitmap);
                            try {
                                com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO3 = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
                                if (EO3 != null && EO3.cl()) {
                                    RenderScript.releaseAllContexts();
                                    if (allocationCreateFromBitmap2 != null) {
                                        allocationCreateFromBitmap2.destroy();
                                    }
                                    allocationCreateFromBitmap.destroy();
                                    scriptIntrinsicBlurCreate.destroy();
                                }
                            } catch (Throwable th3) {
                                th3.getMessage();
                            }
                            return bitmapCreateBitmap;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                th.getMessage();
                                try {
                                    if (EO != null) {
                                        return null;
                                    }
                                    if (zCl) {
                                        return null;
                                    }
                                    if (scriptIntrinsicBlurCreate != null) {
                                        return null;
                                    }
                                    return null;
                                } catch (Throwable th5) {
                                    return null;
                                }
                            } finally {
                                try {
                                    EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
                                    if (EO != null && EO.cl()) {
                                        if (renderScriptCreate != null) {
                                            RenderScript.releaseAllContexts();
                                        }
                                        if (allocationCreateFromBitmap2 != null) {
                                            allocationCreateFromBitmap2.destroy();
                                        }
                                        if (allocationCreateFromBitmap != null) {
                                            allocationCreateFromBitmap.destroy();
                                        }
                                        if (scriptIntrinsicBlurCreate != null) {
                                            scriptIntrinsicBlurCreate.destroy();
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th6.getMessage();
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        allocationCreateFromBitmap = null;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    allocationCreateFromBitmap2 = null;
                    allocationCreateFromBitmap = null;
                }
            } catch (Throwable th9) {
                th = th9;
                scriptIntrinsicBlurCreate = null;
                allocationCreateFromBitmap = null;
                try {
                    th.getMessage();
                    try {
                        if (EO != null) {
                            return null;
                        }
                        if (zCl) {
                            return null;
                        }
                        if (scriptIntrinsicBlurCreate != null) {
                            return null;
                        }
                        return null;
                    } catch (Throwable th10) {
                        return null;
                    }
                } finally {
                    try {
                        EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
                        if (EO != null && EO.cl()) {
                            if (renderScriptCreate != null) {
                                RenderScript.releaseAllContexts();
                            }
                            if (allocationCreateFromBitmap2 != null) {
                                allocationCreateFromBitmap2.destroy();
                            }
                            if (allocationCreateFromBitmap != null) {
                                allocationCreateFromBitmap.destroy();
                            }
                            if (scriptIntrinsicBlurCreate != null) {
                                scriptIntrinsicBlurCreate.destroy();
                            }
                        }
                    } catch (Throwable th11) {
                        th11.getMessage();
                    }
                }
            }
        } catch (Throwable th12) {
            th = th12;
            renderScriptCreate = null;
        }
    }

    public static Bitmap IlO(Bitmap bitmap, int i) {
        int i2 = i;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = width * height;
            int[] iArr = new int[i3];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int i4 = width - 1;
            int i5 = height - 1;
            int i6 = i2 + i2 + 1;
            int i7 = (i6 + 1) >> 1;
            int i8 = i7 * i7;
            int[] iArr2 = new int[Math.max(width, height)];
            int i9 = i8 * 256;
            int[] iArr3 = new int[i9];
            int[] iArr4 = new int[i3];
            int[] iArr5 = new int[i3];
            int[] iArr6 = new int[i3];
            for (int i10 = 0; i10 < i9; i10++) {
                iArr3[i10] = i10 / i8;
            }
            int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i6, 3);
            int i11 = i2 + 1;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i12 < height) {
                int i15 = -i2;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (i15 <= i2) {
                    int i25 = i5;
                    int i26 = height;
                    int i27 = iArr[i13 + Math.min(i4, Math.max(i15, 0))];
                    int[] iArr8 = iArr7[i15 + i2];
                    iArr8[0] = (i27 & 16711680) >> 16;
                    iArr8[1] = (i27 & 65280) >> 8;
                    iArr8[2] = i27 & 255;
                    int iAbs = i11 - Math.abs(i15);
                    int i28 = iArr8[0];
                    i16 += i28 * iAbs;
                    int i29 = iArr8[1];
                    i17 += i29 * iAbs;
                    int i30 = iArr8[2];
                    i18 += iAbs * i30;
                    if (i15 <= 0) {
                        i20 += i28;
                        i22 += i29;
                        i24 += i30;
                    } else {
                        i19 += i28;
                        i21 += i29;
                        i23 += i30;
                    }
                    i15++;
                    height = i26;
                    i5 = i25;
                }
                int i31 = i5;
                int i32 = height;
                int i33 = i2;
                int i34 = 0;
                while (i34 < width) {
                    iArr4[i13] = iArr3[i16];
                    iArr5[i13] = iArr3[i17];
                    iArr6[i13] = iArr3[i18];
                    int[] iArr9 = iArr7[((i33 - i2) + i6) % i6];
                    int i35 = i16 - i20;
                    int i36 = i17 - i22;
                    int i37 = i18 - i24;
                    int i38 = i20 - iArr9[0];
                    int i39 = i22 - iArr9[1];
                    int i40 = i24 - iArr9[2];
                    if (i12 == 0) {
                        iArr2[i34] = Math.min(i34 + i2 + 1, i4);
                    }
                    int i41 = iArr[i14 + iArr2[i34]];
                    int i42 = (i41 & 16711680) >> 16;
                    iArr9[0] = i42;
                    int i43 = (i41 & 65280) >> 8;
                    iArr9[1] = i43;
                    int i44 = i41 & 255;
                    iArr9[2] = i44;
                    int i45 = i19 + i42;
                    int i46 = i21 + i43;
                    int i47 = i23 + i44;
                    i33 = (i33 + 1) % i6;
                    int[] iArr10 = iArr7[i33 % i6];
                    i16 = i35 + i45;
                    i17 = i36 + i46;
                    i18 = i37 + i47;
                    int i48 = iArr10[0];
                    i19 = i45 - i48;
                    int i49 = iArr10[1];
                    i21 = i46 - i49;
                    int i50 = iArr10[2];
                    i23 = i47 - i50;
                    i20 = i38 + i48;
                    i22 = i39 + i49;
                    i24 = i40 + i50;
                    i13++;
                    i34++;
                    iArr3 = iArr3;
                }
                i14 += width;
                i12++;
                height = i32;
                i5 = i31;
            }
            int i51 = i5;
            int[] iArr11 = iArr3;
            int i52 = height;
            int i53 = 0;
            while (i53 < width) {
                int i54 = -i2;
                int i55 = i54 * width;
                int i56 = 0;
                int i57 = 0;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                int i62 = 0;
                int i63 = 0;
                int i64 = 0;
                while (i54 <= i2) {
                    int[] iArr12 = iArr7[i54 + i2];
                    int[] iArr13 = iArr2;
                    int iMax = Math.max(0, i55) + i53;
                    int iAbs2 = i11 - Math.abs(i54);
                    int i65 = iArr4[iMax];
                    i56 += i65 * iAbs2;
                    i57 += iArr5[iMax] * iAbs2;
                    i58 += iArr6[iMax] * iAbs2;
                    iArr12[0] = i65;
                    int i66 = iArr5[iMax];
                    iArr12[1] = i66;
                    int i67 = iArr6[iMax];
                    iArr12[2] = i67;
                    if (i54 <= 0) {
                        i60 += i65;
                        i62 += i66;
                        i64 += i67;
                    } else {
                        i59 += i65;
                        i61 += i66;
                        i63 += i67;
                    }
                    int i68 = i51;
                    if (i54 < i68) {
                        i55 += width;
                    }
                    i54++;
                    i51 = i68;
                    iArr2 = iArr13;
                }
                int[] iArr14 = iArr2;
                int i69 = i51;
                int i70 = i2;
                int i71 = i53;
                int i72 = i52;
                int i73 = 0;
                while (i73 < i72) {
                    iArr[i71] = (iArr[i71] & (-16777216)) | (iArr11[i56] << 16) | (iArr11[i57] << 8) | iArr11[i58];
                    int[] iArr15 = iArr7[((i70 - i2) + i6) % i6];
                    int i74 = i56 - i60;
                    int i75 = i57 - i62;
                    int i76 = i58 - i64;
                    int i77 = i60 - iArr15[0];
                    int i78 = i62 - iArr15[1];
                    int i79 = i64 - iArr15[2];
                    if (i53 == 0) {
                        iArr14[i73] = Math.min(i73 + i11, i69) * width;
                    }
                    int i80 = iArr14[i73] + i53;
                    int i81 = iArr4[i80];
                    iArr15[0] = i81;
                    int i82 = iArr5[i80];
                    iArr15[1] = i82;
                    int i83 = iArr6[i80];
                    iArr15[2] = i83;
                    int i84 = i59 + i81;
                    int i85 = i61 + i82;
                    int i86 = i63 + i83;
                    i56 = i74 + i84;
                    i57 = i75 + i85;
                    i58 = i76 + i86;
                    i70 = (i70 + 1) % i6;
                    int[] iArr16 = iArr7[i70];
                    int i87 = iArr16[0];
                    i59 = i84 - i87;
                    int i88 = iArr16[1];
                    i61 = i85 - i88;
                    int i89 = iArr16[2];
                    i63 = i86 - i89;
                    i60 = i77 + i87;
                    i62 = i78 + i88;
                    i64 = i79 + i89;
                    i71 += width;
                    i73++;
                    i2 = i;
                }
                i53++;
                i2 = i;
                i52 = i72;
                i51 = i69;
                iArr2 = iArr14;
            }
            bitmap.setPixels(iArr, 0, width, 0, 0, width, i52);
            return bitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static Bitmap MY(Bitmap bitmap, int i) {
        try {
            if (Build.VERSION.SDK_INT < 31) {
                return IlO(bitmap, i);
            }
            ImageReader imageReaderA = a.a(bitmap.getWidth(), bitmap.getHeight(), 1, 1, 768L);
            RenderNode renderNode = new RenderNode("BlurEffect");
            HardwareRenderer hardwareRenderer = new HardwareRenderer();
            hardwareRenderer.setSurface(imageReaderA.getSurface());
            hardwareRenderer.setContentRoot(renderNode);
            renderNode.setPosition(0, 0, imageReaderA.getWidth(), imageReaderA.getHeight());
            float f = i;
            b.a(renderNode, RenderEffect.createBlurEffect(f, f, Shader.TileMode.MIRROR));
            renderNode.beginRecording().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            renderNode.endRecording();
            hardwareRenderer.createRenderRequest().setWaitForPresent(true).syncAndDraw();
            Image imageAcquireNextImage = imageReaderA.acquireNextImage();
            HardwareBuffer hardwareBufferA = c.a(imageAcquireNextImage);
            Bitmap bitmapA = d.a(hardwareBufferA, null);
            hardwareBufferA.close();
            imageAcquireNextImage.close();
            imageReaderA.close();
            renderNode.discardDisplayList();
            hardwareRenderer.destroy();
            return bitmapA;
        } catch (Throwable th) {
            th.getMessage();
            return IlO(bitmap, i);
        }
    }
}
