package c4;

import a4.c;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import e5.h0;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m3.e;

/* JADX INFO: compiled from: IcyDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a implements a4.a {
    public static final Pattern c = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder a = Charset.forName(Key.STRING_CHARSET_NAME).newDecoder();
    public final CharsetDecoder b = Charset.forName("ISO-8859-1").newDecoder();

    @Override // a4.a
    public Metadata a(c cVar) {
        ByteBuffer byteBuffer = (ByteBuffer) e5.a.e(((e) cVar).b);
        String strB = b(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strB == null) {
            return new Metadata(new Metadata.Entry[]{new IcyInfo(bArr, null, null)});
        }
        Matcher matcher = c.matcher(strB);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strB0 = h0.B0(matcher.group(1));
            String strGroup = matcher.group(2);
            strB0.hashCode();
            if (strB0.equals("streamurl")) {
                str2 = strGroup;
            } else if (strB0.equals("streamtitle")) {
                str = strGroup;
            }
        }
        return new Metadata(new Metadata.Entry[]{new IcyInfo(bArr, str, str2)});
    }

    @Nullable
    public final String b(ByteBuffer byteBuffer) {
        try {
            String string = this.a.decode(byteBuffer).toString();
            this.a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.a.reset();
            byteBuffer.rewind();
            try {
                return this.b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }
}
