package org.fourthline.cling.model.types;

/* JADX INFO: compiled from: UnsignedIntegerFourBytes.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class b extends UnsignedVariableInteger {
    public b(long j2) throws NumberFormatException {
        super(j2);
    }

    public b(String str) throws NumberFormatException {
        super(str);
    }

    public UnsignedVariableInteger.Bits a() {
        return UnsignedVariableInteger.Bits.THIRTYTWO;
    }
}
