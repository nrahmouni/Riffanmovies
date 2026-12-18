package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.r;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.C;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g implements C {
    public static final Pattern a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern b = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern c = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern d = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern e = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern f = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern g = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern h = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern i = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern j = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern k = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern l = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern m = Pattern.compile("METHOD=(NONE|AES-128)");
    public static final Pattern n = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern o = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern p = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern q = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern r = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern s = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern t = Pattern.compile("AUTOSELECT".concat("=(NO|YES)"));
    public static final Pattern u = Pattern.compile("DEFAULT".concat("=(NO|YES)"));
    public static final Pattern v = Pattern.compile("FORCED".concat("=(NO|YES)"));

    /* JADX WARN: Multi-variable type inference failed */
    public static d b(f fVar, String str) throws r {
        String str2;
        int i2;
        String hexString;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i3 = 2;
        String str3 = null;
        long j2 = 0;
        int i4 = 0;
        int i5 = 1;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        c cVar = null;
        String strA = null;
        String strB = null;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z = false;
        int i10 = 0;
        int i11 = 0;
        boolean zEquals = false;
        int i12 = 1;
        while (true) {
            long j9 = -1;
            while (true) {
                if (!fVar.a()) {
                    return new d(i6, str, j3, j5, i7, i8, i9, i12, j4, z, j5 != 0, cVar, arrayList, arrayList2);
                }
                if (fVar.a()) {
                    str2 = fVar.c;
                    fVar.c = str3;
                } else {
                    str2 = str3;
                }
                if (str2.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                    String strB2 = b(str2, g);
                    if ("VOD".equals(strB2)) {
                        i6 = i5;
                    } else if ("EVENT".equals(strB2)) {
                        i6 = i3;
                    } else {
                        i3 = 2;
                        str3 = null;
                        j2 = 0;
                        i4 = 0;
                        i5 = 1;
                    }
                } else if (str2.startsWith("#EXT-X-START")) {
                    j3 = (long) (Double.parseDouble(b(str2, j)) * 1000000.0d);
                } else {
                    if (str2.startsWith("#EXT-X-MAP")) {
                        break;
                    }
                    if (str2.startsWith("#EXT-X-TARGETDURATION")) {
                        j4 = 1000000 * ((long) Integer.parseInt(b(str2, e)));
                    } else if (str2.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        i10 = Integer.parseInt(b(str2, h));
                        i9 = i10;
                    } else if (str2.startsWith("#EXT-X-VERSION")) {
                        i12 = Integer.parseInt(b(str2, f));
                    } else if (str2.startsWith("#EXTINF")) {
                        j8 = (long) (Double.parseDouble(b(str2, i)) * 1000000.0d);
                    } else if (str2.startsWith("#EXT-X-KEY")) {
                        zEquals = "AES-128".equals(b(str2, m));
                        if (zEquals) {
                            strB = b(str2, n);
                            strA = a(str2, o);
                        } else {
                            str3 = null;
                            strA = null;
                            strB = null;
                        }
                    } else if (str2.startsWith("#EXT-X-BYTERANGE")) {
                        String[] strArrSplit = b(str2, k).split("@");
                        j9 = Long.parseLong(strArrSplit[i4]);
                        if (strArrSplit.length > i5) {
                            j6 = Long.parseLong(strArrSplit[i5]);
                        }
                    } else if (str2.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                        i8 = Integer.parseInt(str2.substring(str2.indexOf(58) + i5));
                        i7 = i5;
                    } else if (str2.equals("#EXT-X-DISCONTINUITY")) {
                        i11++;
                    } else if (str2.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                        if (j5 == j2) {
                            String strSubstring = str2.substring(str2.indexOf(58) + i5);
                            Matcher matcher = z.f.matcher(strSubstring);
                            if (!matcher.matches()) {
                                throw new r("Invalid date/time format: " + strSubstring);
                            }
                            if (matcher.group(9) == null || matcher.group(9).equalsIgnoreCase("Z")) {
                                i2 = i4;
                            } else {
                                i2 = Integer.parseInt(matcher.group(13)) + (Integer.parseInt(matcher.group(12)) * 60);
                                if (matcher.group(11).equals("-")) {
                                    i2 *= -1;
                                }
                            }
                            GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                            gregorianCalendar.clear();
                            gregorianCalendar.set(Integer.parseInt(matcher.group(i5)), Integer.parseInt(matcher.group(i3)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                            if (!TextUtils.isEmpty(matcher.group(8))) {
                                gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
                            }
                            long timeInMillis = gregorianCalendar.getTimeInMillis();
                            if (i2 != 0) {
                                timeInMillis -= (long) (i2 * 60000);
                            }
                            int i13 = com.fyber.inneractive.sdk.player.exoplayer2.b.a;
                            j5 = (timeInMillis == -9223372036854775807L ? -9223372036854775807L : timeInMillis * 1000) - j7;
                        }
                        i3 = 2;
                        str3 = null;
                        j2 = 0;
                        i4 = 0;
                        i5 = 1;
                    } else if (str2.startsWith("#EXT-X-DATERANGE")) {
                        arrayList2.add(str2);
                        i3 = 2;
                        str3 = null;
                        j2 = 0;
                        i4 = 0;
                        i5 = 1;
                    } else if (!str2.startsWith("#")) {
                        if (zEquals) {
                            hexString = strA != null ? strA : Integer.toHexString(i10);
                        } else {
                            hexString = null;
                        }
                        int i14 = i10 + 1;
                        if (j9 == -1) {
                            j6 = 0;
                        }
                        arrayList.add(new c(str2, j8, i11, j7, zEquals, strB, hexString, j6, j9));
                        j7 += j8;
                        if (j9 != -1) {
                            j6 += j9;
                        }
                        i10 = i14;
                        j9 = -1;
                        i3 = 2;
                        str3 = null;
                        j2 = 0;
                        i4 = 0;
                        i5 = 1;
                        j8 = 0;
                    } else if (str2.equals("#EXT-X-ENDLIST")) {
                        i3 = 2;
                        str3 = null;
                        j2 = 0;
                        i4 = 0;
                        i5 = 1;
                        z = true;
                    } else {
                        i3 = 2;
                        str3 = null;
                        j2 = 0;
                        i4 = 0;
                        i5 = 1;
                    }
                    str3 = null;
                }
            }
            String strB3 = b(str2, n);
            String strA2 = a(str2, l);
            if (strA2 != null) {
                String[] strArrSplit2 = strA2.split("@");
                j9 = Long.parseLong(strArrSplit2[i4]);
                if (strArrSplit2.length > i5) {
                    j6 = Long.parseLong(strArrSplit2[i5]);
                }
            }
            cVar = new c(strB3, 0L, -1, -9223372036854775807L, false, null, null, j6, j9);
            j6 = j2;
            str3 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d */
    /* JADX WARN: Code duplicated, block: B:19:0x0045 */
    /* JADX WARN: Code duplicated, block: B:74:0x006b */
    /*  JADX ERROR: hn6rpj in pass: RegionMakerVisitor
        ny4cht.hn6rpj: Not found exit edge by exit block: B:21:0x0050
        	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
        	at r4kx2u.kjvsq2.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:99)
        	at r4kx2u.kjvsq2.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:181)
        	at r4kx2u.kjvsq2.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:73)
        	at r4kx2u.hn6rpj.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:45)
        	at r4kx2u.hn6rpj.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:64)
        	at r4kx2u.mye8t4.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:135)
        	at r4kx2u.hn6rpj.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:148)
        	at r4kx2u.hn6rpj.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:64)
        	at r4kx2u.mye8t4.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:157)
        	at r4kx2u.hn6rpj.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:148)
        	at r4kx2u.hn6rpj.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:64)
        	at r4kx2u.hn6rpj.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:23)
        */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.e a(android.net.Uri r7, com.fyber.inneractive.sdk.player.exoplayer2.upstream.j r8) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.g.a(android.net.Uri, com.fyber.inneractive.sdk.player.exoplayer2.upstream.j):com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.e");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa */
    /* JADX WARN: Code duplicated, block: B:72:0x0217 */
    /* JADX WARN: Multi-variable type inference failed */
    public static b a(f fVar, String str) throws r {
        String str2;
        int i2;
        String str3;
        int i3;
        int i4;
        String str4;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        o oVar = null;
        ArrayList arrayList4 = null;
        boolean zContains = false;
        while (fVar.a()) {
            if (fVar.a()) {
                str2 = fVar.c;
                fVar.c = null;
            } else {
                str2 = null;
            }
            if (str2.startsWith("#EXT-X-MEDIA")) {
                Matcher matcher = u.matcher(str2);
                boolean zEquals = matcher.find() ? matcher.group(1).equals("YES") : 0;
                Matcher matcher2 = v.matcher(str2);
                int i5 = zEquals | (matcher2.find() ? matcher2.group(1).equals("YES") : false ? 2 : 0);
                Matcher matcher3 = t.matcher(str2);
                int i6 = i5 | (matcher3.find() ? matcher3.group(1).equals("YES") : false ? 4 : 0);
                String strA = a(str2, n);
                String strB = b(str2, r);
                String strA2 = a(str2, q);
                String strB2 = b(str2, p);
                strB2.getClass();
                switch (strB2) {
                    case "SUBTITLES":
                        arrayList3.add(new a(strA, new o(strB, "application/x-mpegURL", "text/vtt", null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i6, strA2, -1, Long.MAX_VALUE, null, null, null)));
                        break;
                    case "CLOSED-CAPTIONS":
                        String strB3 = b(str2, s);
                        if (strB3.startsWith("CC")) {
                            i2 = Integer.parseInt(strB3.substring(2));
                            str3 = "application/cea-608";
                        } else {
                            i2 = Integer.parseInt(strB3.substring(7));
                            str3 = "application/cea-708";
                        }
                        int i7 = i2;
                        String str5 = str3;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(new o(strB, null, str5, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i6, strA2, i7, Long.MAX_VALUE, null, null, null));
                        break;
                    case "AUDIO":
                        o oVar2 = new o(strB, "application/x-mpegURL", null, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i6, strA2, -1, Long.MAX_VALUE, null, null, null);
                        if (strA != null) {
                            arrayList2.add(new a(strA, oVar2));
                            break;
                        } else {
                            oVar = oVar2;
                            break;
                        }
                        break;
                }
            } else if (str2.startsWith("#EXT-X-STREAM-INF")) {
                int i8 = Integer.parseInt(b(str2, b));
                String strA3 = a(str2, a);
                if (strA3 != null) {
                    i8 = Integer.parseInt(strA3);
                }
                int i9 = i8;
                String strA4 = a(str2, c);
                String strA5 = a(str2, d);
                zContains |= str2.contains("CLOSED-CAPTIONS=NONE");
                if (strA5 != null) {
                    String[] strArrSplit = strA5.split("x");
                    int i10 = Integer.parseInt(strArrSplit[0]);
                    int i11 = Integer.parseInt(strArrSplit[1]);
                    if (i10 <= 0 || i11 <= 0) {
                        i3 = -1;
                        i4 = -1;
                    } else {
                        i4 = i11;
                        i3 = i10;
                    }
                } else {
                    i3 = -1;
                    i4 = -1;
                }
                if (fVar.a()) {
                    str4 = fVar.c;
                    fVar.c = null;
                } else {
                    str4 = null;
                }
                if (hashSet.add(str4)) {
                    arrayList.add(new a(str4, new o(Integer.toString(arrayList.size()), "application/x-mpegURL", null, strA4, i9, -1, i3, i4, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, null, null)));
                }
            }
        }
        return new b(str, arrayList, arrayList2, arrayList3, oVar, zContains ? Collections.emptyList() : arrayList4);
    }

    public static String b(String str, Pattern pattern) throws r {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new r("Couldn't match " + pattern.pattern() + " in " + str);
    }

    public static String a(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}
