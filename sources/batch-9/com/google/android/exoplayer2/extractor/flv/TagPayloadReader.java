package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import e5.r;
import o3.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class TagPayloadReader {
    public final u a;

    public abstract boolean b(r rVar) throws ParserException;

    public abstract boolean c(r rVar, long j) throws ParserException;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    public TagPayloadReader(u uVar) {
        this.a = uVar;
    }

    public final boolean a(r rVar, long j) throws ParserException {
        if (b(rVar) && c(rVar, j)) {
            return true;
        }
        return false;
    }
}
