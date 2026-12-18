package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 3;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_vide = Util.getIntegerCodeForString("vide");
    private static final int TYPE_soun = Util.getIntegerCodeForString("soun");
    private static final int TYPE_text = Util.getIntegerCodeForString("text");
    private static final int TYPE_sbtl = Util.getIntegerCodeForString("sbtl");
    private static final int TYPE_subt = Util.getIntegerCodeForString("subt");
    private static final int TYPE_clcp = Util.getIntegerCodeForString("clcp");
    private static final int TYPE_meta = Util.getIntegerCodeForString("meta");

    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }
    }

    public interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fixedSampleSize;
            return i == 0 ? this.data.readUnsignedIntToInt() : i;
        }

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }
    }

    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return false;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fieldSize;
            if (i == 8) {
                return this.data.readUnsignedByte();
            }
            if (i == 16) {
                return this.data.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & OggPageHeader.MAX_SEGMENT_COUNT;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }
    }

    public static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i, long j, int i2) {
            this.id = i;
            this.duration = j;
            this.rotationDegrees = i2;
        }
    }

    public static final class UnhandledEditListException extends ParserException {
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j2, long j4) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(3, 0, length)] && jArr[Util.constrainValue(jArr.length - 3, 0, length)] < j4 && j4 <= j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i5, String str, boolean z, DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int unsignedIntToInt;
        String str2;
        boolean z2;
        int i7;
        int i8 = i2;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i8 + 8 + 8);
        int i10 = 0;
        if (z) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        int i11 = 2;
        boolean z3 = true;
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i;
        if (iIntValue == Atom.TYPE_enca) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i8, i3);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i6] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        String str3 = "audio/raw";
        if (iIntValue == Atom.TYPE_ac_3) {
            str2 = "audio/ac3";
        } else if (iIntValue == Atom.TYPE_ec_3) {
            str2 = "audio/eac3";
        } else if (iIntValue == Atom.TYPE_dtsc) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == Atom.TYPE_dtsh || iIntValue == Atom.TYPE_dtsl) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == Atom.TYPE_dtse) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == Atom.TYPE_samr) {
            str2 = "audio/3gpp";
        } else if (iIntValue == Atom.TYPE_sawb) {
            str2 = "audio/amr-wb";
        } else if (iIntValue == Atom.TYPE_lpcm || iIntValue == Atom.TYPE_sowt) {
            str2 = "audio/raw";
        } else if (iIntValue == Atom.TYPE__mp3) {
            str2 = "audio/mpeg";
        } else {
            str2 = iIntValue == Atom.TYPE_alac ? "audio/alac" : null;
        }
        String str4 = str2;
        int iIntValue2 = unsignedFixedPoint1616;
        int iIntValue3 = unsignedIntToInt;
        int i12 = position;
        byte[] bArr = null;
        while (i12 - i8 < i3) {
            parsableByteArray.setPosition(i12);
            int i13 = parsableByteArray.readInt();
            Assertions.checkArgument(i13 > 0 ? z3 : i10, "childAtomSize should be positive");
            int i14 = parsableByteArray.readInt();
            int i15 = Atom.TYPE_esds;
            if (i14 != i15) {
                if (z && i14 == Atom.TYPE_wave) {
                    z2 = true;
                } else {
                    if (i14 == Atom.TYPE_dac3) {
                        parsableByteArray.setPosition(i12 + 8);
                        stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i5), str, drmInitData2);
                    } else if (i14 == Atom.TYPE_dec3) {
                        parsableByteArray.setPosition(i12 + 8);
                        stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i5), str, drmInitData2);
                    } else {
                        if (i14 == Atom.TYPE_ddts) {
                            str4 = str4;
                            str3 = str3;
                            drmInitData2 = drmInitData2;
                            i7 = i12;
                            z2 = true;
                            i11 = i11;
                            i10 = i10;
                            stsdData.format = Format.createAudioSampleFormat(Integer.toString(i5), str4, null, -1, -1, iIntValue3, iIntValue2, null, drmInitData2, 0, str);
                            i13 = i13;
                        } else {
                            i7 = i12;
                            str4 = str4;
                            str3 = str3;
                            drmInitData2 = drmInitData2;
                            i11 = i11;
                            i10 = i10;
                            z2 = true;
                            if (i14 == Atom.TYPE_alac) {
                                byte[] bArr2 = new byte[i13];
                                i12 = i7;
                                parsableByteArray.setPosition(i12);
                                parsableByteArray.readBytes(bArr2, i10, i13);
                                bArr = bArr2;
                            }
                        }
                        i12 = i7;
                    }
                    str4 = str4;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    i11 = i11;
                    i10 = i10;
                    z2 = true;
                }
                str4 = str4;
                i12 += i13;
                i10 = i10;
                z3 = z2;
                drmInitData2 = drmInitData2;
                i11 = i11;
                str3 = str3;
                i8 = i2;
            } else {
                z2 = z3;
            }
            int iFindEsdsPosition = i14 == i15 ? i12 : findEsdsPosition(parsableByteArray, i12, i13);
            if (iFindEsdsPosition != -1) {
                Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                str4 = (String) esdsFromParent.first;
                bArr = (byte[]) esdsFromParent.second;
                if ("audio/mp4a-latm".equals(str4)) {
                    Pair aacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                    iIntValue2 = ((Integer) aacAudioSpecificConfig.first).intValue();
                    iIntValue3 = ((Integer) aacAudioSpecificConfig.second).intValue();
                }
            } else {
                str4 = str4;
            }
            i12 += i13;
            i10 = i10;
            z3 = z2;
            drmInitData2 = drmInitData2;
            i11 = i11;
            str3 = str3;
            i8 = i2;
        }
        String str5 = str4;
        String str6 = str3;
        DrmInitData drmInitData3 = drmInitData2;
        int i16 = i11;
        if (stsdData.format != null || str5 == null) {
            return;
        }
        stsdData.format = Format.createAudioSampleFormat(Integer.toString(i5), str5, null, -1, -1, iIntValue3, iIntValue2, str6.equals(str5) ? i16 : -1, bArr != null ? Collections.singletonList(bArr) : null, drmInitData3, 0, str);
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean z) {
        if (z) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_meta) {
                parsableByteArray.setPosition(position);
                return parseMetaAtom(parsableByteArray, position + i);
            }
            parsableByteArray.skipBytes(i - 8);
        }
        return null;
    }

    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i];
        }
    }

    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        int i5 = -1;
        String string = null;
        Integer numValueOf = null;
        int i6 = 0;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i7 = parsableByteArray.readInt();
            int i8 = parsableByteArray.readInt();
            if (i8 == Atom.TYPE_frma) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i8 == Atom.TYPE_schm) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i8 == Atom.TYPE_schi) {
                i5 = i3;
                i6 = i7;
            }
            i3 += i7;
        }
        if (!"cenc".equals(string) && !"cbc1".equals(string) && !"cens".equals(string) && !"cbcs".equals(string)) {
            return null;
        }
        Assertions.checkArgument(numValueOf != null, "frma atom is mandatory");
        Assertions.checkArgument(i5 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i5, i6, string);
        Assertions.checkArgument(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, schiFromParent);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i = 0; i < unsignedIntToInt; i++) {
            jArr[i] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8 + 4);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        int i = parsableByteArray.readInt();
        if (i == TYPE_soun) {
            return 1;
        }
        if (i == TYPE_vide) {
            return 2;
        }
        if (i == TYPE_text || i == TYPE_sbtl || i == TYPE_subt || i == TYPE_clcp) {
            return 3;
        }
        return i == TYPE_meta ? 4 : -1;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static Metadata parseMetaAtom(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_ilst) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i2);
            }
            parsableByteArray.skipBytes(i2 - 8);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_proj) {
                return Arrays.copyOfRange(parsableByteArray.data, i3, i5 + i3);
            }
            i3 += i5;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i5;
        int i6 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i >= i2) {
                return null;
            }
            parsableByteArray.setPosition(i6);
            int i7 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_tenc) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i5 = 0;
                    i3 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i3 = unsignedByte & 15;
                    i5 = (unsignedByte & 240) >> 4;
                }
                boolean z = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i5, i3, bArr);
            }
            i6 += i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x033b */
    /* JADX WARN: Code duplicated, block: B:138:0x033d */
    /* JADX WARN: Code duplicated, block: B:142:0x0349 */
    /* JADX WARN: Code duplicated, block: B:144:0x0354 */
    /* JADX WARN: Code duplicated, block: B:146:0x0372 */
    /* JADX WARN: Code duplicated, block: B:147:0x0374 */
    /* JADX WARN: Code duplicated, block: B:152:0x0383 */
    /* JADX WARN: Code duplicated, block: B:153:0x0385 */
    /* JADX WARN: Code duplicated, block: B:156:0x038a */
    /* JADX WARN: Code duplicated, block: B:157:0x038d */
    /* JADX WARN: Code duplicated, block: B:159:0x0390 */
    /* JADX WARN: Code duplicated, block: B:160:0x0393 */
    /* JADX WARN: Code duplicated, block: B:162:0x0397 */
    /* JADX WARN: Code duplicated, block: B:163:0x0399 */
    /* JADX WARN: Code duplicated, block: B:165:0x039d */
    /* JADX WARN: Code duplicated, block: B:166:0x03a0 */
    /* JADX WARN: Code duplicated, block: B:170:0x03aa */
    /* JADX WARN: Code duplicated, block: B:172:0x03b8 */
    /* JADX WARN: Code duplicated, block: B:174:0x03d7 */
    /* JADX WARN: Code duplicated, block: B:175:0x03eb */
    /* JADX WARN: Code duplicated, block: B:185:0x0417 */
    /* JADX WARN: Code duplicated, block: B:192:0x0454 */
    /* JADX WARN: Code duplicated, block: B:211:0x037e */
    /* JADX WARN: Code duplicated, block: B:213:0x0378 */
    /* JADX WARN: Code duplicated, block: B:214:0x0474 */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:48:0x0103 */
    /* JADX WARN: Code duplicated, block: B:49:0x0105 */
    /* JADX WARN: Code duplicated, block: B:52:0x0123 */
    /* JADX WARN: Code duplicated, block: B:58:0x0140 */
    /* JADX WARN: Code duplicated, block: B:59:0x0145 */
    /* JADX WARN: Code duplicated, block: B:62:0x014f */
    /* JADX WARN: Code duplicated, block: B:63:0x0151 */
    /* JADX WARN: Code duplicated, block: B:66:0x0156 */
    /* JADX WARN: Code duplicated, block: B:68:0x015d */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:80:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae */
    /* JADX WARN: Code duplicated, block: B:83:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:92:0x01ca */
    /* JADX WARN: Code duplicated, block: B:95:0x0211 */
    /* JADX WARN: Code duplicated, block: B:98:0x021f */
    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        boolean z2;
        Track track2;
        String str;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i;
        long[] jArr3;
        int[] iArr3;
        long j;
        long jScaleLargeTimestamp;
        String str2;
        int i2;
        long[] jArr4;
        boolean z3;
        int i3;
        int i5;
        boolean z4;
        int i6;
        long[] jArr5;
        long[] jArr6;
        int[] iArr4;
        boolean z5;
        boolean z6;
        long[] jArr7;
        int[] iArr5;
        int i7;
        int[] iArr6;
        long[] jArr8;
        int i8;
        int i10;
        long[] jArr9;
        long[] jArr10;
        long j2;
        long j4;
        String str3;
        int[] iArr7;
        int[] iArr8;
        int[] iArr9;
        int iBinarySearchCeil;
        int iBinarySearchCeil2;
        int i11;
        int i12;
        long j5;
        int iBinarySearchCeil3;
        boolean z7;
        long[] jArr11;
        int[] iArr10;
        long[] jArr12;
        int[] iArr11;
        int i13;
        long j6;
        long j7;
        int i14;
        int i15;
        int i16;
        int unsignedIntToInt3;
        int i17;
        int i18;
        int i19;
        int unsignedIntToInt4;
        int i20;
        int i21;
        boolean z8;
        int i22;
        boolean z9;
        int nextSampleSize;
        int i23;
        int unsignedIntToInt5;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_co64);
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stsc).data;
        ParsableByteArray parsableByteArray3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stts).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = null;
        ParsableByteArray parsableByteArray5 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray6 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt7 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt8 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray6 != null) {
            parsableByteArray6.setPosition(12);
            unsignedIntToInt = parsableByteArray6.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        int unsignedIntToInt9 = -1;
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt2 = parsableByteArray5.readUnsignedIntToInt();
            unsignedIntToInt9 = unsignedIntToInt2 > 0 ? parsableByteArray5.readUnsignedIntToInt() - 1 : -1;
            if (!stz2SampleSizeBox.isFixedSampleSize() && "audio/raw".equals(track.format.sampleMimeType) && unsignedIntToInt6 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            long j8 = 0;
            if (z2) {
                track2 = track;
                str = TAG;
                int i24 = chunkIterator.length;
                jArr = new long[i24];
                iArr = new int[i24];
                while (chunkIterator.moveNext()) {
                    int i25 = chunkIterator.index;
                    jArr[i25] = chunkIterator.offset;
                    iArr[i25] = chunkIterator.numSamples;
                }
                Format format = track2.format;
                FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format.pcmEncoding, format.channelCount), jArr, iArr, unsignedIntToInt8);
                jArr2 = resultsRechunk.offsets;
                iArr2 = resultsRechunk.sizes;
                i = resultsRechunk.maximumSize;
                jArr3 = resultsRechunk.timestamps;
                iArr3 = resultsRechunk.flags;
                j = resultsRechunk.duration;
            } else {
                jArr11 = new long[sampleCount];
                iArr10 = new int[sampleCount];
                int i26 = unsignedIntToInt2;
                jArr12 = new long[sampleCount];
                iArr11 = new int[sampleCount];
                i13 = unsignedIntToInt8;
                j6 = 0;
                j7 = 0;
                i14 = unsignedIntToInt6;
                i15 = 0;
                i16 = 0;
                unsignedIntToInt3 = 0;
                i17 = 0;
                i18 = 0;
                i19 = i26;
                unsignedIntToInt4 = unsignedIntToInt9;
                i20 = unsignedIntToInt;
                i21 = unsignedIntToInt7;
                while (i15 < sampleCount) {
                    while (i18 == 0) {
                        Assertions.checkState(chunkIterator.moveNext());
                        j7 = chunkIterator.offset;
                        i18 = chunkIterator.numSamples;
                        i14 = i14;
                        i21 = i21;
                    }
                    int i27 = i14;
                    int i28 = i21;
                    if (parsableByteArray6 != null) {
                        while (unsignedIntToInt3 == 0 && i20 > 0) {
                            unsignedIntToInt3 = parsableByteArray6.readUnsignedIntToInt();
                            i17 = parsableByteArray6.readInt();
                            i20--;
                        }
                        unsignedIntToInt3--;
                    }
                    int i29 = i17;
                    jArr11[i15] = j7;
                    nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                    iArr10[i15] = nextSampleSize;
                    if (nextSampleSize > i16) {
                        i16 = nextSampleSize;
                    }
                    jArr12[i15] = j6 + ((long) i29);
                    if (parsableByteArray4 == null) {
                        i23 = 1;
                    } else {
                        i23 = 0;
                    }
                    iArr11[i15] = i23;
                    if (i15 == unsignedIntToInt4) {
                        iArr11[i15] = 1;
                        i19--;
                        if (i19 > 0) {
                            unsignedIntToInt4 = parsableByteArray4.readUnsignedIntToInt() - 1;
                        }
                    }
                    j6 += (long) i13;
                    unsignedIntToInt5 = i28 - 1;
                    if (unsignedIntToInt5 != 0 && i27 > 0) {
                        i27--;
                        unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
                        i13 = parsableByteArray3.readInt();
                    }
                    int i30 = unsignedIntToInt5;
                    j7 += (long) iArr10[i15];
                    i18--;
                    i15++;
                    stz2SampleSizeBox = stz2SampleSizeBox;
                    jArr11 = jArr11;
                    i21 = i30;
                    i17 = i29;
                    i14 = i27;
                }
                int i31 = i14;
                int i32 = i21;
                int i33 = i17;
                long[] jArr13 = jArr11;
                j = j6 + ((long) i33);
                if (unsignedIntToInt3 == 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                Assertions.checkArgument(z8);
                while (i20 > 0) {
                    if (parsableByteArray6.readUnsignedIntToInt() == 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    Assertions.checkArgument(z9);
                    parsableByteArray6.readInt();
                    i20--;
                }
                if (i19 == 0 || i32 != 0) {
                    i22 = i18;
                } else {
                    i22 = i18;
                    if (i22 == 0 && i31 == 0) {
                        track2 = track;
                        str = TAG;
                    }
                    jArr3 = jArr12;
                    iArr2 = iArr10;
                    iArr3 = iArr11;
                    i = i16;
                    jArr2 = jArr13;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                track2 = track;
                sb.append(track2.id);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i19);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i32);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i22);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i31);
                String string = sb.toString();
                str = TAG;
                Log.w(str, string);
                jArr3 = jArr12;
                iArr2 = iArr10;
                iArr3 = iArr11;
                i = i16;
                jArr2 = jArr13;
            }
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
            if (track2.editListDurations != null || gaplessInfoHolder.hasGaplessInfo()) {
                Util.scaleLargeTimestampsInPlace(jArr3, 1000000L, track2.timescale);
                return new TrackSampleTable(track, jArr2, iArr2, i, jArr3, iArr3, jScaleLargeTimestamp);
            }
            long[] jArr14 = track2.editListDurations;
            if (jArr14.length == 1 && track2.type == 1 && jArr3.length >= 2) {
                long j9 = track2.editListMediaTimes[0];
                long jScaleLargeTimestamp2 = j9 + Util.scaleLargeTimestamp(jArr14[0], track2.timescale, track2.movieTimescale);
                str2 = str;
                if (canApplyEditWithGaplessInfo(jArr3, j, j9, jScaleLargeTimestamp2)) {
                    long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j9 - jArr3[0], track2.format.sampleRate, track2.timescale);
                    i2 = i;
                    long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j - jScaleLargeTimestamp2, track2.format.sampleRate, track2.timescale);
                    if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                        gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                        gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                        Util.scaleLargeTimestampsInPlace(jArr3, 1000000L, track2.timescale);
                        return new TrackSampleTable(track, jArr2, iArr2, i2, jArr3, iArr3, jScaleLargeTimestamp);
                    }
                }
                jArr4 = track2.editListDurations;
                if (jArr4.length != 1 && jArr4[0] == 0) {
                    long j10 = track2.editListMediaTimes[0];
                    for (int i34 = 0; i34 < jArr3.length; i34++) {
                        jArr3[i34] = Util.scaleLargeTimestamp(jArr3[i34] - j10, 1000000L, track2.timescale);
                    }
                    return new TrackSampleTable(track, jArr2, iArr2, i2, jArr3, iArr3, Util.scaleLargeTimestamp(j - j10, 1000000L, track2.timescale));
                }
                if (track2.type == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i3 = 0;
                i5 = 0;
                z4 = false;
                i6 = 0;
                while (true) {
                    jArr5 = track2.editListDurations;
                    if (i6 < jArr5.length) {
                        break;
                    }
                    long[] jArr15 = jArr2;
                    int[] iArr12 = iArr2;
                    j5 = track2.editListMediaTimes[i6];
                    if (j5 != -1) {
                        long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr5[i6], track2.timescale, track2.movieTimescale);
                        iBinarySearchCeil3 = Util.binarySearchCeil(jArr3, j5, true, true);
                        int iBinarySearchCeil4 = Util.binarySearchCeil(jArr3, j5 + jScaleLargeTimestamp5, z3, false);
                        i3 += iBinarySearchCeil4 - iBinarySearchCeil3;
                        if (i5 != iBinarySearchCeil3) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        i5 = iBinarySearchCeil4;
                        z4 = z7 | z4;
                    }
                    i6++;
                    jArr2 = jArr15;
                    iArr2 = iArr12;
                }
                jArr6 = jArr2;
                iArr4 = iArr2;
                if (i3 != sampleCount) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z4 | z5;
                if (z6) {
                    jArr7 = new long[i3];
                } else {
                    jArr7 = jArr6;
                }
                if (z6) {
                    iArr5 = new int[i3];
                } else {
                    iArr5 = iArr4;
                }
                if (z6) {
                    i7 = 0;
                } else {
                    i7 = i2;
                }
                if (z6) {
                    iArr6 = new int[i3];
                } else {
                    iArr6 = iArr3;
                }
                jArr8 = new long[i3];
                i8 = 0;
                i10 = 0;
                while (true) {
                    jArr9 = track2.editListDurations;
                    if (i8 < jArr9.length) {
                        return new TrackSampleTable(track, jArr7, iArr5, i7, jArr8, iArr6, Util.scaleLargeTimestamp(j8, 1000000L, track2.timescale));
                    }
                    jArr10 = jArr6;
                    j2 = track2.editListMediaTimes[i8];
                    j4 = jArr9[i8];
                    if (j2 != -1) {
                        int i35 = i7;
                        iArr9 = iArr6;
                        long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(j4, track2.timescale, track2.movieTimescale) + j2;
                        iBinarySearchCeil = Util.binarySearchCeil(jArr3, j2, true, true);
                        iBinarySearchCeil2 = Util.binarySearchCeil(jArr3, jScaleLargeTimestamp6, z3, false);
                        if (z6) {
                            int i36 = iBinarySearchCeil2 - iBinarySearchCeil;
                            System.arraycopy(jArr10, iBinarySearchCeil, jArr7, i10, i36);
                            iArr7 = iArr4;
                            System.arraycopy(iArr7, iBinarySearchCeil, iArr5, i10, i36);
                            iArr8 = iArr9;
                            System.arraycopy(iArr3, iBinarySearchCeil, iArr8, i10, i36);
                        } else {
                            iArr7 = iArr4;
                            iArr8 = iArr9;
                        }
                        if (iBinarySearchCeil >= iBinarySearchCeil2 && (iArr8[i10] & 1) == 0) {
                            Log.w(str2, "Ignoring edit list: edit does not start with a sync sample.");
                            throw new UnhandledEditListException();
                        }
                        i11 = iBinarySearchCeil;
                        i12 = i10;
                        int i37 = i35;
                        while (i11 < iBinarySearchCeil2) {
                            int i38 = iBinarySearchCeil2;
                            String str4 = str2;
                            long j11 = j2;
                            jArr8[i12] = Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(jArr3[i11] - j2, 1000000L, track2.timescale);
                            if (!z6 && iArr5[i12] > i37) {
                                i37 = iArr7[i11];
                            }
                            i12++;
                            i11++;
                            iBinarySearchCeil2 = i38;
                            j2 = j11;
                            str2 = str4;
                        }
                        str3 = str2;
                        i7 = i37;
                        i10 = i12;
                    } else {
                        str3 = str2;
                        iArr7 = iArr4;
                        jArr7 = jArr7;
                        iArr8 = iArr6;
                    }
                    j8 += j4;
                    i8++;
                    jArr6 = jArr10;
                    iArr6 = iArr8;
                    z3 = z3;
                    jArr7 = jArr7;
                    str2 = str3;
                    iArr4 = iArr7;
                }
            } else {
                str2 = str;
            }
            i2 = i;
            jArr4 = track2.editListDurations;
            if (jArr4.length != 1) {
            }
            if (track2.type == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            i3 = 0;
            i5 = 0;
            z4 = false;
            i6 = 0;
            while (true) {
                jArr5 = track2.editListDurations;
                if (i6 < jArr5.length) {
                    break;
                    break;
                }
                long[] jArr16 = jArr2;
                int[] iArr13 = iArr2;
                j5 = track2.editListMediaTimes[i6];
                if (j5 != -1) {
                    long jScaleLargeTimestamp7 = Util.scaleLargeTimestamp(jArr5[i6], track2.timescale, track2.movieTimescale);
                    iBinarySearchCeil3 = Util.binarySearchCeil(jArr3, j5, true, true);
                    int iBinarySearchCeil5 = Util.binarySearchCeil(jArr3, j5 + jScaleLargeTimestamp7, z3, false);
                    i3 += iBinarySearchCeil5 - iBinarySearchCeil3;
                    if (i5 != iBinarySearchCeil3) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    i5 = iBinarySearchCeil5;
                    z4 = z7 | z4;
                }
                i6++;
                jArr2 = jArr16;
                iArr2 = iArr13;
            }
            jArr6 = jArr2;
            iArr4 = iArr2;
            if (i3 != sampleCount) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            if (z6) {
                jArr7 = new long[i3];
            } else {
                jArr7 = jArr6;
            }
            if (z6) {
                iArr5 = new int[i3];
            } else {
                iArr5 = iArr4;
            }
            if (z6) {
                i7 = 0;
            } else {
                i7 = i2;
            }
            if (z6) {
                iArr6 = new int[i3];
            } else {
                iArr6 = iArr3;
            }
            jArr8 = new long[i3];
            i8 = 0;
            i10 = 0;
            while (true) {
                jArr9 = track2.editListDurations;
                if (i8 < jArr9.length) {
                    return new TrackSampleTable(track, jArr7, iArr5, i7, jArr8, iArr6, Util.scaleLargeTimestamp(j8, 1000000L, track2.timescale));
                }
                jArr10 = jArr6;
                j2 = track2.editListMediaTimes[i8];
                j4 = jArr9[i8];
                if (j2 != -1) {
                    int i39 = i7;
                    iArr9 = iArr6;
                    long jScaleLargeTimestamp8 = Util.scaleLargeTimestamp(j4, track2.timescale, track2.movieTimescale) + j2;
                    iBinarySearchCeil = Util.binarySearchCeil(jArr3, j2, true, true);
                    iBinarySearchCeil2 = Util.binarySearchCeil(jArr3, jScaleLargeTimestamp8, z3, false);
                    if (z6) {
                        int i310 = iBinarySearchCeil2 - iBinarySearchCeil;
                        System.arraycopy(jArr10, iBinarySearchCeil, jArr7, i10, i310);
                        iArr7 = iArr4;
                        System.arraycopy(iArr7, iBinarySearchCeil, iArr5, i10, i310);
                        iArr8 = iArr9;
                        System.arraycopy(iArr3, iBinarySearchCeil, iArr8, i10, i310);
                    } else {
                        iArr7 = iArr4;
                        iArr8 = iArr9;
                    }
                    if (iBinarySearchCeil >= iBinarySearchCeil2) {
                    }
                    i11 = iBinarySearchCeil;
                    i12 = i10;
                    int i311 = i39;
                    while (i11 < iBinarySearchCeil2) {
                        int i312 = iBinarySearchCeil2;
                        String str5 = str2;
                        long j12 = j2;
                        jArr8[i12] = Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(jArr3[i11] - j2, 1000000L, track2.timescale);
                        if (!z6) {
                        }
                        i12++;
                        i11++;
                        iBinarySearchCeil2 = i312;
                        j2 = j12;
                        str2 = str5;
                    }
                    str3 = str2;
                    i7 = i311;
                    i10 = i12;
                } else {
                    str3 = str2;
                    iArr7 = iArr4;
                    jArr7 = jArr7;
                    iArr8 = iArr6;
                }
                j8 += j4;
                i8++;
                jArr6 = jArr10;
                iArr6 = iArr8;
                z3 = z3;
                jArr7 = jArr7;
                str2 = str3;
                iArr4 = iArr7;
            }
        } else {
            unsignedIntToInt2 = 0;
        }
        parsableByteArray4 = parsableByteArray5;
        if (!stz2SampleSizeBox.isFixedSampleSize()) {
            z2 = false;
        } else {
            z2 = false;
        }
        long j13 = 0;
        if (z2) {
            jArr11 = new long[sampleCount];
            iArr10 = new int[sampleCount];
            int i210 = unsignedIntToInt2;
            jArr12 = new long[sampleCount];
            iArr11 = new int[sampleCount];
            i13 = unsignedIntToInt8;
            j6 = 0;
            j7 = 0;
            i14 = unsignedIntToInt6;
            i15 = 0;
            i16 = 0;
            unsignedIntToInt3 = 0;
            i17 = 0;
            i18 = 0;
            i19 = i210;
            unsignedIntToInt4 = unsignedIntToInt9;
            i20 = unsignedIntToInt;
            i21 = unsignedIntToInt7;
            while (i15 < sampleCount) {
                while (i18 == 0) {
                    Assertions.checkState(chunkIterator.moveNext());
                    j7 = chunkIterator.offset;
                    i18 = chunkIterator.numSamples;
                    i14 = i14;
                    i21 = i21;
                }
                int i211 = i14;
                int i212 = i21;
                if (parsableByteArray6 != null) {
                    while (unsignedIntToInt3 == 0) {
                        unsignedIntToInt3 = parsableByteArray6.readUnsignedIntToInt();
                        i17 = parsableByteArray6.readInt();
                        i20--;
                    }
                    unsignedIntToInt3--;
                }
                int i213 = i17;
                jArr11[i15] = j7;
                nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                iArr10[i15] = nextSampleSize;
                if (nextSampleSize > i16) {
                    i16 = nextSampleSize;
                }
                jArr12[i15] = j6 + ((long) i213);
                if (parsableByteArray4 == null) {
                    i23 = 1;
                } else {
                    i23 = 0;
                }
                iArr11[i15] = i23;
                if (i15 == unsignedIntToInt4) {
                    iArr11[i15] = 1;
                    i19--;
                    if (i19 > 0) {
                        unsignedIntToInt4 = parsableByteArray4.readUnsignedIntToInt() - 1;
                    }
                }
                j6 += (long) i13;
                unsignedIntToInt5 = i212 - 1;
                if (unsignedIntToInt5 != 0) {
                }
                int i313 = unsignedIntToInt5;
                j7 += (long) iArr10[i15];
                i18--;
                i15++;
                stz2SampleSizeBox = stz2SampleSizeBox;
                jArr11 = jArr11;
                i21 = i313;
                i17 = i213;
                i14 = i211;
            }
            int i314 = i14;
            int i315 = i21;
            int i316 = i17;
            long[] jArr17 = jArr11;
            j = j6 + ((long) i316);
            if (unsignedIntToInt3 == 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            Assertions.checkArgument(z8);
            while (i20 > 0) {
                if (parsableByteArray6.readUnsignedIntToInt() == 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                Assertions.checkArgument(z9);
                parsableByteArray6.readInt();
                i20--;
            }
            if (i19 == 0) {
                i22 = i18;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                track2 = track;
                sb2.append(track2.id);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i19);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i315);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i22);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i314);
                String string2 = sb2.toString();
                str = TAG;
                Log.w(str, string2);
            } else {
                i22 = i18;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Inconsistent stbl box for track ");
                track2 = track;
                sb3.append(track2.id);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(i19);
                sb3.append(", remainingSamplesAtTimestampDelta ");
                sb3.append(i315);
                sb3.append(", remainingSamplesInChunk ");
                sb3.append(i22);
                sb3.append(", remainingTimestampDeltaChanges ");
                sb3.append(i314);
                String string3 = sb3.toString();
                str = TAG;
                Log.w(str, string3);
            }
            jArr3 = jArr12;
            iArr2 = iArr10;
            iArr3 = iArr11;
            i = i16;
            jArr2 = jArr17;
        } else {
            track2 = track;
            str = TAG;
            int i214 = chunkIterator.length;
            jArr = new long[i214];
            iArr = new int[i214];
            while (chunkIterator.moveNext()) {
                int i215 = chunkIterator.index;
                jArr[i215] = chunkIterator.offset;
                iArr[i215] = chunkIterator.numSamples;
            }
            Format format2 = track2.format;
            FixedSampleSizeRechunker.Results resultsRechunk2 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format2.pcmEncoding, format2.channelCount), jArr, iArr, unsignedIntToInt8);
            jArr2 = resultsRechunk2.offsets;
            iArr2 = resultsRechunk2.sizes;
            i = resultsRechunk2.maximumSize;
            jArr3 = resultsRechunk2.timestamps;
            iArr3 = resultsRechunk2.flags;
            j = resultsRechunk2.duration;
        }
        jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
        if (track2.editListDurations != null) {
        }
        Util.scaleLargeTimestampsInPlace(jArr3, 1000000L, track2.timescale);
        return new TrackSampleTable(track, jArr2, iArr2, i, jArr3, iArr3, jScaleLargeTimestamp);
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        parsableByteArray.setPosition(12);
        int i3 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i3);
        for (int i5 = 0; i5 < i3; i5++) {
            int position = parsableByteArray.getPosition();
            int i6 = parsableByteArray.readInt();
            Assertions.checkArgument(i6 > 0, "childAtomSize should be positive");
            int i7 = parsableByteArray.readInt();
            if (i7 == Atom.TYPE_avc1 || i7 == Atom.TYPE_avc3 || i7 == Atom.TYPE_encv || i7 == Atom.TYPE_mp4v || i7 == Atom.TYPE_hvc1 || i7 == Atom.TYPE_hev1 || i7 == Atom.TYPE_s263 || i7 == Atom.TYPE_vp08 || i7 == Atom.TYPE_vp09) {
                parseVideoSampleEntry(parsableByteArray, i7, position, i6, i, i2, drmInitData, stsdData, i5);
            } else if (i7 == Atom.TYPE_mp4a || i7 == Atom.TYPE_enca || i7 == Atom.TYPE_ac_3 || i7 == Atom.TYPE_ec_3 || i7 == Atom.TYPE_dtsc || i7 == Atom.TYPE_dtse || i7 == Atom.TYPE_dtsh || i7 == Atom.TYPE_dtsl || i7 == Atom.TYPE_samr || i7 == Atom.TYPE_sawb || i7 == Atom.TYPE_lpcm || i7 == Atom.TYPE_sowt || i7 == Atom.TYPE__mp3 || i7 == Atom.TYPE_alac) {
                parseAudioSampleEntry(parsableByteArray, i7, position, i6, i, str, z, drmInitData, stsdData, i5);
            } else if (i7 == Atom.TYPE_TTML || i7 == Atom.TYPE_tx3g || i7 == Atom.TYPE_wvtt || i7 == Atom.TYPE_stpp || i7 == Atom.TYPE_c608) {
                parseTextSampleEntry(parsableByteArray, i7, position, i6, i, str, stsdData);
            } else if (i7 == Atom.TYPE_camm) {
                stsdData.format = Format.createSampleFormat(Integer.toString(i), "application/x-camera-motion", null, -1, null);
            }
            parsableByteArray.setPosition(position + i6);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i5, String str, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i != Atom.TYPE_TTML) {
            if (i == Atom.TYPE_tx3g) {
                int i6 = (i3 - 8) - 8;
                byte[] bArr = new byte[i6];
                parsableByteArray.readBytes(bArr, 0, i6);
                listSingletonList = Collections.singletonList(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == Atom.TYPE_wvtt) {
                str2 = "application/x-mp4-vtt";
            } else if (i == Atom.TYPE_stpp) {
                j = 0;
            } else {
                if (i != Atom.TYPE_c608) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        stsdData.format = Format.createTextSampleFormat(Integer.toString(i5), str2, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        boolean z;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i2 = fullAtomVersion == 0 ? 4 : 8;
        int i3 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= i2) {
                z = true;
                break;
            }
            if (parsableByteArray.data[position + i5] != -1) {
                z = false;
                break;
            }
            i5++;
        }
        long j = -9223372036854775807L;
        if (z) {
            parsableByteArray.skipBytes(i2);
        } else {
            long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
            if (unsignedInt != 0) {
                j = unsignedInt;
            }
        }
        parsableByteArray.skipBytes(16);
        int i6 = parsableByteArray.readInt();
        int i7 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i8 = parsableByteArray.readInt();
        int i10 = parsableByteArray.readInt();
        if (i6 == 0 && i7 == 65536 && i8 == -65536 && i10 == 0) {
            i3 = 90;
        } else if (i6 == 0 && i7 == -65536 && i8 == 65536 && i10 == 0) {
            i3 = 270;
        } else if (i6 == -65536 && i7 == 0 && i8 == 0 && i10 == -65536) {
            i3 = 180;
        }
        return new TkhdData(i, j, i3);
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int hdlr = parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data);
        if (hdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        long j2 = j == -9223372036854775807L ? tkhd.duration : j;
        long mvhd = parseMvhd(leafAtom.data);
        long jScaleLargeTimestamp = j2 != -9223372036854775807L ? Util.scaleLargeTimestamp(j2, 1000000L, mvhd) : -9223372036854775807L;
        Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> mdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        StsdData stsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, tkhd.id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z2);
        if (z) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> edts = parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, hdlr, ((Long) mdhd.first).longValue(), mvhd, jScaleLargeTimestamp, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i5, int i6, DrmInitData drmInitData, StsdData stsdData, int i7) throws ParserException {
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i2 + 8 + 8);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        String str = null;
        int iIntValue = i;
        if (iIntValue == Atom.TYPE_encv) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i2, i3);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i7] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        int i8 = -1;
        List listSingletonList = null;
        byte[] projFromParent = null;
        float paspFromParent = 1.0f;
        boolean z = false;
        while (position - i2 < i3) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i10 = parsableByteArray.readInt();
            if (i10 == 0 && parsableByteArray.getPosition() - i2 == i3) {
                break;
            }
            Assertions.checkArgument(i10 > 0, "childAtomSize should be positive");
            int i11 = parsableByteArray.readInt();
            if (i11 == Atom.TYPE_avcC) {
                Assertions.checkState(str == null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listSingletonList = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    paspFromParent = avcConfig.pixelWidthAspectRatio;
                }
                str = "video/avc";
            } else if (i11 == Atom.TYPE_hvcC) {
                Assertions.checkState(str == null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listSingletonList = hevcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                str = "video/hevc";
            } else if (i11 == Atom.TYPE_vpcC) {
                Assertions.checkState(str == null);
                str = iIntValue == Atom.TYPE_vp08 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
            } else if (i11 == Atom.TYPE_d263) {
                Assertions.checkState(str == null);
                str = "video/3gpp";
            } else if (i11 == Atom.TYPE_esds) {
                Assertions.checkState(str == null);
                Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                str = (String) esdsFromParent.first;
                listSingletonList = Collections.singletonList((byte[]) esdsFromParent.second);
            } else if (i11 == Atom.TYPE_pasp) {
                paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                z = true;
            } else if (i11 == Atom.TYPE_sv3d) {
                projFromParent = parseProjFromParent(parsableByteArray, position2, i10);
            } else if (i11 == Atom.TYPE_st3d) {
                int unsignedByte = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(3);
                if (unsignedByte == 0) {
                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (unsignedByte2 == 0) {
                        i8 = 0;
                    } else if (unsignedByte2 == 1) {
                        i8 = 1;
                    } else if (unsignedByte2 == 2) {
                        i8 = 2;
                    } else if (unsignedByte2 == 3) {
                        i8 = 3;
                    }
                }
            }
            position += i10;
        }
        if (str == null) {
            return;
        }
        stsdData.format = Format.createVideoSampleFormat(Integer.toString(i5), str, null, -1, -1, unsignedShort, unsignedShort2, -1.0f, listSingletonList, i6, paspFromParent, projFromParent, i8, null, drmInitData2);
    }

    private AtomParsers() {
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i, int i2) {
        boolean z;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            if (i3 > 0) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_esds) {
                return position;
            }
            position += i3;
        }
        return -1;
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (unsignedByte & 127);
        }
        return i;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i, int i2) {
        boolean z;
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            if (i3 > 0) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_sinf && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i3)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i3;
        }
        return null;
    }
}
