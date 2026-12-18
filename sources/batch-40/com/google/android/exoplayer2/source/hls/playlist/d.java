package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.ext.Timestamps;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.upstream.e;
import e5.f0;
import e5.h0;
import e5.n;
import j3.j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HlsPlaylistParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements e.a<o4.d> {
    public final b a;
    public static final Pattern b = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern c = Pattern.compile("VIDEO=\"(.+?)\"");
    public static final Pattern d = Pattern.compile("AUDIO=\"(.+?)\"");
    public static final Pattern e = Pattern.compile("SUBTITLES=\"(.+?)\"");
    public static final Pattern f = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    public static final Pattern g = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern h = Pattern.compile("CHANNELS=\"(.+?)\"");
    public static final Pattern i = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern j = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern k = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern l = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern m = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern n = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern o = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern p = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern q = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern r = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern s = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern t = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern u = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern v = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern w = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern x = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern y = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern z = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern A = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern B = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern C = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern D = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern E = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern F = b("AUTOSELECT");
    public static final Pattern G = b("DEFAULT");
    public static final Pattern H = b("FORCED");
    public static final Pattern I = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: compiled from: HlsPlaylistParser.java */
    public static class a {
        public final BufferedReader a;
        public final Queue<String> b;

        @Nullable
        public String c;

        public boolean a() throws IOException {
            String strTrim;
            if (this.c != null) {
                return true;
            }
            if (!this.b.isEmpty()) {
                this.c = (String) e5.a.e(this.b.poll());
                return true;
            }
            do {
                String line = this.a.readLine();
                this.c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public a(Queue<String> queue, BufferedReader bufferedReader) {
            this.b = queue;
            this.a = bufferedReader;
        }

        public String b() throws IOException {
            if (a()) {
                String str = this.c;
                this.c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public d() {
        this(b.n);
    }

    @Nullable
    public static b.b c(ArrayList<b.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b.b bVar = arrayList.get(i2);
            if (str.equals(bVar.d)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    public static b.b d(ArrayList<b.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b.b bVar = arrayList.get(i2);
            if (str.equals(bVar.e)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    public static b.b e(ArrayList<b.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b.b bVar = arrayList.get(i2);
            if (str.equals(bVar.c)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    public static String q(String str, Pattern pattern, Map<String, String> map) {
        return p(str, pattern, null, map);
    }

    public static int v(BufferedReader bufferedReader, boolean z2, int i2) throws IOException {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !h0.a0(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    public d(b bVar) {
        this.a = bVar;
    }

    public static Pattern b(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    @Nullable
    public static DrmInitData.SchemeData h(String str, String str2, Map<String, String> map) throws ParserException {
        String strP = p(str, w, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strT = t(str, x, map);
            return new DrmInitData.SchemeData(j.d, "video/mp4", Base64.decode(strT.substring(strT.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(j.d, "hls", h0.W(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strP)) {
            return null;
        }
        String strT2 = t(str, x, map);
        byte[] bArrDecode = Base64.decode(strT2.substring(strT2.indexOf(44)), 0);
        UUID uuid = j.e;
        return new DrmInitData.SchemeData(uuid, "video/mp4", u3.j.a(uuid, bArrDecode));
    }

    public static String i(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x02a4 */
    public static b l(a aVar, String str) throws IOException {
        String strE;
        String str2;
        int i2;
        String str3;
        String str4;
        int i3;
        float f2;
        String str5;
        int i5;
        int i6;
        ArrayList arrayList;
        boolean z2;
        int i7;
        int i8;
        String str6 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (!aVar.a()) {
                ArrayList arrayList10 = arrayList6;
                ArrayList arrayList11 = arrayList9;
                ArrayList arrayList12 = arrayList8;
                boolean z5 = z3;
                ArrayList arrayList13 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i9 = 0;
                while (i9 < arrayList2.size()) {
                    b.b bVar = (b.b) arrayList2.get(i9);
                    if (hashSet.add(bVar.a)) {
                        e5.a.f(bVar.b.g == null);
                        arrayList13.add(bVar.a(bVar.b.k(new Metadata(new Metadata.Entry[]{new HlsTrackMetadataEntry(null, null, (List) e5.a.e((ArrayList) map.get(bVar.a)))}))));
                    }
                    i9++;
                    hashSet = hashSet;
                    map = map;
                }
                List listEmptyList = null;
                Format format = null;
                int i10 = 0;
                while (i10 < arrayList7.size()) {
                    String str7 = (String) arrayList7.get(i10);
                    String strT = t(str7, C, map2);
                    String strT2 = t(str7, B, map2);
                    String strQ = q(str7, x, map2);
                    Uri uriD = strQ == null ? null : f0.d(str6, strQ);
                    String strQ2 = q(str7, A, map2);
                    int iS = s(str7);
                    int iR = r(str7, map2);
                    ArrayList arrayList14 = arrayList7;
                    StringBuilder sb = new StringBuilder();
                    sb.append(strT);
                    Format format2 = format;
                    sb.append(":");
                    sb.append(strT2);
                    String string = sb.toString();
                    ArrayList arrayList15 = arrayList13;
                    boolean z6 = z4;
                    Metadata metadata = new Metadata(new Metadata.Entry[]{new HlsTrackMetadataEntry(strT, strT2, Collections.emptyList())});
                    String strT3 = t(str7, z, map2);
                    strT3.hashCode();
                    switch (strT3) {
                        case "SUBTITLES":
                            b.b bVarD = d(arrayList2, strT);
                            if (bVarD != null) {
                                String strD = h0.D(bVarD.b.f, 3);
                                strE = n.e(strD);
                                str2 = strD;
                            } else {
                                strE = null;
                                str2 = null;
                            }
                            arrayList5.add(new b.a(uriD, Format.u(string, strT2, "application/x-mpegURL", strE == null ? "text/vtt" : strE, str2, -1, iS, iR, strQ2).k(metadata), strT, strT2));
                            format = format2;
                            break;
                        case "CLOSED-CAPTIONS":
                            String strT4 = t(str7, E, map2);
                            if (strT4.startsWith("CC")) {
                                i2 = Integer.parseInt(strT4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                i2 = Integer.parseInt(strT4.substring(7));
                                str3 = "application/cea-708";
                            }
                            int i11 = i2;
                            String str8 = str3;
                            if (listEmptyList == null) {
                                listEmptyList = new ArrayList();
                            }
                            listEmptyList.add(Format.v(string, strT2, null, str8, null, -1, iS, iR, strQ2, i11));
                            format = format2;
                            break;
                        case "AUDIO":
                            b.b bVarC = c(arrayList2, strT);
                            String strD2 = bVarC != null ? h0.D(bVarC.b.f, 1) : null;
                            String strE2 = strD2 != null ? n.e(strD2) : null;
                            String strQ3 = q(str7, h, map2);
                            if (strQ3 != null) {
                                int i12 = Integer.parseInt(h0.v0(strQ3, "/")[0]);
                                if ("audio/eac3".equals(strE2) && strQ3.endsWith("/JOC")) {
                                    strE2 = "audio/eac3-joc";
                                }
                                str4 = strE2;
                                i3 = i12;
                            } else {
                                str4 = strE2;
                                i3 = -1;
                            }
                            Format formatM = Format.m(string, strT2, "application/x-mpegURL", str4, strD2, null, -1, i3, -1, null, iS, iR, strQ2);
                            if (uriD != null) {
                                arrayList4.add(new b.a(uriD, formatM.k(metadata), strT, strT2));
                                format = format2;
                                break;
                            } else {
                                format = formatM;
                                break;
                            }
                            break;
                        case "VIDEO":
                            b.b bVarE = e(arrayList2, strT);
                            if (bVarE != null) {
                                Format format3 = bVarE.b;
                                String strD3 = h0.D(format3.f, 2);
                                int i13 = format3.n;
                                int i14 = format3.o;
                                f2 = format3.p;
                                str5 = strD3;
                                i5 = i13;
                                i6 = i14;
                            } else {
                                f2 = -1.0f;
                                str5 = null;
                                i5 = -1;
                                i6 = -1;
                            }
                            Format formatK = Format.A(string, strT2, "application/x-mpegURL", str5 != null ? n.e(str5) : null, str5, null, -1, i5, i6, f2, null, iS, iR).k(metadata);
                            if (uriD != null) {
                                arrayList3.add(new b.a(uriD, formatK, strT, strT2));
                                break;
                            }
                        default:
                            format = format2;
                            break;
                    }
                    i10++;
                    str6 = str;
                    arrayList7 = arrayList14;
                    arrayList13 = arrayList15;
                    z4 = z6;
                }
                ArrayList arrayList16 = arrayList13;
                Format format4 = format;
                if (z4) {
                    listEmptyList = Collections.emptyList();
                }
                return new b(str, arrayList11, arrayList16, arrayList3, arrayList4, arrayList5, arrayList10, format4, listEmptyList, z5, map2, arrayList12);
            }
            String strB = aVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList9.add(strB);
            }
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map2.put(t(strB, B, map2), t(strB, I, map2));
            } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                z3 = true;
            } else {
                if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList7.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataH = h(strB, p(strB, v, "identity", map2), map2);
                    if (schemeDataH != null) {
                        arrayList = arrayList6;
                        z2 = z3;
                        arrayList8.add(new DrmInitData(i(t(strB, u, map2)), new DrmInitData.SchemeData[]{schemeDataH}));
                    } else {
                        arrayList = arrayList6;
                        z2 = z3;
                    }
                } else {
                    arrayList = arrayList6;
                    z2 = z3;
                    if (strB.startsWith("#EXT-X-STREAM-INF")) {
                        boolean zContains = z4 | strB.contains("CLOSED-CAPTIONS=NONE");
                        int iJ = j(strB, g);
                        o(strB, b, -1);
                        String strQ4 = q(strB, i, map2);
                        String strQ5 = q(strB, j, map2);
                        if (strQ5 != null) {
                            String[] strArrSplit = strQ5.split("x");
                            int i15 = Integer.parseInt(strArrSplit[0]);
                            int i16 = Integer.parseInt(strArrSplit[1]);
                            if (i15 <= 0 || i16 <= 0) {
                                i16 = -1;
                                i15 = -1;
                            }
                            i8 = i16;
                            i7 = i15;
                        } else {
                            i7 = -1;
                            i8 = -1;
                        }
                        String strQ6 = q(strB, k, map2);
                        float f3 = strQ6 != null ? Float.parseFloat(strQ6) : -1.0f;
                        String strQ7 = q(strB, c, map2);
                        String strQ8 = q(strB, d, map2);
                        String strQ9 = q(strB, e, map2);
                        String strQ10 = q(strB, f, map2);
                        if (!aVar.a()) {
                            throw new ParserException("#EXT-X-STREAM-INF tag must be followed by another line");
                        }
                        Uri uriD2 = f0.d(str6, u(aVar.b(), map2));
                        arrayList2.add(new b.b(uriD2, Format.A(Integer.toString(arrayList2.size()), null, "application/x-mpegURL", null, strQ4, null, iJ, i7, i8, f3, null, 0, 0), strQ7, strQ8, strQ9, strQ10));
                        ArrayList arrayList17 = (ArrayList) map.get(uriD2);
                        if (arrayList17 == null) {
                            arrayList17 = new ArrayList();
                            map.put(uriD2, arrayList17);
                        }
                        arrayList17.add(new HlsTrackMetadataEntry.VariantInfo(iJ, strQ7, strQ8, strQ9, strQ10));
                        z4 = zContains;
                    }
                }
                z3 = z2;
                arrayList6 = arrayList;
                arrayList8 = arrayList8;
                arrayList9 = arrayList9;
            }
            arrayList = arrayList6;
            z2 = z3;
            z3 = z2;
            arrayList6 = arrayList;
            arrayList8 = arrayList8;
            arrayList9 = arrayList9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01bf */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v17 */
    /* JADX WARN: Type inference failed for: r26v18 */
    /* JADX WARN: Type inference failed for: r26v19 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v20 */
    /* JADX WARN: Type inference failed for: r26v21 */
    /* JADX WARN: Type inference failed for: r26v22 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r45v0 */
    /* JADX WARN: Type inference failed for: r45v1 */
    /* JADX WARN: Type inference failed for: r45v10 */
    /* JADX WARN: Type inference failed for: r45v11 */
    /* JADX WARN: Type inference failed for: r45v12 */
    /* JADX WARN: Type inference failed for: r45v13 */
    /* JADX WARN: Type inference failed for: r45v14 */
    /* JADX WARN: Type inference failed for: r45v15 */
    /* JADX WARN: Type inference failed for: r45v16 */
    /* JADX WARN: Type inference failed for: r45v17 */
    /* JADX WARN: Type inference failed for: r45v18 */
    /* JADX WARN: Type inference failed for: r45v19 */
    /* JADX WARN: Type inference failed for: r45v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r45v20 */
    /* JADX WARN: Type inference failed for: r45v21 */
    /* JADX WARN: Type inference failed for: r45v3 */
    /* JADX WARN: Type inference failed for: r45v4 */
    /* JADX WARN: Type inference failed for: r45v5 */
    /* JADX WARN: Type inference failed for: r45v6 */
    /* JADX WARN: Type inference failed for: r45v7 */
    /* JADX WARN: Type inference failed for: r45v8 */
    /* JADX WARN: Type inference failed for: r45v9 */
    public static c m(b bVar, a aVar, String str) throws IOException {
        String strB;
        long j2;
        long j3;
        TreeMap treeMap;
        DrmInitData drmInitData;
        b bVar2 = bVar;
        boolean z2 = ((o4.d) bVar2).c;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TreeMap treeMap2 = new TreeMap();
        String str2 = "";
        char c2 = 0;
        int i2 = 1;
        ?? r26 = z2;
        long jG = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        String strP = "";
        int i3 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        ?? r45 = 0;
        int i8 = 0;
        int iJ = 1;
        String strT = null;
        String strI = null;
        long jA = 0;
        long j5 = 0;
        DrmInitData drmInitData2 = null;
        long j6 = 0;
        long jK = 0;
        DrmInitData drmInitData3 = null;
        String str3 = null;
        long j7 = -1;
        long j8 = 0;
        c.a aVar2 = null;
        while (true) {
            long j9 = 0;
            while (true) {
                if (!aVar.a()) {
                    return new c(i5, str, arrayList2, jG, jA, i3, i6, j5, iJ, j4, r26 == true ? 1 : 0, i7, jA != 0, drmInitData2, arrayList);
                }
                strB = aVar.b();
                if (strB.startsWith("#EXT")) {
                    arrayList2.add(strB);
                }
                if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                    String strT2 = t(strB, n, map);
                    if ("VOD".equals(strT2)) {
                        i5 = i2;
                    } else if ("EVENT".equals(strT2)) {
                        i5 = 2;
                    }
                } else if (strB.startsWith("#EXT-X-START")) {
                    jG = (long) (g(strB, r) * 1000000.0d);
                } else if (strB.startsWith("#EXT-X-MAP")) {
                    String strT3 = t(strB, x, map);
                    String strQ = q(strB, t, map);
                    if (strQ != null) {
                        String[] strArrSplit = strQ.split("@");
                        long j10 = Long.parseLong(strArrSplit[c2]);
                        if (strArrSplit.length > i2) {
                            j6 = Long.parseLong(strArrSplit[i2]);
                        }
                        j3 = j10;
                        j2 = j6;
                    } else {
                        j2 = j6;
                        j3 = j7;
                    }
                    if (strT != null && str3 == null) {
                        throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                    aVar2 = new c.a(strT3, j2, j3, strT, str3);
                    c2 = 0;
                    j6 = 0;
                    j7 = -1;
                } else {
                    if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                        j4 = ((long) j(strB, l)) * Timestamps.NANOS_PER_MILLISECOND;
                        r26 = r26;
                        r45 = r45;
                    } else if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        jK = k(strB, o);
                        j5 = jK;
                        r26 = r26;
                        r45 = r45;
                    } else if (strB.startsWith("#EXT-X-VERSION")) {
                        iJ = j(strB, m);
                        r26 = r26;
                        r45 = r45;
                    } else {
                        if (strB.startsWith("#EXT-X-DEFINE")) {
                            String strQ2 = q(strB, J, map);
                            if (strQ2 != null) {
                                String str4 = (String) bVar2.l.get(strQ2);
                                if (str4 != null) {
                                    map.put(strQ2, str4);
                                }
                            } else {
                                map.put(t(strB, B, map), t(strB, I, map));
                            }
                        } else if (strB.startsWith("#EXTINF")) {
                            long jG2 = (long) (g(strB, p) * 1000000.0d);
                            strP = p(strB, q, str2, map);
                            j9 = jG2;
                            r26 = r26;
                            r45 = r45;
                        } else if (strB.startsWith("#EXT-X-KEY")) {
                            String strT4 = t(strB, u, map);
                            String strP2 = p(strB, v, "identity", map);
                            if ("NONE".equals(strT4)) {
                                treeMap2.clear();
                                strT = null;
                                drmInitData3 = null;
                                str3 = null;
                                r26 = r26;
                                r45 = r45;
                            } else {
                                String strQ3 = q(strB, y, map);
                                if (!"identity".equals(strP2)) {
                                    if (strI == null) {
                                        strI = i(strT4);
                                    }
                                    DrmInitData.SchemeData schemeDataH = h(strB, strP2, map);
                                    if (schemeDataH != null) {
                                        treeMap2.put(strP2, schemeDataH);
                                        str3 = strQ3;
                                        strT = null;
                                        drmInitData3 = null;
                                        r26 = r26;
                                        r45 = r45;
                                    } else {
                                        str3 = strQ3;
                                        strT = null;
                                        r26 = r26;
                                        r45 = r45;
                                    }
                                } else if ("AES-128".equals(strT4)) {
                                    strT = t(strB, x, map);
                                    str3 = strQ3;
                                    r26 = r26;
                                    r45 = r45;
                                } else {
                                    str3 = strQ3;
                                    strT = null;
                                    r26 = r26;
                                    r45 = r45;
                                }
                            }
                        } else if (strB.startsWith("#EXT-X-BYTERANGE")) {
                            String[] strArrSplit2 = t(strB, s, map).split("@");
                            j7 = Long.parseLong(strArrSplit2[0]);
                            r26 = r26;
                            r45 = r45;
                            if (strArrSplit2.length > i2) {
                                j6 = Long.parseLong(strArrSplit2[i2]);
                                r26 = r26;
                                r45 = r45;
                            }
                        } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                            i6 = Integer.parseInt(strB.substring(strB.indexOf(58) + i2));
                            i3 = i2;
                            r26 = r26;
                            r45 = r45;
                        } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                            i8++;
                            r26 = r26;
                            r45 = r45;
                        } else if (!strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                            if (strB.equals("#EXT-X-GAP")) {
                                r45 = i2;
                                r26 = r26;
                            } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                r26 = i2;
                                r45 = r45;
                            } else if (strB.equals("#EXT-X-ENDLIST")) {
                                i7 = i2;
                                r26 = r26;
                                r45 = r45;
                            } else if (!strB.startsWith("#")) {
                                break;
                            }
                        } else if (jA == 0) {
                            jA = j.a(h0.m0(strB.substring(strB.indexOf(58) + i2))) - j8;
                            r26 = r26;
                            r45 = r45;
                        }
                        bVar2 = bVar;
                        treeMap2 = treeMap2;
                        str2 = str2;
                        c2 = 0;
                        i2 = 1;
                    }
                    c2 = 0;
                }
            }
            String hexString = strT == null ? null : str3 != null ? str3 : Long.toHexString(jK);
            long j11 = jK + 1;
            long j12 = j7 == -1 ? 0L : j6;
            if (drmInitData3 != null || treeMap2.isEmpty()) {
                treeMap = treeMap2;
                drmInitData = drmInitData3;
            } else {
                treeMap = treeMap2;
                DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap2.values().toArray(new DrmInitData.SchemeData[0]);
                drmInitData = new DrmInitData(strI, schemeDataArr);
                if (drmInitData2 == null) {
                    DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
                    for (int i9 = 0; i9 < schemeDataArr.length; i9++) {
                        schemeDataArr2[i9] = schemeDataArr[i9].c(null);
                    }
                    drmInitData2 = new DrmInitData(strI, schemeDataArr2);
                }
            }
            arrayList.add(new c.a(u(strB, map), aVar2, strP, j9, i8, j8, drmInitData, strT, hexString, j12, j7, r45));
            j8 += j9;
            if (j7 != -1) {
                j12 += j7;
            }
            j6 = j12;
            bVar2 = bVar;
            drmInitData3 = drmInitData;
            j7 = -1;
            treeMap2 = treeMap;
            str2 = str2;
            strP = str2;
            jK = j11;
            c2 = 0;
            i2 = 1;
            r45 = 0;
            r26 = r26;
        }
    }

    public static int r(String str, Map<String, String> map) {
        String strQ = q(str, D, map);
        if (TextUtils.isEmpty(strQ)) {
            return 0;
        }
        String[] strArrU0 = h0.u0(strQ, ",");
        int i2 = h0.s(strArrU0, "public.accessibility.describes-video") ? 512 : 0;
        if (h0.s(strArrU0, "public.accessibility.transcribes-spoken-dialog")) {
            i2 |= 4096;
        }
        if (h0.s(strArrU0, "public.accessibility.describes-music-and-sound")) {
            i2 |= 1024;
        }
        return h0.s(strArrU0, "public.easy-to-read") ? i2 | 8192 : i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static int s(String str) {
        boolean zN = n(str, G, false);
        ?? r0 = zN;
        if (n(str, H, false)) {
            r0 = (zN ? 1 : 0) | 2;
        }
        return n(str, F, false) ? r0 | 4 : r0;
    }

    public static String u(String str, Map<String, String> map) {
        Matcher matcher = K.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    @Override // com.google.android.exoplayer2.upstream.e.a
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public o4.d parse(Uri uri, InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!a(bufferedReader)) {
                throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    h0.n(bufferedReader);
                    throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        b bVarL = l(new a(arrayDeque, bufferedReader), uri.toString());
                        h0.n(bufferedReader);
                        return bVarL;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    c cVarM = m(this.a, new a(arrayDeque, bufferedReader), uri.toString());
                    h0.n(bufferedReader);
                    return cVarM;
                }
            }
        } catch (Throwable th) {
            h0.n(bufferedReader);
            throw th;
        }
    }

    public static boolean a(BufferedReader bufferedReader) throws IOException {
        int i2 = bufferedReader.read();
        if (i2 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i2 = bufferedReader.read();
        }
        int iV = v(bufferedReader, true, i2);
        for (int i3 = 0; i3 < 7; i3++) {
            if (iV != "#EXTM3U".charAt(i3)) {
                return false;
            }
            iV = bufferedReader.read();
        }
        return h0.a0(v(bufferedReader, false, iV));
    }

    public static double g(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(t(str, pattern, Collections.emptyMap()));
    }

    public static int j(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(t(str, pattern, Collections.emptyMap()));
    }

    public static long k(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(t(str, pattern, Collections.emptyMap()));
    }

    public static boolean n(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1).equals("YES");
        }
        return z2;
    }

    public static int o(String str, Pattern pattern, int i2) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return i2;
    }

    public static String p(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        if (!map.isEmpty() && str2 != null) {
            return u(str2, map);
        }
        return str2;
    }

    public static String t(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String strQ = q(str, pattern, map);
        if (strQ != null) {
            return strQ;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }
}
