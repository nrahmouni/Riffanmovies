package com.facebook.ads.redexgen.exocustom;

import android.util.SparseArray;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3N;
import com.facebook.ads.redexgen.X.3O;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.M4;
import com.facebook.ads.redexgen.X.M5;
import com.facebook.ads.redexgen.X.M6;
import com.facebook.ads.redexgen.X.M7;
import com.facebook.ads.redexgen.X.M9;
import com.facebook.ads.redexgen.X.MC;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.it, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0281it implements M5 {
    public static byte[] A07;
    public static String[] A08 = {"F3MsLf6P", "OcoAPMR8U6yTwuATNsSjihct3nuq8KFx", "bdE6GcC1kS6ix1fgAcoyQkC9rv", "V0wqj6Me", "EdnIrf", "cKhO3MBZMfPQ2uYBFx142UbqGZ0vcEvq", "x8zWNoAeDf", "YEiR7yHxtXFy2pC0Q9KvxgBtY"};
    public MC A00;
    public boolean A01;
    public final 3O A02;
    public final SecureRandom A03;
    public final Cipher A04;
    public final SecretKeySpec A05;
    public final boolean A06;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A08;
            if (strArr[2].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[6] = "SFj9nJw9GR";
            strArr2[4] = "liv3w1";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 117);
            i4++;
        }
    }

    public static void A03() {
        A07 = new byte[]{11, 15, 29};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=9; index=11
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A05(HashMap<String, M4> map) throws IOException {
        try {
            3N r1 = this.A02.A03();
            if (this.A00 == null) {
                this.A00 = new MC(r1);
            } else {
                this.A00.A00(r1);
            }
            MC mc = this.A00;
            DataOutputStream dataOutputStream = new DataOutputStream(mc);
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(this.A06 ? 1 : 0);
            if (this.A06) {
                byte[] bArr = new byte[16];
                ((SecureRandom) 4a.A0f(this.A03)).nextBytes(bArr);
                dataOutputStream.write(bArr);
                try {
                    ((Cipher) 4a.A0f(this.A04)).init(1, (Key) 4a.A0f(this.A05), new IvParameterSpec(bArr));
                    dataOutputStream.flush();
                    dataOutputStream = new DataOutputStream(new CipherOutputStream(mc, this.A04));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                    throw new IllegalStateException(e);
                }
            }
            dataOutputStream.writeInt(map.size());
            int iA00 = 0;
            for (M4 m4 : map.values()) {
                A04(m4, dataOutputStream);
                iA00 += A00(m4, 2);
            }
            dataOutputStream.writeInt(iA00);
            this.A02.A06(dataOutputStream);
            4a.A10(null);
        } catch (Throwable th) {
            4a.A10(null);
            throw th;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=13; index=13
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private boolean A06(HashMap<String, M4> map, SparseArray<String> sparseArray) {
        if (!this.A02.A07()) {
            return true;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.A02.A04());
            DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
            int i = dataInputStream.readInt();
            if (i < 0 || i > 2) {
                4a.A10(dataInputStream);
                return false;
            }
            if ((dataInputStream.readInt() & 1) != 0) {
                if (this.A04 == null) {
                    4a.A10(dataInputStream);
                    return false;
                }
                byte[] bArr = new byte[16];
                dataInputStream.readFully(bArr);
                try {
                    this.A04.init(2, (Key) 4a.A0f(this.A05), new IvParameterSpec(bArr));
                    dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.A04));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                    throw new IllegalStateException(e);
                }
            } else if (this.A06) {
                this.A01 = true;
            }
            int i2 = dataInputStream.readInt();
            int iA00 = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                M4 m4A01 = A01(i, dataInputStream);
                map.put(m4A01.A02, m4A01);
                sparseArray.put(m4A01.A01, m4A01.A02);
                iA00 += A00(m4A01, i);
            }
            int i4 = dataInputStream.readInt();
            boolean z = dataInputStream.read() == -1;
            if (i4 == iA00 && z) {
                4a.A10(dataInputStream);
                return true;
            }
            4a.A10(dataInputStream);
            return false;
        } catch (IOException unused) {
            if (0 != 0) {
                4a.A10(null);
            }
            return false;
        } catch (Throwable th) {
            if (0 != 0) {
                4a.A10(null);
            }
            throw th;
        }
    }

    static {
        A03();
    }

    public C0281it(File file, byte[] bArr, boolean z) {
        3M.A08((bArr == null && z) ? false : true);
        Cipher cipherA06 = null;
        SecretKeySpec secretKeySpec = null;
        if (bArr != null) {
            3M.A07(bArr.length == 16);
            try {
                cipherA06 = M6.A06();
                secretKeySpec = new SecretKeySpec(bArr, A02(0, 3, 85));
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            3M.A07(!z);
        }
        this.A06 = z;
        this.A04 = cipherA06;
        this.A05 = secretKeySpec;
        this.A03 = z ? new SecureRandom() : null;
        this.A02 = new 3O(file);
    }

    private int A00(M4 m4, int i) {
        int result = m4.A01;
        int i2 = result * 31;
        int result2 = m4.A02.hashCode();
        int result3 = i2 + result2;
        if (i < 2) {
            long jA00 = M7.A00(m4.A03());
            return (result3 * 31) + ((int) ((jA00 >>> 32) ^ jA00));
        }
        return (result3 * 31) + m4.A03().hashCode();
    }

    private M4 A01(int i, DataInputStream dataInputStream) throws IOException {
        C0280is c0280isA03;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long length = dataInputStream.readLong();
            M9 m9 = new M9();
            M9.A00(m9, length);
            c0280isA03 = C0280is.A03.A05(m9);
        } else {
            c0280isA03 = M6.A03(dataInputStream);
        }
        return new M4(i2, utf, c0280isA03);
    }

    private void A04(M4 m4, DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(m4.A01);
        dataOutputStream.writeUTF(m4.A02);
        M6.A09(m4.A03(), dataOutputStream);
    }

    public final void A5h() {
        this.A02.A05();
    }

    public final boolean A6K() {
        return this.A02.A07();
    }

    public final void AA7(long j) {
    }

    public final void AAj(HashMap<String, M4> map, SparseArray<String> sparseArray) {
        3M.A08(!this.A01);
        if (!A06(map, sparseArray)) {
            map.clear();
            String[] strArr = A08;
            if (strArr[2].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            A08[7] = "LXlnn5Px";
            sparseArray.clear();
            this.A02.A05();
        }
    }

    public final void AEv(M4 m4, boolean z) {
        this.A01 = true;
    }

    public final void AFa(M4 m4) {
        this.A01 = true;
    }

    public final void AJX(HashMap<String, M4> map) throws IOException {
        A05(map);
        this.A01 = false;
    }

    public final void AJY(HashMap<String, M4> map) throws IOException {
        if (!this.A01) {
            return;
        }
        AJX(map);
    }
}
