package xe;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.r2;
import io.bidmachine.media3.common.util.ParsableByteArray;

/* JADX INFO: compiled from: ListChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e implements a {
    public final ImmutableList<a> children;
    private final int type;

    public static e parseFrom(int i, ParsableByteArray parsableByteArray) {
        ImmutableList.a aVar = new ImmutableList.a();
        int iLimit = parsableByteArray.limit();
        int trackType = -2;
        while (parsableByteArray.bytesLeft() > 8) {
            int littleEndianInt = parsableByteArray.readLittleEndianInt();
            int position = parsableByteArray.getPosition() + parsableByteArray.readLittleEndianInt();
            parsableByteArray.setLimit(position);
            a from = littleEndianInt == 1414744396 ? parseFrom(parsableByteArray.readLittleEndianInt(), parsableByteArray) : createBox(littleEndianInt, trackType, parsableByteArray);
            if (from != null) {
                if (from.getType() == 1752331379) {
                    trackType = ((c) from).getTrackType();
                }
                aVar.i(from);
            }
            parsableByteArray.setPosition(position);
            parsableByteArray.setLimit(iLimit);
        }
        return new e(i, aVar.m());
    }

    @Nullable
    public <T extends a> T getChild(Class<T> cls) {
        r2 it = this.children.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    @Override // xe.a
    public int getType() {
        return this.type;
    }

    private e(int i, ImmutableList<a> immutableList) {
        this.type = i;
        this.children = immutableList;
    }

    @Nullable
    private static a createBox(int i, int i2, ParsableByteArray parsableByteArray) {
        switch (i) {
            case 1718776947:
                return f.parseFrom(i2, parsableByteArray);
            case 1751742049:
                return b.parseFrom(parsableByteArray);
            case 1752331379:
                return c.parseFrom(parsableByteArray);
            case 1852994675:
                return g.parseFrom(parsableByteArray);
            default:
                return null;
        }
    }
}
