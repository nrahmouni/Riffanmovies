package top.zibin.luban;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import io.bidmachine.media3.extractor.ts.DtsReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import vm.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum Checker {
    SINGLE;

    private final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    public final int a(byte[] bArr) {
        int i;
        int i2;
        if (bArr == null) {
            return 0;
        }
        int i3 = 0;
        while (true) {
            if (i3 + 3 >= bArr.length) {
                i = 0;
                break;
            }
            int i4 = i3 + 1;
            if ((bArr[i3] & 255) == 255) {
                int i5 = bArr[i4] & 255;
                if (i5 != 255) {
                    i4++;
                    if (i5 != 216 && i5 != 1) {
                        if (i5 != 217 && i5 != 218) {
                            int iC = c(bArr, i4, 2, false);
                            if (iC >= 2 && (i2 = i4 + iC) <= bArr.length) {
                                if (i5 == 225 && iC >= 8 && c(bArr, i4 + 2, 4, false) == 1165519206 && c(bArr, i4 + 6, 2, false) == 0) {
                                    i3 = i4 + 8;
                                    i = iC - 8;
                                    break;
                                }
                                i3 = i2;
                            } else {
                                Log.e("Luban", "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
                i3 = i4;
            }
            i = 0;
            i3 = i4;
            break;
        }
        if (i > 8) {
            int iC2 = c(bArr, i3, 4, false);
            if (iC2 != 1229531648 && iC2 != 1296891946) {
                Log.e("Luban", "Invalid byte order");
                return 0;
            }
            boolean z = iC2 == 1229531648;
            int iC3 = c(bArr, i3 + 4, 4, z) + 2;
            if (iC3 < 10 || iC3 > i) {
                Log.e("Luban", "Invalid offset");
                return 0;
            }
            int i6 = i3 + iC3;
            int i7 = i - iC3;
            int iC4 = c(bArr, i6 - 2, 2, z);
            while (true) {
                int i8 = iC4 - 1;
                if (iC4 <= 0 || i7 < 12) {
                    break;
                }
                if (c(bArr, i6, 2, z) == 274) {
                    int iC5 = c(bArr, i6 + 8, 2, z);
                    if (iC5 == 1) {
                        return 0;
                    }
                    if (iC5 == 3) {
                        return 180;
                    }
                    if (iC5 == 6) {
                        return 90;
                    }
                    if (iC5 == 8) {
                        return 270;
                    }
                    Log.e("Luban", "Unsupported orientation");
                    return 0;
                }
                i6 += 12;
                i7 -= 12;
                iC4 = i8;
            }
        }
        Log.e("Luban", "Orientation not found");
        return 0;
    }

    public final boolean b(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    public final byte[] d(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[DtsReader.EXTSS_HEADER_SIZE_MAX];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr, 0, DtsReader.EXTSS_HEADER_SIZE_MAX);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                byte[] bArr2 = new byte[0];
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                return bArr2;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public boolean needCompress(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > (((long) i) << 10);
    }

    public final int c(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    public String extSuffix(d dVar) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(dVar.open(), null, options);
            return options.outMimeType.replace("image/", ".");
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    Checker() {
    }

    public static boolean isContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public int getOrientation(InputStream inputStream) {
        return a(d(inputStream));
    }

    public boolean isJPG(InputStream inputStream) {
        return b(d(inputStream));
    }
}
