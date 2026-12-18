package io.bidmachine.media3.extractor.mp4;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import ff.l;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Metadata;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.ParsableBitArray;
import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.container.MdtaMetadataEntry;
import io.bidmachine.media3.container.Mp4LocationData;
import io.bidmachine.media3.container.Mp4TimestampData;
import io.bidmachine.media3.extractor.AacUtil;
import io.bidmachine.media3.extractor.Ac3Util;
import io.bidmachine.media3.extractor.Ac4Util;
import io.bidmachine.media3.extractor.AvcConfig;
import io.bidmachine.media3.extractor.DolbyVisionConfig;
import io.bidmachine.media3.extractor.ExtractorUtil;
import io.bidmachine.media3.extractor.GaplessInfoHolder;
import io.bidmachine.media3.extractor.HevcConfig;
import io.bidmachine.media3.extractor.OpusUtil;
import io.bidmachine.media3.extractor.VorbisUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: AtomParsers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class a {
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
            int i2 = this.index + 1;
            this.index = i2;
            if (i2 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i4 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i4;
                this.nextSamplesPerChunkChangeIndex = i4 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }

        public a(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) throws ParserException {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.media3.extractor.mp4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class C0008b {
        private final long bitrate;
        private final byte[] initializationData;
        private final String mimeType;
        private final long peakBitrate;

        public C0008b(String str, byte[] bArr, long j, long j2) {
            this.mimeType = str;
            this.initializationData = bArr;
            this.bitrate = j;
            this.peakBitrate = j2;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public interface c {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class e implements c {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        @Override // io.bidmachine.media3.extractor.mp4.b.c
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // io.bidmachine.media3.extractor.mp4.b.c
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // io.bidmachine.media3.extractor.mp4.b.c
        public int readNextSampleSize() {
            int i2 = this.fixedSampleSize;
            return i2 == -1 ? this.data.readUnsignedIntToInt() : i2;
        }

        public e(io.bidmachine.media3.extractor.mp4.a.b bVar, Format format) {
            ParsableByteArray parsableByteArray = bVar.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if ("audio/raw".equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w(b.TAG, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class f implements c {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        @Override // io.bidmachine.media3.extractor.mp4.b.c
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // io.bidmachine.media3.extractor.mp4.b.c
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // io.bidmachine.media3.extractor.mp4.b.c
        public int readNextSampleSize() {
            int i2 = this.fieldSize;
            if (i2 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i2 == 16) {
                return this.data.readUnsignedShort();
            }
            int i4 = this.sampleIndex;
            this.sampleIndex = i4 + 1;
            if (i4 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }

        public f(io.bidmachine.media3.extractor.mp4.a.b bVar) {
            ParsableByteArray parsableByteArray = bVar.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class g {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public g(int i2, long j, int i4) {
            this.id = i2;
            this.duration = j;
            this.rotationDegrees = i4;
        }
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    private static boolean canTrimSamplesWithTimestampChange(int i2) {
        return i2 != 1;
    }

    private static int getTrackTypeForHdlr(int i2) {
        if (i2 == TYPE_soun) {
            return 1;
        }
        if (i2 == TYPE_vide) {
            return 2;
        }
        if (i2 == TYPE_text || i2 == TYPE_sbtl || i2 == TYPE_subt || i2 == TYPE_clcp) {
            return 3;
        }
        return i2 == 1835365473 ? 5 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008b */
    /* JADX WARN: Code duplicated, block: B:86:0x013e */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i2, int i4, int i5, int i7, String str, boolean z, @Nullable DrmInitData drmInitData, d dVar, int i8) throws ParserException {
        int unsignedShort;
        int unsignedShort2;
        int unsignedFixedPoint1616;
        int i9;
        int i10;
        char c2;
        int i11;
        int i12 = i4;
        int i13 = i5;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i12 + 8 + 8);
        if (z) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            parsableByteArray.setPosition(parsableByteArray.getPosition() - 4);
            i9 = parsableByteArray.readInt();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            i10 = -1;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedShort2 = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(4);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            int unsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
            boolean z2 = (unsignedIntToInt2 & 1) != 0;
            boolean z3 = (unsignedIntToInt2 & 2) != 0;
            if (z2) {
                if (unsignedIntToInt == 32) {
                    i10 = 4;
                } else {
                    i10 = -1;
                }
            } else if (unsignedIntToInt == 8) {
                i10 = 3;
            } else if (unsignedIntToInt == 16) {
                i10 = z3 ? 268435456 : 2;
            } else if (unsignedIntToInt == 24) {
                i10 = z3 ? 1342177280 : 21;
            } else if (unsignedIntToInt == 32) {
                i10 = z3 ? 1610612736 : 22;
            } else {
                i10 = -1;
            }
            parsableByteArray.skipBytes(8);
            i9 = 0;
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i2;
        if (iIntValue == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i12, i13);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                dVar.trackEncryptionBoxes[i8] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str2 = "audio/mhm1";
        String str3 = "audio/raw";
        if (iIntValue == 1633889587) {
            str3 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str3 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str3 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str3 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str3 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str3 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str3 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str3 = "audio/3gpp";
        } else if (iIntValue == 1935767394) {
            str3 = "audio/amr-wb";
        } else if (iIntValue == 1936684916) {
            i10 = 2;
        } else if (iIntValue == 1953984371) {
            i10 = 268435456;
        } else if (iIntValue == 1819304813) {
            if (i10 == -1) {
                i10 = 2;
            }
        } else if (iIntValue == 778924082 || iIntValue == 778924083) {
            str3 = "audio/mpeg";
        } else if (iIntValue == 1835557169) {
            str3 = "audio/mha1";
        } else if (iIntValue == 1835560241) {
            str3 = "audio/mhm1";
        } else if (iIntValue == 1634492771) {
            str3 = "audio/alac";
        } else if (iIntValue == 1634492791) {
            str3 = "audio/g711-alaw";
        } else if (iIntValue == 1970037111) {
            str3 = "audio/g711-mlaw";
        } else if (iIntValue == 1332770163) {
            str3 = "audio/opus";
        } else if (iIntValue == 1716281667) {
            str3 = "audio/flac";
        } else {
            str3 = iIntValue == 1835823201 ? "audio/true-hd" : null;
        }
        int i14 = i10;
        String str4 = str3;
        List listOf = null;
        String str5 = null;
        C0008b esdsFromParent = null;
        while (position - i12 < i13) {
            parsableByteArray.setPosition(position);
            int i15 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i15 > 0, "childAtomSize must be positive");
            int i16 = parsableByteArray.readInt();
            if (i16 == 1835557187) {
                parsableByteArray.setPosition(position + 8);
                parsableByteArray.skipBytes(1);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(1);
                if (Objects.equals(str4, str2)) {
                    i11 = 0;
                    str5 = String.format("mhm1.%02X", Integer.valueOf(unsignedByte));
                } else {
                    i11 = 0;
                    str5 = String.format("mha1.%02X", Integer.valueOf(unsignedByte));
                }
                int unsignedShort3 = parsableByteArray.readUnsignedShort();
                byte[] bArr = new byte[unsignedShort3];
                parsableByteArray.readBytes(bArr, i11, unsignedShort3);
                listOf = listOf == null ? ImmutableList.of((Object) bArr) : ImmutableList.of((Object) bArr, listOf.get(i11));
            } else {
                str2 = str2;
                if (i16 == 1835557200) {
                    parsableByteArray.setPosition(position + 8);
                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (unsignedByte2 > 0) {
                        byte[] bArr2 = new byte[unsignedByte2];
                        parsableByteArray.readBytes(bArr2, 0, unsignedByte2);
                        listOf = listOf == null ? ImmutableList.of((Object) bArr2) : ImmutableList.of(listOf.get(0), (Object) bArr2);
                    }
                } else {
                    if (i16 == 1702061171 || (z && i16 == 2002876005)) {
                        int iFindBoxPosition = i16 == 1702061171 ? position : findBoxPosition(parsableByteArray, io.bidmachine.media3.extractor.mp4.a.TYPE_esds, position, i15);
                        if (iFindBoxPosition != -1) {
                            esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                            str4 = esdsFromParent.mimeType;
                            byte[] bArr3 = esdsFromParent.initializationData;
                            if (bArr3 != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listOf = VorbisUtil.parseVorbisCsdFromEsdsInitializationData(bArr3);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr3);
                                        int i17 = audioSpecificConfig.sampleRateHz;
                                        int i18 = audioSpecificConfig.channelCount;
                                        str5 = audioSpecificConfig.codecs;
                                        unsignedFixedPoint1616 = i17;
                                        unsignedShort2 = i18;
                                    }
                                    listOf = ImmutableList.of((Object) bArr3);
                                }
                            }
                        }
                    } else {
                        if (i16 == 1684103987) {
                            parsableByteArray.setPosition(position + 8);
                            dVar.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i7), str, drmInitDataCopyWithSchemeType);
                        } else if (i16 == 1684366131) {
                            parsableByteArray.setPosition(position + 8);
                            dVar.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i7), str, drmInitDataCopyWithSchemeType);
                        } else if (i16 == 1684103988) {
                            parsableByteArray.setPosition(position + 8);
                            dVar.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i7), str, drmInitDataCopyWithSchemeType);
                        } else if (i16 == 1684892784) {
                            if (i9 <= 0) {
                                throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i9, null);
                            }
                            unsignedFixedPoint1616 = i9;
                            unsignedShort2 = 2;
                        } else if (i16 == 1684305011 || i16 == 1969517683) {
                            c2 = 24931;
                            dVar.format = new Format.Builder().setId(i7).setSampleMimeType(str4).setChannelCount(unsignedShort2).setSampleRate(unsignedFixedPoint1616).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                        } else if (i16 == 1682927731) {
                            int i19 = i15 - 8;
                            byte[] bArr4 = opusMagic;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i19);
                            parsableByteArray.setPosition(position + 8);
                            parsableByteArray.readBytes(bArrCopyOf, bArr4.length, i19);
                            listOf = OpusUtil.buildInitializationData(bArrCopyOf);
                        } else if (i16 == 1684425825) {
                            int i20 = i15 - 12;
                            byte[] bArr5 = new byte[i20 + 4];
                            bArr5[0] = 102;
                            bArr5[1] = 76;
                            bArr5[2] = 97;
                            bArr5[3] = 67;
                            parsableByteArray.setPosition(position + 12);
                            parsableByteArray.readBytes(bArr5, 4, i20);
                            listOf = ImmutableList.of((Object) bArr5);
                        } else {
                            c2 = 24931;
                            if (i16 == 1634492771) {
                                int i21 = i15 - 12;
                                byte[] bArr6 = new byte[i21];
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr6, 0, i21);
                                Pair alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr6);
                                int iIntValue2 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                unsignedShort2 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                listOf = ImmutableList.of((Object) bArr6);
                                unsignedFixedPoint1616 = iIntValue2;
                            }
                        }
                        c2 = 24931;
                    }
                    position += i15;
                    i12 = i4;
                    i13 = i5;
                    str2 = str2;
                }
            }
            position += i15;
            i12 = i4;
            i13 = i5;
            str2 = str2;
        }
        if (dVar.format != null || str4 == null) {
            return;
        }
        Format.Builder language = new Format.Builder().setId(i7).setSampleMimeType(str4).setCodecs(str5).setChannelCount(unsignedShort2).setSampleRate(unsignedFixedPoint1616).setPcmEncoding(i14).setInitializationData(listOf).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str);
        if (esdsFromParent != null) {
            language.setAverageBitrate(Ints.m(esdsFromParent.bitrate)).setPeakBitrate(Ints.m(esdsFromParent.peakBitrate));
        }
        dVar.format = language.build();
    }

    public static List<l> parseTraks(io.bidmachine.media3.extractor.mp4.a.C0007a c0007a, GaplessInfoHolder gaplessInfoHolder, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2, k5.e<Track, Track> eVar) throws ParserException {
        Track track;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < c0007a.containerChildren.size(); i2++) {
            io.bidmachine.media3.extractor.mp4.a.C0007a c0007a2 = c0007a.containerChildren.get(i2);
            if (c0007a2.type == 1953653099 && (track = (Track) eVar.apply(parseTrak(c0007a2, (io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_mvhd)), j, drmInitData, z, z2))) != null) {
                arrayList.add(parseStbl(track, (io.bidmachine.media3.extractor.mp4.a.C0007a) Assertions.checkNotNull(((io.bidmachine.media3.extractor.mp4.a.C0007a) Assertions.checkNotNull(((io.bidmachine.media3.extractor.mp4.a.C0007a) Assertions.checkNotNull(c0007a2.getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_mdia))).getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_minf))).getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i2, int i4, int i5, int i7, int i8, @Nullable DrmInitData drmInitData, d dVar, int i9) throws ParserException {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = i4;
        int i15 = i5;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        d dVar2 = dVar;
        int i16 = 8;
        parsableByteArray.setPosition(i14 + 8 + 8);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i2;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i14, i15);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                dVar2.trackEncryptionBoxes[i9] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str2 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float paspFromParent = 1.0f;
        List listOf = null;
        String str3 = null;
        byte[] projFromParent = null;
        int i17 = -1;
        int i18 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i19 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBuffer = null;
        C0008b esdsFromParent = null;
        boolean z = false;
        String str4 = str;
        int i20 = position;
        int i21 = 8;
        while (i20 - i14 < i15) {
            parsableByteArray.setPosition(i20);
            int position2 = parsableByteArray.getPosition();
            int i22 = parsableByteArray.readInt();
            if (i22 == 0 && parsableByteArray.getPosition() - i14 == i15) {
                break;
            }
            ExtractorUtil.checkContainerInput(i22 > 0, "childAtomSize must be positive");
            int i23 = parsableByteArray.readInt();
            if (i23 == 1635148611) {
                ExtractorUtil.checkContainerInput(str4 == null, null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                List list = avcConfig.initializationData;
                dVar2.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    paspFromParent = avcConfig.pixelWidthHeightRatio;
                }
                String str5 = avcConfig.codecs;
                int i24 = avcConfig.maxNumReorderFrames;
                int i25 = avcConfig.colorSpace;
                int i26 = avcConfig.colorRange;
                int i27 = avcConfig.colorTransfer;
                int i28 = avcConfig.bitdepthLuma;
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                i18 = i24;
                iIsoColorPrimariesToColorSpace = i25;
                i19 = i26;
                iIsoTransferCharacteristicsToColorTransfer = i27;
                str4 = "video/avc";
                listOf = list;
                str3 = str5;
                i21 = avcConfig.bitdepthChroma;
                i16 = i28;
            } else {
                if (i23 == 1752589123) {
                    ExtractorUtil.checkContainerInput(str4 == null, null);
                    parsableByteArray.setPosition(position2 + 8);
                    HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                    List list2 = hevcConfig.initializationData;
                    dVar2.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    if (!z) {
                        paspFromParent = hevcConfig.pixelWidthHeightRatio;
                    }
                    int i29 = hevcConfig.maxNumReorderPics;
                    String str6 = hevcConfig.codecs;
                    int i30 = hevcConfig.colorSpace;
                    listOf = list2;
                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                    i18 = i29;
                    iIsoColorPrimariesToColorSpace = i30;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i19 = hevcConfig.colorRange;
                    iIsoTransferCharacteristicsToColorTransfer = hevcConfig.colorTransfer;
                    str4 = "video/hevc";
                    i16 = hevcConfig.bitdepthLuma;
                    str3 = str6;
                    i21 = hevcConfig.bitdepthChroma;
                } else {
                    if (i23 == 1685480259 || i23 == 1685485123) {
                        drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                        i10 = i16;
                        i11 = i21;
                        iIntValue = iIntValue;
                        str2 = str2;
                        i12 = iIsoColorPrimariesToColorSpace;
                        i13 = iIsoTransferCharacteristicsToColorTransfer;
                        DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                        if (dolbyVisionConfig != null) {
                            str4 = "video/dolby-vision";
                            str3 = dolbyVisionConfig.codecs;
                        }
                    } else if (i23 == 1987076931) {
                        ExtractorUtil.checkContainerInput(str4 == null, null);
                        String str7 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                        parsableByteArray.setPosition(position2 + 12);
                        parsableByteArray.skipBytes(2);
                        int unsignedByte = parsableByteArray.readUnsignedByte();
                        i16 = unsignedByte >> 4;
                        boolean z2 = (unsignedByte & 1) != 0;
                        int unsignedByte2 = parsableByteArray.readUnsignedByte();
                        int unsignedByte3 = parsableByteArray.readUnsignedByte();
                        iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedByte2);
                        i19 = z2 ? 1 : 2;
                        iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedByte3);
                        str4 = str7;
                        i21 = i16;
                    } else if (i23 == 1635135811) {
                        int i31 = i22 - 8;
                        byte[] bArr = new byte[i31];
                        parsableByteArray.readBytes(bArr, 0, i31);
                        listOf = ImmutableList.of((Object) bArr);
                        parsableByteArray.setPosition(position2 + 8);
                        ColorInfo av1c = parseAv1c(parsableByteArray);
                        int i32 = av1c.lumaBitdepth;
                        i21 = av1c.chromaBitdepth;
                        int i33 = av1c.colorSpace;
                        int i34 = av1c.colorRange;
                        str4 = "video/av01";
                        iIsoTransferCharacteristicsToColorTransfer = av1c.colorTransfer;
                        i16 = i32;
                        drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                        iIsoColorPrimariesToColorSpace = i33;
                        i19 = i34;
                    } else {
                        if (i23 == 1668050025) {
                            ByteBuffer byteBufferAllocateHdrStaticInfo = byteBuffer == null ? allocateHdrStaticInfo() : byteBuffer;
                            byteBufferAllocateHdrStaticInfo.position(21);
                            byteBufferAllocateHdrStaticInfo.putShort(parsableByteArray.readShort());
                            byteBufferAllocateHdrStaticInfo.putShort(parsableByteArray.readShort());
                            byteBuffer = byteBufferAllocateHdrStaticInfo;
                        } else if (i23 == 1835295606) {
                            ByteBuffer byteBufferAllocateHdrStaticInfo2 = byteBuffer == null ? allocateHdrStaticInfo() : byteBuffer;
                            short s = parsableByteArray.readShort();
                            short s2 = parsableByteArray.readShort();
                            short s3 = parsableByteArray.readShort();
                            short s4 = parsableByteArray.readShort();
                            short s5 = parsableByteArray.readShort();
                            short s6 = parsableByteArray.readShort();
                            int i35 = i21;
                            short s7 = parsableByteArray.readShort();
                            int i36 = i16;
                            short s8 = parsableByteArray.readShort();
                            long unsignedInt = parsableByteArray.readUnsignedInt();
                            long unsignedInt2 = parsableByteArray.readUnsignedInt();
                            drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                            byteBufferAllocateHdrStaticInfo2.position(1);
                            byteBufferAllocateHdrStaticInfo2.putShort(s5);
                            byteBufferAllocateHdrStaticInfo2.putShort(s6);
                            byteBufferAllocateHdrStaticInfo2.putShort(s);
                            byteBufferAllocateHdrStaticInfo2.putShort(s2);
                            byteBufferAllocateHdrStaticInfo2.putShort(s3);
                            byteBufferAllocateHdrStaticInfo2.putShort(s4);
                            byteBufferAllocateHdrStaticInfo2.putShort(s7);
                            byteBufferAllocateHdrStaticInfo2.putShort(s8);
                            byteBufferAllocateHdrStaticInfo2.putShort((short) (unsignedInt / 10000));
                            byteBufferAllocateHdrStaticInfo2.putShort((short) (unsignedInt2 / 10000));
                            byteBuffer = byteBufferAllocateHdrStaticInfo2;
                            i21 = i35;
                            i16 = i36;
                        } else {
                            drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                            i10 = i16;
                            i11 = i21;
                            iIntValue = iIntValue;
                            str2 = str2;
                            if (i23 == 1681012275) {
                                ExtractorUtil.checkContainerInput(str4 == null, null);
                                str4 = str2;
                            } else if (i23 == 1702061171) {
                                ExtractorUtil.checkContainerInput(str4 == null, null);
                                esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                                String str8 = esdsFromParent.mimeType;
                                byte[] bArr2 = esdsFromParent.initializationData;
                                if (bArr2 != null) {
                                    listOf = ImmutableList.of((Object) bArr2);
                                }
                                str4 = str8;
                            } else if (i23 == 1885434736) {
                                paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                                i21 = i11;
                                i16 = i10;
                                z = true;
                            } else if (i23 == 1937126244) {
                                projFromParent = parseProjFromParent(parsableByteArray, position2, i22);
                            } else if (i23 == 1936995172) {
                                int unsignedByte4 = parsableByteArray.readUnsignedByte();
                                parsableByteArray.skipBytes(3);
                                if (unsignedByte4 == 0) {
                                    int unsignedByte5 = parsableByteArray.readUnsignedByte();
                                    if (unsignedByte5 == 0) {
                                        i17 = 0;
                                    } else if (unsignedByte5 == 1) {
                                        i17 = 1;
                                    } else if (unsignedByte5 == 2) {
                                        i17 = 2;
                                    } else if (unsignedByte5 == 3) {
                                        i17 = 3;
                                    }
                                }
                            } else {
                                i12 = iIsoColorPrimariesToColorSpace;
                                if (i23 == 1668246642) {
                                    i13 = iIsoTransferCharacteristicsToColorTransfer;
                                    if (i12 == -1 && i13 == -1) {
                                        int i37 = parsableByteArray.readInt();
                                        if (i37 == TYPE_nclx || i37 == TYPE_nclc) {
                                            int unsignedShort3 = parsableByteArray.readUnsignedShort();
                                            int unsignedShort4 = parsableByteArray.readUnsignedShort();
                                            parsableByteArray.skipBytes(2);
                                            boolean z3 = i22 == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                                            i19 = z3 ? 1 : 2;
                                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                                        } else {
                                            Log.w(TAG, "Unsupported color type: " + io.bidmachine.media3.extractor.mp4.a.getAtomTypeString(i37));
                                        }
                                    }
                                    i21 = i11;
                                    i16 = i10;
                                } else {
                                    i13 = iIsoTransferCharacteristicsToColorTransfer;
                                }
                            }
                            i21 = i11;
                            i16 = i10;
                        }
                        i20 += i22;
                        i14 = i4;
                        i15 = i5;
                        dVar2 = dVar;
                        iIntValue = iIntValue;
                        str2 = str2;
                        drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                    }
                    iIsoTransferCharacteristicsToColorTransfer = i13;
                    iIsoColorPrimariesToColorSpace = i12;
                    i21 = i11;
                    i16 = i10;
                    i20 += i22;
                    i14 = i4;
                    i15 = i5;
                    dVar2 = dVar;
                    iIntValue = iIntValue;
                    str2 = str2;
                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                }
                i20 += i22;
                i14 = i4;
                i15 = i5;
                dVar2 = dVar;
                iIntValue = iIntValue;
                str2 = str2;
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
            }
            i20 += i22;
            i14 = i4;
            i15 = i5;
            dVar2 = dVar;
            iIntValue = iIntValue;
            str2 = str2;
            drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        int i38 = i16;
        int i39 = i21;
        int i40 = iIsoColorPrimariesToColorSpace;
        int i41 = iIsoTransferCharacteristicsToColorTransfer;
        if (str4 == null) {
            return;
        }
        Format.Builder colorInfo = new Format.Builder().setId(i7).setSampleMimeType(str4).setCodecs(str3).setWidth(unsignedShort).setHeight(unsignedShort2).setPixelWidthHeightRatio(paspFromParent).setRotationDegrees(i8).setProjectionData(projFromParent).setStereoMode(i17).setInitializationData(listOf).setMaxNumReorderSamples(i18).setDrmInitData(drmInitData2).setColorInfo(new ColorInfo.Builder().setColorSpace(i40).setColorRange(i19).setColorTransfer(i41).setHdrStaticInfo(byteBuffer != null ? byteBuffer.array() : null).setLumaBitdepth(i38).setChromaBitdepth(i39).build());
        if (esdsFromParent != null) {
            colorInfo.setAverageBitrate(Ints.m(esdsFromParent.bitrate)).setPeakBitrate(Ints.m(esdsFromParent.peakBitrate));
        }
        dVar.format = colorInfo.build();
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class d {
        public static final int STSD_HEADER_SIZE = 8;

        @Nullable
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public d(int i2) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i2];
        }
    }

    private static ByteBuffer allocateHdrStaticInfo() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static ColorInfo parseAv1c(ParsableByteArray parsableByteArray) {
        ColorInfo.Builder builder = new ColorInfo.Builder();
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.getData());
        parsableBitArray.setPosition(parsableByteArray.getPosition() * 8);
        parsableBitArray.skipBytes(1);
        int bits = parsableBitArray.readBits(3);
        parsableBitArray.skipBits(6);
        boolean bit = parsableBitArray.readBit();
        boolean bit2 = parsableBitArray.readBit();
        if (bits == 2 && bit) {
            builder.setLumaBitdepth(bit2 ? 12 : 10);
            builder.setChromaBitdepth(bit2 ? 12 : 10);
        } else if (bits <= 2) {
            builder.setLumaBitdepth(bit ? 10 : 8);
            builder.setChromaBitdepth(bit ? 10 : 8);
        }
        parsableBitArray.skipBits(13);
        parsableBitArray.skipBit();
        int bits2 = parsableBitArray.readBits(4);
        if (bits2 != 1) {
            Log.i(TAG, "Unsupported obu_type: " + bits2);
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported obu_extension_flag");
            return builder.build();
        }
        boolean bit3 = parsableBitArray.readBit();
        parsableBitArray.skipBit();
        if (bit3 && parsableBitArray.readBits(8) > 127) {
            Log.i(TAG, "Excessive obu_size");
            return builder.build();
        }
        int bits3 = parsableBitArray.readBits(3);
        parsableBitArray.skipBit();
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported reduced_still_picture_header");
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported timing_info_present_flag");
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported initial_display_delay_present_flag");
            return builder.build();
        }
        int bits4 = parsableBitArray.readBits(5);
        boolean z = false;
        for (int i2 = 0; i2 <= bits4; i2++) {
            parsableBitArray.skipBits(12);
            if (parsableBitArray.readBits(5) > 7) {
                parsableBitArray.skipBit();
            }
        }
        int bits5 = parsableBitArray.readBits(4);
        int bits6 = parsableBitArray.readBits(4);
        parsableBitArray.skipBits(bits5 + 1);
        parsableBitArray.skipBits(bits6 + 1);
        if (parsableBitArray.readBit()) {
            parsableBitArray.skipBits(7);
        }
        parsableBitArray.skipBits(7);
        boolean bit4 = parsableBitArray.readBit();
        if (bit4) {
            parsableBitArray.skipBits(2);
        }
        if ((parsableBitArray.readBit() ? 2 : parsableBitArray.readBits(1)) > 0 && !parsableBitArray.readBit()) {
            parsableBitArray.skipBits(1);
        }
        if (bit4) {
            parsableBitArray.skipBits(3);
        }
        parsableBitArray.skipBits(3);
        boolean bit5 = parsableBitArray.readBit();
        if (bits3 == 2 && bit5) {
            parsableBitArray.skipBit();
        }
        if (bits3 != 1 && parsableBitArray.readBit()) {
            z = true;
        }
        if (parsableBitArray.readBit()) {
            int bits7 = parsableBitArray.readBits(8);
            int bits8 = parsableBitArray.readBits(8);
            builder.setColorSpace(ColorInfo.isoColorPrimariesToColorSpace(bits7)).setColorRange(((z || bits7 != 1 || bits8 != 13 || parsableBitArray.readBits(8) != 0) ? parsableBitArray.readBits(1) : 1) != 1 ? 2 : 1).setColorTransfer(ColorInfo.isoTransferCharacteristicsToColorTransfer(bits8));
        }
        return builder.build();
    }

    @Nullable
    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i2, int i4) throws ParserException {
        int i5 = i2 + 8;
        int i7 = -1;
        String string = null;
        Integer numValueOf = null;
        int i8 = 0;
        while (i5 - i2 < i4) {
            parsableByteArray.setPosition(i5);
            int i9 = parsableByteArray.readInt();
            int i10 = parsableByteArray.readInt();
            if (i10 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i10 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i10 == 1935894633) {
                i7 = i5;
                i8 = i9;
            }
            i5 += i9;
        }
        if (!"cenc".equals(string) && !"cbc1".equals(string) && !"cens".equals(string) && !"cbcs".equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i7 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i7, i8, string);
        ExtractorUtil.checkContainerInput(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.castNonNull(schiFromParent));
    }

    private static C0008b parseEsdsFromParent(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.setPosition(i2 + 8 + 4);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return new C0008b(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        parsableByteArray.skipBytes(4);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        long unsignedInt2 = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return new C0008b(mimeTypeFromMp4ObjectType, bArr, unsignedInt2 > 0 ? unsignedInt2 : -1L, unsignedInt > 0 ? unsignedInt : -1L);
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    @Nullable
    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i2) {
            Metadata.Entry ilstElement = ff.e.parseIlstElement(parsableByteArray);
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
        int fullAtomVersion = io.bidmachine.media3.extractor.mp4.a.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parsableByteArray, int i2, int i4, int i5, d dVar) {
        parsableByteArray.setPosition(i4 + 8 + 8);
        if (i2 == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                dVar.format = new Format.Builder().setId(i5).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    public static Mp4TimestampData parseMvhd(ParsableByteArray parsableByteArray) {
        long unsignedInt;
        long unsignedInt2;
        parsableByteArray.setPosition(8);
        if (io.bidmachine.media3.extractor.mp4.a.parseFullAtomVersion(parsableByteArray.readInt()) == 0) {
            unsignedInt = parsableByteArray.readUnsignedInt();
            unsignedInt2 = parsableByteArray.readUnsignedInt();
        } else {
            unsignedInt = parsableByteArray.readLong();
            unsignedInt2 = parsableByteArray.readLong();
        }
        return new Mp4TimestampData(unsignedInt, unsignedInt2, parsableByteArray.readUnsignedInt());
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.setPosition(i2 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    @Nullable
    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i2, int i4) {
        int i5 = i2 + 8;
        while (i5 - i2 < i4) {
            parsableByteArray.setPosition(i5);
            int i7 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i5, i7 + i5);
            }
            i5 += i7;
        }
        return null;
    }

    @Nullable
    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i2, int i4, String str) {
        int i5;
        int i7;
        int i8 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i8 - i2 >= i4) {
                return null;
            }
            parsableByteArray.setPosition(i8);
            int i9 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullAtomVersion = io.bidmachine.media3.extractor.mp4.a.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i7 = 0;
                    i5 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i5 = unsignedByte & 15;
                    i7 = (unsignedByte & 240) >> 4;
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
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i7, i5, bArr);
            }
            i8 += i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:150:0x03b2 */
    /* JADX WARN: Code duplicated, block: B:154:0x03ca */
    /* JADX WARN: Code duplicated, block: B:156:0x03d4 */
    /* JADX WARN: Code duplicated, block: B:164:0x040f */
    /* JADX WARN: Code duplicated, block: B:165:0x0411 */
    /* JADX WARN: Code duplicated, block: B:167:0x0415 */
    /* JADX WARN: Code duplicated, block: B:172:0x0431 */
    /* JADX WARN: Code duplicated, block: B:175:0x0436 */
    /* JADX WARN: Code duplicated, block: B:176:0x0439 */
    /* JADX WARN: Code duplicated, block: B:178:0x043c */
    /* JADX WARN: Code duplicated, block: B:179:0x043f */
    /* JADX WARN: Code duplicated, block: B:181:0x0442 */
    /* JADX WARN: Code duplicated, block: B:182:0x0444 */
    /* JADX WARN: Code duplicated, block: B:184:0x0448 */
    /* JADX WARN: Code duplicated, block: B:185:0x044b */
    /* JADX WARN: Code duplicated, block: B:189:0x045a */
    /* JADX WARN: Code duplicated, block: B:191:0x0468 */
    /* JADX WARN: Code duplicated, block: B:192:0x0478 */
    /* JADX WARN: Code duplicated, block: B:195:0x0480 */
    /* JADX WARN: Code duplicated, block: B:197:0x04b0 */
    /* JADX WARN: Code duplicated, block: B:198:0x04b7 */
    /* JADX WARN: Code duplicated, block: B:201:0x04be */
    /* JADX WARN: Code duplicated, block: B:203:0x04c4 */
    /* JADX WARN: Code duplicated, block: B:204:0x04c7 */
    /* JADX WARN: Code duplicated, block: B:214:0x0426 */
    private static l parseStbl(Track track, io.bidmachine.media3.extractor.mp4.a.C0007a c0007a, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        c fVar;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int i2;
        int i4;
        int i5;
        boolean z2;
        int i7;
        Track track2;
        int i8;
        long[] jArr;
        int[] iArr;
        int i9;
        long j;
        long[] jArr2;
        int[] iArr2;
        int i10;
        int i11;
        int i12;
        int i13;
        long[] jArr3;
        boolean z3;
        int[] iArr3;
        int[] iArr4;
        long[] jArr4;
        int i14;
        boolean z4;
        int i15;
        int i16;
        long[] jArr5;
        long[] jArr6;
        int[] iArr5;
        int i17;
        boolean z5;
        long[] jArr7;
        int[] iArr6;
        int i18;
        int[] iArr7;
        long[] jArr8;
        int i19;
        int[] iArr8;
        long j2;
        int i20;
        long j3;
        int i21;
        int i22;
        int[] iArr9;
        int i23;
        int i24;
        long jScaleLargeTimestamp;
        int i25;
        long j4;
        boolean z6;
        int i26;
        int i27;
        int i28;
        boolean z7;
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stsz);
        if (leafAtomOfType != null) {
            fVar = new e(leafAtomOfType, track.format);
        } else {
            io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType2 = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            fVar = new f(leafAtomOfType2);
        }
        int sampleCount = fVar.getSampleCount();
        if (sampleCount == 0) {
            return new l(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType3 = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = (io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_co64));
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = ((io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stts))).data;
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType4 = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType5 = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        a aVar = new a(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt4 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt = parsableByteArray5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt();
            if (unsignedIntToInt3 > 0) {
                unsignedIntToInt2 = parsableByteArray4.readUnsignedIntToInt() - 1;
            } else {
                unsignedIntToInt2 = -1;
                parsableByteArray4 = null;
            }
        } else {
            unsignedIntToInt2 = -1;
            unsignedIntToInt3 = 0;
        }
        int fixedSampleSize = fVar.getFixedSampleSize();
        String str = track.format.sampleMimeType;
        if (fixedSampleSize != -1 && ("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && unsignedIntToInt4 == 0 && unsignedIntToInt == 0 && unsignedIntToInt3 == 0) {
            int i29 = aVar.length;
            long[] jArr9 = new long[i29];
            int[] iArr10 = new int[i29];
            while (aVar.moveNext()) {
                int i30 = aVar.index;
                jArr9[i30] = aVar.offset;
                iArr10[i30] = aVar.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr9, iArr10, unsignedIntToInt6);
            long[] jArr10 = resultsRechunk.offsets;
            int[] iArr11 = resultsRechunk.sizes;
            int i31 = resultsRechunk.maximumSize;
            long[] jArr11 = resultsRechunk.timestamps;
            int[] iArr12 = resultsRechunk.flags;
            long j5 = resultsRechunk.duration;
            track2 = track;
            i8 = sampleCount;
            jArr = jArr10;
            iArr = iArr11;
            i9 = i31;
            iArr2 = iArr12;
            j = j5;
            jArr2 = jArr11;
        } else {
            long[] jArrCopyOf = new long[sampleCount];
            int[] iArrCopyOf = new int[sampleCount];
            long[] jArrCopyOf2 = new long[sampleCount];
            int[] iArrCopyOf2 = new int[sampleCount];
            int unsignedIntToInt7 = unsignedIntToInt2;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int unsignedIntToInt8 = 0;
            long j6 = 0;
            long j7 = 0;
            int i36 = unsignedIntToInt;
            int i37 = unsignedIntToInt6;
            int i38 = unsignedIntToInt5;
            int i39 = unsignedIntToInt4;
            int i40 = unsignedIntToInt3;
            while (true) {
                i2 = i39;
                if (i32 >= sampleCount) {
                    i4 = i38;
                    i5 = i35;
                    break;
                }
                long j8 = j7;
                int i41 = i35;
                boolean zMoveNext = true;
                while (i41 == 0) {
                    zMoveNext = aVar.moveNext();
                    if (!zMoveNext) {
                        break;
                    }
                    int i42 = i38;
                    long j9 = aVar.offset;
                    i41 = aVar.numSamples;
                    j8 = j9;
                    i38 = i42;
                    i37 = i37;
                    sampleCount = sampleCount;
                }
                int i43 = sampleCount;
                i4 = i38;
                int i44 = i37;
                if (!zMoveNext) {
                    Log.w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i32);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i32);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i32);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i32);
                    sampleCount = i32;
                    i5 = i41;
                    break;
                }
                if (parsableByteArray5 != null) {
                    while (unsignedIntToInt8 == 0 && i36 > 0) {
                        unsignedIntToInt8 = parsableByteArray5.readUnsignedIntToInt();
                        i34 = parsableByteArray5.readInt();
                        i36--;
                    }
                    unsignedIntToInt8--;
                }
                int i45 = i34;
                jArrCopyOf[i32] = j8;
                int nextSampleSize = fVar.readNextSampleSize();
                iArrCopyOf[i32] = nextSampleSize;
                if (nextSampleSize > i33) {
                    i33 = nextSampleSize;
                }
                jArrCopyOf2[i32] = j6 + ((long) i45);
                iArrCopyOf2[i32] = parsableByteArray4 == null ? 1 : 0;
                if (i32 == unsignedIntToInt7) {
                    iArrCopyOf2[i32] = 1;
                    i40--;
                    if (i40 > 0) {
                        unsignedIntToInt7 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                    }
                }
                int i46 = unsignedIntToInt7;
                j6 += (long) i44;
                int unsignedIntToInt9 = i4 - 1;
                if (unsignedIntToInt9 != 0 || i2 <= 0) {
                    i10 = i44;
                    i11 = i2;
                } else {
                    unsignedIntToInt9 = parsableByteArray3.readUnsignedIntToInt();
                    i10 = parsableByteArray3.readInt();
                    i11 = i2 - 1;
                }
                int i47 = unsignedIntToInt9;
                long j10 = j8 + ((long) iArrCopyOf[i32]);
                i35 = i41 - 1;
                i32++;
                j7 = j10;
                unsignedIntToInt7 = i46;
                i37 = i10;
                sampleCount = i43;
                i34 = i45;
                i39 = i11;
                i38 = i47;
            }
            long j11 = j6 + ((long) i34);
            if (parsableByteArray5 == null) {
                z2 = true;
                break;
            }
            while (true) {
                if (i36 <= 0) {
                    z2 = true;
                    break;
                }
                if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                    z2 = false;
                    break;
                }
                parsableByteArray5.readInt();
                i36--;
            }
            if (i40 == 0 && i4 == 0 && i5 == 0 && i2 == 0) {
                i7 = unsignedIntToInt8;
                if (i7 == 0 && z2) {
                    track2 = track;
                }
                i8 = sampleCount;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                i9 = i33;
                j = j11;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            } else {
                i7 = unsignedIntToInt8;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            track2 = track;
            sb.append(track2.id);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i40);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i4);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i5);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i2);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i7);
            sb.append(!z2 ? ", ctts invalid" : "");
            Log.w(TAG, sb.toString());
            i8 = sampleCount;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            i9 = i33;
            j = j11;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
        }
        long jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
        long[] jArr12 = track2.editListDurations;
        if (jArr12 == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
            return new l(track, jArr, iArr, i9, jArr2, iArr2, jScaleLargeTimestamp2);
        }
        if (jArr12.length == 1 && track2.type == 1 && jArr2.length >= 2) {
            long j12 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
            long jScaleLargeTimestamp3 = j12 + Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale);
            i12 = i8;
            if (canApplyEditWithGaplessInfo(jArr2, j, j12, jScaleLargeTimestamp3)) {
                long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j12 - jArr2[0], track2.format.sampleRate, track2.timescale);
                i13 = i9;
                long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(j - jScaleLargeTimestamp3, track2.format.sampleRate, track2.timescale);
                if ((jScaleLargeTimestamp4 != 0 || jScaleLargeTimestamp5 != 0) && jScaleLargeTimestamp4 <= 2147483647L && jScaleLargeTimestamp5 <= 2147483647L) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp4;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp5;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                    return new l(track, jArr, iArr, i13, jArr2, iArr2, Util.scaleLargeTimestamp(track2.editListDurations[0], 1000000L, track2.movieTimescale));
                }
            }
            jArr3 = track2.editListDurations;
            if (jArr3.length != 1 && jArr3[0] == 0) {
                long j13 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                for (int i48 = 0; i48 < jArr2.length; i48++) {
                    jArr2[i48] = Util.scaleLargeTimestamp(jArr2[i48] - j13, 1000000L, track2.timescale);
                }
                return new l(track, jArr, iArr, i13, jArr2, iArr2, Util.scaleLargeTimestamp(j - j13, 1000000L, track2.timescale));
            }
            if (track2.type == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            iArr3 = new int[jArr3.length];
            iArr4 = new int[jArr3.length];
            jArr4 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
            i14 = 0;
            z4 = false;
            i15 = 0;
            i16 = 0;
            while (true) {
                jArr5 = track2.editListDurations;
                if (i14 < jArr5.length) {
                    break;
                }
                long[] jArr13 = jArr;
                int[] iArr13 = iArr;
                j4 = jArr4[i14];
                if (j4 != -1) {
                    i27 = i16;
                    boolean z8 = z4;
                    int i49 = i15;
                    long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(jArr5[i14], track2.timescale, track2.movieTimescale);
                    iArr3[i14] = Util.binarySearchFloor(jArr2, j4, true, true);
                    iArr4[i14] = Util.binarySearchCeil(jArr2, j4 + jScaleLargeTimestamp6, z3, false);
                    while (true) {
                        i28 = iArr3[i14];
                        i26 = iArr4[i14];
                        if (i28 >= i26 || (iArr2[i28] & 1) != 0) {
                            break;
                        }
                        iArr3[i14] = i28 + 1;
                    }
                    i15 = i49 + (i26 - i28);
                    if (i27 != i28) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z6 = z8 | z7;
                } else {
                    z6 = z4;
                    i26 = i16;
                }
                i14++;
                z4 = z6;
                i16 = i26;
                jArr = jArr13;
                iArr = iArr13;
            }
            jArr6 = jArr;
            iArr5 = iArr;
            boolean z9 = z4;
            i17 = 0;
            z5 = z9 | (i15 != i12);
            if (z5) {
                jArr7 = new long[i15];
            } else {
                jArr7 = jArr6;
            }
            if (z5) {
                iArr6 = new int[i15];
            } else {
                iArr6 = iArr5;
            }
            if (z5) {
                i18 = 0;
            } else {
                i18 = i13;
            }
            if (z5) {
                iArr7 = new int[i15];
            } else {
                iArr7 = iArr2;
            }
            jArr8 = new long[i15];
            i19 = i18;
            iArr8 = iArr5;
            j2 = 0;
            i20 = 0;
            while (i17 < track2.editListDurations.length) {
                j3 = track2.editListMediaTimes[i17];
                i21 = iArr3[i17];
                int[] iArr14 = iArr3;
                i22 = iArr4[i17];
                int[] iArr15 = iArr4;
                if (z5) {
                    int i50 = i22 - i21;
                    System.arraycopy(jArr6, i21, jArr7, i20, i50);
                    iArr9 = iArr8;
                    System.arraycopy(iArr9, i21, iArr6, i20, i50);
                    System.arraycopy(iArr2, i21, iArr7, i20, i50);
                } else {
                    iArr9 = iArr8;
                }
                i23 = i19;
                while (i21 < i22) {
                    i24 = i23;
                    int i51 = i22;
                    long jScaleLargeTimestamp7 = Util.scaleLargeTimestamp(j2, 1000000L, track2.movieTimescale);
                    long[] jArr14 = jArr2;
                    int[] iArr16 = iArr2;
                    jScaleLargeTimestamp = Util.scaleLargeTimestamp(jArr2[i21] - j3, 1000000L, track2.timescale);
                    int[] iArr17 = iArr7;
                    long j14 = j2;
                    if (canTrimSamplesWithTimestampChange(track2.type)) {
                        jScaleLargeTimestamp = Math.max(0L, jScaleLargeTimestamp);
                    }
                    jArr8[i20] = jScaleLargeTimestamp7 + jScaleLargeTimestamp;
                    if (z5) {
                        i25 = i24;
                        if (iArr6[i20] > i25) {
                            i23 = iArr9[i21];
                        }
                        i20++;
                        i21++;
                        i22 = i51;
                        jArr2 = jArr14;
                        iArr2 = iArr16;
                        j2 = j14;
                        iArr7 = iArr17;
                    } else {
                        i25 = i24;
                    }
                    i23 = i25;
                    i20++;
                    i21++;
                    i22 = i51;
                    jArr2 = jArr14;
                    iArr2 = iArr16;
                    j2 = j14;
                    iArr7 = iArr17;
                }
                long[] jArr15 = jArr2;
                long j15 = j2 + track2.editListDurations[i17];
                i17++;
                i19 = i23;
                iArr8 = iArr9;
                j2 = j15;
                iArr3 = iArr14;
                jArr2 = jArr15;
                iArr2 = iArr2;
                iArr4 = iArr15;
                jArr6 = jArr6;
                iArr7 = iArr7;
            }
            return new l(track, jArr7, iArr6, i19, jArr8, iArr7, Util.scaleLargeTimestamp(j2, 1000000L, track2.movieTimescale));
        }
        i12 = i8;
        i13 = i9;
        jArr3 = track2.editListDurations;
        if (jArr3.length != 1) {
        }
        if (track2.type == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iArr3 = new int[jArr3.length];
        iArr4 = new int[jArr3.length];
        jArr4 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
        i14 = 0;
        z4 = false;
        i15 = 0;
        i16 = 0;
        while (true) {
            jArr5 = track2.editListDurations;
            if (i14 < jArr5.length) {
                break;
                break;
            }
            long[] jArr16 = jArr;
            int[] iArr18 = iArr;
            j4 = jArr4[i14];
            if (j4 != -1) {
                i27 = i16;
                boolean z10 = z4;
                int i410 = i15;
                long jScaleLargeTimestamp8 = Util.scaleLargeTimestamp(jArr5[i14], track2.timescale, track2.movieTimescale);
                iArr3[i14] = Util.binarySearchFloor(jArr2, j4, true, true);
                iArr4[i14] = Util.binarySearchCeil(jArr2, j4 + jScaleLargeTimestamp8, z3, false);
                while (true) {
                    i28 = iArr3[i14];
                    i26 = iArr4[i14];
                    if (i28 >= i26) {
                        break;
                    }
                    break;
                    break;
                    iArr3[i14] = i28 + 1;
                }
                i15 = i410 + (i26 - i28);
                if (i27 != i28) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z6 = z10 | z7;
            } else {
                z6 = z4;
                i26 = i16;
            }
            i14++;
            z4 = z6;
            i16 = i26;
            jArr = jArr16;
            iArr = iArr18;
        }
        jArr6 = jArr;
        iArr5 = iArr;
        boolean z11 = z4;
        i17 = 0;
        z5 = z11 | (i15 != i12);
        if (z5) {
            jArr7 = new long[i15];
        } else {
            jArr7 = jArr6;
        }
        if (z5) {
            iArr6 = new int[i15];
        } else {
            iArr6 = iArr5;
        }
        if (z5) {
            i18 = 0;
        } else {
            i18 = i13;
        }
        if (z5) {
            iArr7 = new int[i15];
        } else {
            iArr7 = iArr2;
        }
        jArr8 = new long[i15];
        i19 = i18;
        iArr8 = iArr5;
        j2 = 0;
        i20 = 0;
        while (i17 < track2.editListDurations.length) {
            j3 = track2.editListMediaTimes[i17];
            i21 = iArr3[i17];
            int[] iArr19 = iArr3;
            i22 = iArr4[i17];
            int[] iArr110 = iArr4;
            if (z5) {
                int i52 = i22 - i21;
                System.arraycopy(jArr6, i21, jArr7, i20, i52);
                iArr9 = iArr8;
                System.arraycopy(iArr9, i21, iArr6, i20, i52);
                System.arraycopy(iArr2, i21, iArr7, i20, i52);
            } else {
                iArr9 = iArr8;
            }
            i23 = i19;
            while (i21 < i22) {
                i24 = i23;
                int i53 = i22;
                long jScaleLargeTimestamp9 = Util.scaleLargeTimestamp(j2, 1000000L, track2.movieTimescale);
                long[] jArr17 = jArr2;
                int[] iArr111 = iArr2;
                jScaleLargeTimestamp = Util.scaleLargeTimestamp(jArr2[i21] - j3, 1000000L, track2.timescale);
                int[] iArr112 = iArr7;
                long j16 = j2;
                if (canTrimSamplesWithTimestampChange(track2.type)) {
                    jScaleLargeTimestamp = Math.max(0L, jScaleLargeTimestamp);
                }
                jArr8[i20] = jScaleLargeTimestamp9 + jScaleLargeTimestamp;
                if (z5) {
                    i25 = i24;
                    if (iArr6[i20] > i25) {
                        i23 = iArr9[i21];
                    }
                    i20++;
                    i21++;
                    i22 = i53;
                    jArr2 = jArr17;
                    iArr2 = iArr111;
                    j2 = j16;
                    iArr7 = iArr112;
                } else {
                    i25 = i24;
                }
                i23 = i25;
                i20++;
                i21++;
                i22 = i53;
                jArr2 = jArr17;
                iArr2 = iArr111;
                j2 = j16;
                iArr7 = iArr112;
            }
            long[] jArr18 = jArr2;
            long j17 = j2 + track2.editListDurations[i17];
            i17++;
            i19 = i23;
            iArr8 = iArr9;
            j2 = j17;
            iArr3 = iArr19;
            jArr2 = jArr18;
            iArr2 = iArr2;
            iArr4 = iArr110;
            jArr6 = jArr6;
            iArr7 = iArr7;
        }
        return new l(track, jArr7, iArr6, i19, jArr8, iArr7, Util.scaleLargeTimestamp(j2, 1000000L, track2.movieTimescale));
    }

    private static d parseStsd(ParsableByteArray parsableByteArray, int i2, int i4, String str, @Nullable DrmInitData drmInitData, boolean z) throws ParserException {
        int i5;
        parsableByteArray.setPosition(12);
        int i7 = parsableByteArray.readInt();
        d dVar = new d(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            int position = parsableByteArray.getPosition();
            int i9 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i9 > 0, "childAtomSize must be positive");
            int i10 = parsableByteArray.readInt();
            if (i10 == 1635148593 || i10 == 1635148595 || i10 == 1701733238 || i10 == 1831958048 || i10 == 1836070006 || i10 == 1752589105 || i10 == 1751479857 || i10 == 1932670515 || i10 == 1211250227 || i10 == 1987063864 || i10 == 1987063865 || i10 == 1635135537 || i10 == 1685479798 || i10 == 1685479729 || i10 == 1685481573 || i10 == 1685481521) {
                i5 = position;
                parseVideoSampleEntry(parsableByteArray, i10, i5, i9, i2, i4, drmInitData, dVar, i8);
            } else if (i10 == 1836069985 || i10 == 1701733217 || i10 == 1633889587 || i10 == 1700998451 || i10 == 1633889588 || i10 == 1835823201 || i10 == 1685353315 || i10 == 1685353317 || i10 == 1685353320 || i10 == 1685353324 || i10 == 1685353336 || i10 == 1935764850 || i10 == 1935767394 || i10 == 1819304813 || i10 == 1936684916 || i10 == 1953984371 || i10 == 778924082 || i10 == 778924083 || i10 == 1835557169 || i10 == 1835560241 || i10 == 1634492771 || i10 == 1634492791 || i10 == 1970037111 || i10 == 1332770163 || i10 == 1716281667) {
                i5 = position;
                parseAudioSampleEntry(parsableByteArray, i10, position, i9, i2, str, z, drmInitData, dVar, i8);
            } else {
                if (i10 == 1414810956 || i10 == 1954034535 || i10 == 2004251764 || i10 == 1937010800 || i10 == 1664495672) {
                    parseTextSampleEntry(parsableByteArray, i10, position, i9, i2, str, dVar);
                } else if (i10 == 1835365492) {
                    parseMetaDataSampleEntry(parsableByteArray, i10, position, i2, dVar);
                } else if (i10 == 1667329389) {
                    dVar.format = new Format.Builder().setId(i2).setSampleMimeType("application/x-camera-motion").build();
                }
                i5 = position;
            }
            parsableByteArray.setPosition(i5 + i9);
        }
        return dVar;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i2, int i4, int i5, int i7, String str, d dVar) {
        parsableByteArray.setPosition(i4 + 8 + 8);
        String str2 = "application/ttml+xml";
        ImmutableList immutableListOf = null;
        long j = Long.MAX_VALUE;
        if (i2 != 1414810956) {
            if (i2 == 1954034535) {
                int i8 = (i5 - 8) - 8;
                byte[] bArr = new byte[i8];
                parsableByteArray.readBytes(bArr, 0, i8);
                immutableListOf = ImmutableList.of((Object) bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i2 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i2 == 1937010800) {
                j = 0;
            } else {
                if (i2 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.requiredSampleTransformation = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.format = new Format.Builder().setId(i7).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j).setInitializationData(immutableListOf).build();
    }

    private static g parseTkhd(ParsableByteArray parsableByteArray) {
        boolean z;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = io.bidmachine.media3.extractor.mp4.a.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i2 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i4 = fullAtomVersion == 0 ? 4 : 8;
        int i5 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= i4) {
                z = true;
                break;
            }
            if (parsableByteArray.getData()[position + i7] != -1) {
                z = false;
                break;
            }
            i7++;
        }
        long j = -9223372036854775807L;
        if (z) {
            parsableByteArray.skipBytes(i4);
        } else {
            long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
            if (unsignedInt != 0) {
                j = unsignedInt;
            }
        }
        parsableByteArray.skipBytes(16);
        int i8 = parsableByteArray.readInt();
        int i9 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i10 = parsableByteArray.readInt();
        int i11 = parsableByteArray.readInt();
        if (i8 == 0 && i9 == 65536 && i10 == -65536 && i11 == 0) {
            i5 = 90;
        } else if (i8 == 0 && i9 == -65536 && i10 == 65536 && i11 == 0) {
            i5 = 270;
        } else if (i8 == -65536 && i9 == 0 && i10 == 0 && i11 == -65536) {
            i5 = 180;
        }
        return new g(i2, j, i5);
    }

    @Nullable
    private static Track parseTrak(io.bidmachine.media3.extractor.mp4.a.C0007a c0007a, io.bidmachine.media3.extractor.mp4.a.b bVar, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        io.bidmachine.media3.extractor.mp4.a.C0007a containerAtomOfType;
        Pair<long[], long[]> edts;
        io.bidmachine.media3.extractor.mp4.a.C0007a c0007a2 = (io.bidmachine.media3.extractor.mp4.a.C0007a) Assertions.checkNotNull(c0007a.getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a2.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        g tkhd = parseTkhd(((io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_tkhd))).data);
        long j2 = j == -9223372036854775807L ? tkhd.duration : j;
        long j3 = parseMvhd(bVar.data).timescale;
        long jScaleLargeTimestamp = j2 != -9223372036854775807L ? Util.scaleLargeTimestamp(j2, 1000000L, j3) : -9223372036854775807L;
        io.bidmachine.media3.extractor.mp4.a.C0007a c0007a3 = (io.bidmachine.media3.extractor.mp4.a.C0007a) Assertions.checkNotNull(((io.bidmachine.media3.extractor.mp4.a.C0007a) Assertions.checkNotNull(c0007a2.getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_minf))).getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stbl));
        Pair<Long, String> mdhd = parseMdhd(((io.bidmachine.media3.extractor.mp4.a.b) Assertions.checkNotNull(c0007a2.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_mdhd))).data);
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType = c0007a3.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_stsd);
        if (leafAtomOfType == null) {
            throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d stsd = parseStsd(leafAtomOfType.data, tkhd.id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z2);
        if (z || (containerAtomOfType = c0007a.getContainerAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_edts)) == null || (edts = parseEdts(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, trackTypeForHdlr, ((Long) mdhd.first).longValue(), j3, jScaleLargeTimestamp, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static Metadata parseUdta(io.bidmachine.media3.extractor.mp4.a.b bVar) {
        ParsableByteArray parsableByteArray = bVar.data;
        parsableByteArray.setPosition(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            int i4 = parsableByteArray.readInt();
            if (i4 == 1835365473) {
                parsableByteArray.setPosition(position);
                metadata = metadata.copyWithAppendedEntriesFrom(parseUdtaMeta(parsableByteArray, position + i2));
            } else if (i4 == 1936553057) {
                parsableByteArray.setPosition(position);
                metadata = metadata.copyWithAppendedEntriesFrom(SmtaAtomUtil.parseSmta(parsableByteArray, position + i2));
            } else if (i4 == -1451722374) {
                metadata = metadata.copyWithAppendedEntriesFrom(parseXyz(parsableByteArray));
            }
            parsableByteArray.setPosition(position + i2);
        }
        return metadata;
    }

    @Nullable
    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(parsableByteArray);
        while (parsableByteArray.getPosition() < i2) {
            int position = parsableByteArray.getPosition();
            int i4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i4);
            }
            parsableByteArray.setPosition(position + i4);
        }
        return null;
    }

    private b() {
    }

    private static int findBoxPosition(ParsableByteArray parsableByteArray, int i2, int i4, int i5) throws ParserException {
        boolean z;
        boolean z2;
        int position = parsableByteArray.getPosition();
        if (position >= i4) {
            z = true;
        } else {
            z = false;
        }
        ExtractorUtil.checkContainerInput(z, null);
        while (position - i4 < i5) {
            parsableByteArray.setPosition(position);
            int i7 = parsableByteArray.readInt();
            if (i7 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ExtractorUtil.checkContainerInput(z2, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == i2) {
                return position;
            }
            position += i7;
        }
        return -1;
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    @Nullable
    private static Pair<long[], long[]> parseEdts(io.bidmachine.media3.extractor.mp4.a.C0007a c0007a) {
        long unsignedInt;
        long j;
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = io.bidmachine.media3.extractor.mp4.a.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i2 = 0; i2 < unsignedIntToInt; i2++) {
            if (fullAtomVersion == 1) {
                unsignedInt = parsableByteArray.readUnsignedLongToLong();
            } else {
                unsignedInt = parsableByteArray.readUnsignedInt();
            }
            jArr[i2] = unsignedInt;
            if (fullAtomVersion == 1) {
                j = parsableByteArray.readLong();
            } else {
                j = parsableByteArray.readInt();
            }
            jArr2[i2] = j;
            if (parsableByteArray.readShort() == 1) {
                parsableByteArray.skipBytes(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i2 = (i2 << 7) | (unsignedByte & 127);
        }
        return i2;
    }

    @Nullable
    public static Metadata parseMdtaFromMeta(io.bidmachine.media3.extractor.mp4.a.C0007a c0007a) {
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_hdlr);
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType2 = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_keys);
        io.bidmachine.media3.extractor.mp4.a.b leafAtomOfType3 = c0007a.getLeafAtomOfType(io.bidmachine.media3.extractor.mp4.a.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int i2 = parsableByteArray.readInt();
        String[] strArr = new String[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i4] = parsableByteArray.readString(i5 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i7 = parsableByteArray2.readInt();
            int i8 = parsableByteArray2.readInt() - 1;
            if (i8 >= 0 && i8 < i2) {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = ff.e.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i7, strArr[i8]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            } else {
                Log.w(TAG, "Skipped metadata with unknown key index: " + i8);
            }
            parsableByteArray2.setPosition(position + i7);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Nullable
    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i2, int i4) throws ParserException {
        boolean z;
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i2 < i4) {
            parsableByteArray.setPosition(position);
            int i5 = parsableByteArray.readInt();
            if (i5 > 0) {
                z = true;
            } else {
                z = false;
            }
            ExtractorUtil.checkContainerInput(z, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i5)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i5;
        }
        return null;
    }

    @Nullable
    private static Metadata parseXyz(ParsableByteArray parsableByteArray) {
        short s = parsableByteArray.readShort();
        parsableByteArray.skipBytes(2);
        String string = parsableByteArray.readString(s);
        int iMax = Math.max(string.lastIndexOf(43), string.lastIndexOf(45));
        try {
            return new Metadata(new Metadata.Entry[]{new Mp4LocationData(Float.parseFloat(string.substring(0, iMax)), Float.parseFloat(string.substring(iMax, string.length() - 1)))});
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }
}
