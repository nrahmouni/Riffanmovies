package org.fourthline.cling.model.types;

/* JADX INFO: compiled from: UnsignedIntegerTwoBytes.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d extends UnsignedVariableInteger {
    public d(long j2) throws NumberFormatException {
        super(j2);
    }

    public d(String str) throws NumberFormatException {
        super(str);
    }

    public UnsignedVariableInteger.Bits a() {
        return UnsignedVariableInteger.Bits.SIXTEEN;
    }
}
