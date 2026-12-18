package s3;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import o3.h;

/* JADX INFO: compiled from: EbmlProcessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface b {
    void a(int i, int i2, h hVar) throws InterruptedException, IOException;

    void endMasterElement(int i) throws ParserException;

    void floatElement(int i, double d) throws ParserException;

    int getElementType(int i);

    void integerElement(int i, long j2) throws ParserException;

    boolean isLevel1Element(int i);

    void startMasterElement(int i, long j2, long j4) throws ParserException;

    void stringElement(int i, String str) throws ParserException;
}
