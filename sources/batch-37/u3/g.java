package u3;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import e5.r;

/* JADX INFO: compiled from: MetadataUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g {

    @VisibleForTesting
    public static final String[] a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static Format a(int i, Format format, @Nullable Metadata metadata, @Nullable Metadata metadata2, o3.o oVar) {
        if (i == 1) {
            if (oVar.a()) {
                format = format.g(oVar.a, oVar.b);
            }
            return metadata != null ? format.k(metadata) : format;
        }
        if (i != 2 || metadata2 == null) {
            return format;
        }
        for (int i2 = 0; i2 < metadata2.d(); i2++) {
            Metadata.Entry entryC = metadata2.c(i2);
            if (entryC instanceof MdtaMetadataEntry) {
                MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entryC;
                if ("com.android.capture.fps".equals(mdtaMetadataEntry.a)) {
                    format = format.k(new Metadata(new Metadata.Entry[]{mdtaMetadataEntry}));
                }
            }
        }
        return format;
    }

    @Nullable
    public static Id3Frame f(r rVar, int i) {
        int i2 = -1;
        int i3 = -1;
        String strT = null;
        String strT2 = null;
        while (rVar.c() < i) {
            int iC = rVar.c();
            int iJ = rVar.j();
            int iJ2 = rVar.j();
            rVar.M(4);
            if (iJ2 == 1835360622) {
                strT = rVar.t(iJ - 12);
            } else if (iJ2 == 1851878757) {
                strT2 = rVar.t(iJ - 12);
            } else {
                if (iJ2 == 1684108385) {
                    i2 = iC;
                    i3 = iJ;
                }
                rVar.M(iJ - 12);
            }
        }
        if (strT == null || strT2 == null || i2 == -1) {
            return null;
        }
        rVar.L(i2);
        rVar.M(16);
        return new InternalFrame(strT, strT2, rVar.t(i3 - 16));
    }

    public static int k(r rVar) {
        rVar.M(4);
        if (rVar.j() == 1684108385) {
            rVar.M(8);
            return rVar.y();
        }
        e5.k.h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    @Nullable
    public static CommentFrame b(int i, r rVar) {
        int iJ = rVar.j();
        if (rVar.j() == 1684108385) {
            rVar.M(8);
            String strT = rVar.t(iJ - 16);
            return new CommentFrame("und", strT, strT);
        }
        e5.k.h("MetadataUtil", "Failed to parse comment attribute: " + a.a(i));
        return null;
    }

    @Nullable
    public static ApicFrame c(r rVar) {
        String str;
        int iJ = rVar.j();
        if (rVar.j() == 1684108385) {
            int iB = a.b(rVar.j());
            if (iB == 13) {
                str = "image/jpeg";
            } else if (iB == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                e5.k.h("MetadataUtil", "Unrecognized cover art flags: " + iB);
                return null;
            }
            rVar.M(4);
            int i = iJ - 16;
            byte[] bArr = new byte[i];
            rVar.h(bArr, 0, i);
            return new ApicFrame(str, null, 3, bArr);
        }
        e5.k.h("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    @Nullable
    public static Metadata.Entry d(r rVar) {
        int iC = rVar.c() + rVar.j();
        int iJ = rVar.j();
        int i = (iJ >> 24) & 255;
        try {
            if (i != 169 && i != 253) {
                if (iJ == 1735291493) {
                    TextInformationFrame textInformationFrameH = h(rVar);
                    rVar.L(iC);
                    return textInformationFrameH;
                }
                if (iJ == 1684632427) {
                    TextInformationFrame textInformationFrameE = e(iJ, "TPOS", rVar);
                    rVar.L(iC);
                    return textInformationFrameE;
                }
                if (iJ == 1953655662) {
                    TextInformationFrame textInformationFrameE2 = e(iJ, "TRCK", rVar);
                    rVar.L(iC);
                    return textInformationFrameE2;
                }
                if (iJ == 1953329263) {
                    Id3Frame id3FrameJ = j(iJ, "TBPM", rVar, true, false);
                    rVar.L(iC);
                    return id3FrameJ;
                }
                if (iJ == 1668311404) {
                    Id3Frame id3FrameJ2 = j(iJ, "TCMP", rVar, true, true);
                    rVar.L(iC);
                    return id3FrameJ2;
                }
                if (iJ == 1668249202) {
                    ApicFrame apicFrameC = c(rVar);
                    rVar.L(iC);
                    return apicFrameC;
                }
                if (iJ == 1631670868) {
                    TextInformationFrame textInformationFrameI = i(iJ, "TPE2", rVar);
                    rVar.L(iC);
                    return textInformationFrameI;
                }
                if (iJ == 1936682605) {
                    TextInformationFrame textInformationFrameI2 = i(iJ, "TSOT", rVar);
                    rVar.L(iC);
                    return textInformationFrameI2;
                }
                if (iJ == 1936679276) {
                    TextInformationFrame textInformationFrameI3 = i(iJ, "TSO2", rVar);
                    rVar.L(iC);
                    return textInformationFrameI3;
                }
                if (iJ == 1936679282) {
                    TextInformationFrame textInformationFrameI4 = i(iJ, "TSOA", rVar);
                    rVar.L(iC);
                    return textInformationFrameI4;
                }
                if (iJ == 1936679265) {
                    TextInformationFrame textInformationFrameI5 = i(iJ, "TSOP", rVar);
                    rVar.L(iC);
                    return textInformationFrameI5;
                }
                if (iJ == 1936679791) {
                    TextInformationFrame textInformationFrameI6 = i(iJ, "TSOC", rVar);
                    rVar.L(iC);
                    return textInformationFrameI6;
                }
                if (iJ == 1920233063) {
                    Id3Frame id3FrameJ3 = j(iJ, "ITUNESADVISORY", rVar, false, false);
                    rVar.L(iC);
                    return id3FrameJ3;
                }
                if (iJ == 1885823344) {
                    Id3Frame id3FrameJ4 = j(iJ, "ITUNESGAPLESS", rVar, false, true);
                    rVar.L(iC);
                    return id3FrameJ4;
                }
                if (iJ == 1936683886) {
                    TextInformationFrame textInformationFrameI7 = i(iJ, "TVSHOWSORT", rVar);
                    rVar.L(iC);
                    return textInformationFrameI7;
                }
                if (iJ == 1953919848) {
                    TextInformationFrame textInformationFrameI8 = i(iJ, "TVSHOW", rVar);
                    rVar.L(iC);
                    return textInformationFrameI8;
                }
                if (iJ == 757935405) {
                    Id3Frame id3FrameF = f(rVar, iC);
                    rVar.L(iC);
                    return id3FrameF;
                }
            } else {
                int i2 = 16777215 & iJ;
                if (i2 == 6516084) {
                    CommentFrame commentFrameB = b(iJ, rVar);
                    rVar.L(iC);
                    return commentFrameB;
                }
                if (i2 != 7233901 && i2 != 7631467) {
                    if (i2 != 6516589 && i2 != 7828084) {
                        if (i2 == 6578553) {
                            TextInformationFrame textInformationFrameI9 = i(iJ, "TDRC", rVar);
                            rVar.L(iC);
                            return textInformationFrameI9;
                        }
                        if (i2 == 4280916) {
                            TextInformationFrame textInformationFrameI10 = i(iJ, "TPE1", rVar);
                            rVar.L(iC);
                            return textInformationFrameI10;
                        }
                        if (i2 == 7630703) {
                            TextInformationFrame textInformationFrameI11 = i(iJ, "TSSE", rVar);
                            rVar.L(iC);
                            return textInformationFrameI11;
                        }
                        if (i2 == 6384738) {
                            TextInformationFrame textInformationFrameI12 = i(iJ, "TALB", rVar);
                            rVar.L(iC);
                            return textInformationFrameI12;
                        }
                        if (i2 == 7108978) {
                            TextInformationFrame textInformationFrameI13 = i(iJ, "USLT", rVar);
                            rVar.L(iC);
                            return textInformationFrameI13;
                        }
                        if (i2 == 6776174) {
                            TextInformationFrame textInformationFrameI14 = i(iJ, "TCON", rVar);
                            rVar.L(iC);
                            return textInformationFrameI14;
                        }
                        if (i2 == 6779504) {
                            TextInformationFrame textInformationFrameI15 = i(iJ, "TIT1", rVar);
                            rVar.L(iC);
                            return textInformationFrameI15;
                        }
                    } else {
                        TextInformationFrame textInformationFrameI16 = i(iJ, "TCOM", rVar);
                        rVar.L(iC);
                        return textInformationFrameI16;
                    }
                } else {
                    TextInformationFrame textInformationFrameI17 = i(iJ, "TIT2", rVar);
                    rVar.L(iC);
                    return textInformationFrameI17;
                }
            }
            e5.k.b("MetadataUtil", "Skipped unknown metadata entry: " + a.a(iJ));
            rVar.L(iC);
            return null;
        } catch (Throwable th2) {
            rVar.L(iC);
            throw th2;
        }
    }

    @Nullable
    public static TextInformationFrame e(int i, String str, r rVar) {
        int iJ = rVar.j();
        if (rVar.j() == 1684108385 && iJ >= 22) {
            rVar.M(10);
            int iE = rVar.E();
            if (iE > 0) {
                String str2 = "" + iE;
                int iE2 = rVar.E();
                if (iE2 > 0) {
                    str2 = str2 + "/" + iE2;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        e5.k.h("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i));
        return null;
    }

    @Nullable
    public static MdtaMetadataEntry g(r rVar, int i, String str) {
        while (true) {
            int iC = rVar.c();
            if (iC < i) {
                int iJ = rVar.j();
                if (rVar.j() == 1684108385) {
                    int iJ2 = rVar.j();
                    int iJ3 = rVar.j();
                    int i2 = iJ - 16;
                    byte[] bArr = new byte[i2];
                    rVar.h(bArr, 0, i2);
                    return new MdtaMetadataEntry(str, bArr, iJ3, iJ2);
                }
                rVar.L(iC + iJ);
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011 */
    @Nullable
    public static TextInformationFrame h(r rVar) {
        String str;
        int iK = k(rVar);
        if (iK > 0) {
            String[] strArr = a;
            if (iK <= strArr.length) {
                str = strArr[iK - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame("TCON", null, str);
        }
        e5.k.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    @Nullable
    public static TextInformationFrame i(int i, String str, r rVar) {
        int iJ = rVar.j();
        if (rVar.j() == 1684108385) {
            rVar.M(8);
            return new TextInformationFrame(str, null, rVar.t(iJ - 16));
        }
        e5.k.h("MetadataUtil", "Failed to parse text attribute: " + a.a(i));
        return null;
    }

    @Nullable
    public static Id3Frame j(int i, String str, r rVar, boolean z, boolean z3) {
        int iK = k(rVar);
        if (z3) {
            iK = Math.min(1, iK);
        }
        if (iK >= 0) {
            if (z) {
                return new TextInformationFrame(str, null, Integer.toString(iK));
            }
            return new CommentFrame("und", str, Integer.toString(iK));
        }
        e5.k.h("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i));
        return null;
    }
}
