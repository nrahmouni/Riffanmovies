package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import jh.d;
import jh.n;
import jh.s;
import jh.w;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Options extends d<ByteString> implements RandomAccess {
    public static final Companion Companion = new Companion(null);
    private final ByteString[] byteStrings;
    private final int[] trie;

    /* JADX INFO: compiled from: Options.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j2, Buffer buffer, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            companion.buildTrieRecursive((i4 & 1) != 0 ? 0L : j2, buffer, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final void buildTrieRecursive(long j2, Buffer buffer, int i, List<? extends ByteString> list, int i2, int i3, List<Integer> list2) {
            int i4;
            int i5;
            int i6;
            int i7;
            int i8 = i;
            if (!(i2 < i3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (i2 < i3) {
                int i9 = i2;
                while (true) {
                    int i10 = i9 + 1;
                    if (!(list.get(i9).size() >= i8)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (i10 >= i3) {
                        break;
                    } else {
                        i9 = i10;
                    }
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            int i11 = -1;
            if (i8 == byteString.size()) {
                int iIntValue = list2.get(i2).intValue();
                int i12 = i2 + 1;
                ByteString byteString3 = list.get(i12);
                i4 = i12;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (byteString.getByte(i8) == byteString2.getByte(i8)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                if (i8 < iMin) {
                    int i13 = i8;
                    i6 = 0;
                    while (true) {
                        int i14 = i13 + 1;
                        if (byteString.getByte(i13) != byteString2.getByte(i13)) {
                            break;
                        }
                        i6++;
                        if (i14 >= iMin) {
                            break;
                        } else {
                            i13 = i14;
                        }
                    }
                } else {
                    i6 = 0;
                }
                long intCount = j2 + getIntCount(buffer) + ((long) 2) + ((long) i6) + 1;
                buffer.writeInt(-i6);
                buffer.writeInt(i5);
                int i15 = i8 + i6;
                if (i8 < i15) {
                    while (true) {
                        int i16 = i8 + 1;
                        buffer.writeInt(byteString.getByte(i8) & 255);
                        if (i16 >= i15) {
                            break;
                        } else {
                            i8 = i16;
                        }
                    }
                }
                if (i4 + 1 == i3) {
                    if (!(i15 == list.get(i4).size())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    buffer.writeInt(list2.get(i4).intValue());
                    return;
                } else {
                    Buffer buffer2 = new Buffer();
                    buffer.writeInt(((int) (getIntCount(buffer2) + intCount)) * (-1));
                    buildTrieRecursive(intCount, buffer2, i15, list, i4, i3, list2);
                    buffer.writeAll(buffer2);
                    return;
                }
            }
            int i17 = i4 + 1;
            int i18 = 1;
            if (i17 < i3) {
                while (true) {
                    int i19 = i17 + 1;
                    if (list.get(i17 - 1).getByte(i8) != list.get(i17).getByte(i8)) {
                        i18++;
                    }
                    if (i19 >= i3) {
                        break;
                    } else {
                        i17 = i19;
                    }
                }
            }
            long intCount2 = j2 + getIntCount(buffer) + ((long) 2) + ((long) (i18 * 2));
            buffer.writeInt(i18);
            buffer.writeInt(i5);
            if (i4 < i3) {
                int i20 = i4;
                while (true) {
                    int i21 = i20 + 1;
                    byte b = list.get(i20).getByte(i8);
                    if (i20 == i4 || b != list.get(i20 - 1).getByte(i8)) {
                        buffer.writeInt(b & 255);
                    }
                    if (i21 >= i3) {
                        break;
                    } else {
                        i20 = i21;
                    }
                }
            }
            Buffer buffer3 = new Buffer();
            while (i4 < i3) {
                byte b2 = list.get(i4).getByte(i8);
                int i22 = i4 + 1;
                if (i22 >= i3) {
                    i7 = i3;
                    break;
                }
                int i23 = i22;
                while (true) {
                    int i24 = i23 + 1;
                    if (b2 != list.get(i23).getByte(i8)) {
                        i7 = i23;
                        break;
                    } else {
                        if (i24 >= i3) {
                            i7 = i3;
                            break;
                        }
                        i23 = i24;
                    }
                }
                if (i22 == i7 && i8 + 1 == list.get(i4).size()) {
                    buffer.writeInt(list2.get(i4).intValue());
                } else {
                    buffer.writeInt(((int) (intCount2 + getIntCount(buffer3))) * i11);
                    buildTrieRecursive(intCount2, buffer3, i8 + 1, list, i4, i7, list2);
                }
                buffer3 = buffer3;
                i4 = i7;
                i11 = -1;
            }
            buffer.writeAll(buffer3);
        }

        public final Options of(ByteString... byteStringArr) {
            p.g(byteStringArr, "byteStrings");
            int i = 0;
            i iVar = null;
            if (byteStringArr.length == 0) {
                return new Options(new ByteString[0], new int[]{0, -1}, iVar);
            }
            List listZ = n.Z(byteStringArr);
            w.u(listZ);
            ArrayList arrayList = new ArrayList(byteStringArr.length);
            for (ByteString byteString : byteStringArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Integer[] numArr = (Integer[]) array;
            List listM = s.m(Arrays.copyOf(numArr, numArr.length));
            int length = byteStringArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                listM.set(s.g(listZ, byteStringArr[i2], 0, 0, 6, null), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (!(((ByteString) listZ.get(0)).size() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i4 = 0;
            while (i4 < listZ.size()) {
                ByteString byteString2 = (ByteString) listZ.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < listZ.size()) {
                    ByteString byteString3 = (ByteString) listZ.get(i6);
                    if (!byteString3.startsWith(byteString2)) {
                        break;
                    }
                    if (!(byteString3.size() != byteString2.size())) {
                        throw new IllegalArgumentException(p.p("duplicate option: ", byteString3).toString());
                    }
                    if (((Number) listM.get(i6)).intValue() > ((Number) listM.get(i4)).intValue()) {
                        listZ.remove(i6);
                        listM.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            Buffer buffer = new Buffer();
            buildTrieRecursive$default(this, 0L, buffer, 0, listZ, 0, 0, listM, 53, null);
            int[] iArr = new int[(int) getIntCount(buffer)];
            while (!buffer.exhausted()) {
                iArr[i] = buffer.readInt();
                i++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStringArr, byteStringArr.length);
            p.f(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
            return new Options((ByteString[]) objArrCopyOf, iArr, iVar);
        }

        private final long getIntCount(Buffer buffer) {
            return buffer.size() / ((long) 4);
        }
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, i iVar) {
        this(byteStringArr, iArr);
    }

    public static final Options of(ByteString... byteStringArr) {
        return Companion.of(byteStringArr);
    }

    @Override // java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return contains((ByteString) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains((Object) byteString);
    }

    @Override // java.util.List
    public ByteString get(int i) {
        return this.byteStrings[i];
    }

    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }

    public int getSize() {
        return this.byteStrings.length;
    }

    public final int[] getTrie$okio() {
        return this.trie;
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf((Object) byteString);
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf((Object) byteString);
    }
}
