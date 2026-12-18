package com.ironsource.adqualitysdk.sdk.i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ii {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f354 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f355 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f356;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final String[] f357;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f358;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final d f359;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final SQLiteDatabase f360;

    public static class d extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f361 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f362 = {151, 301, 303, 299, 298, 301, 308, 288, 267, 275, 276, 278, 270, 265, 271, 268, 245, 264, 303, 309, 304, 20, '>', 'V', 'N', 'L', ':', 'F', 'f', 'k', 'K', '&', 'B', 'O', 'H', '5', '<', 'U', 'I', 'G', 'K', 'M', 'Q', '8', ':', 'V', 'N', 'L', ':', 'L', 'o', 'h', 'I', 'F', 'k', 'p', 'q', 's', 'i', 'j', 'p', 'E', '9', 'S', 'S', 'N', 'P', 'N', '2', ':', 'Q', 'N', '7', '3', 'G', '4', '2', 'H', 'G', 'A', 'J', ':', '2', 'L', 'J', 'C', 'K', 'J'};

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f363 = 1;

        public d(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            int i3 = f363 + 123;
            f361 = i3 % 128;
            if ((i3 % 2 != 0 ? 'N' : 'P') != 'N') {
            } else {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m327(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (h.ﾒ) {
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = iArr[2];
                int i4 = iArr[3];
                char[] cArr = new char[i2];
                System.arraycopy(f362, i, cArr, 0, i2);
                if (bArr != null) {
                    char[] cArr2 = new char[i2];
                    h.ﾇ = 0;
                    char c = 0;
                    while (true) {
                        int i5 = h.ﾇ;
                        if (i5 >= i2) {
                            break;
                        }
                        if (bArr[i5] == 1) {
                            cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                        } else {
                            cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                        }
                        c = cArr2[i5];
                        h.ﾇ = i5 + 1;
                    }
                    cArr = cArr2;
                }
                if (i4 > 0) {
                    char[] cArr3 = new char[i2];
                    System.arraycopy(cArr, 0, cArr3, 0, i2);
                    int i6 = i2 - i4;
                    System.arraycopy(cArr3, 0, cArr, i6, i4);
                    System.arraycopy(cArr3, i4, cArr, 0, i6);
                }
                if (z) {
                    char[] cArr4 = new char[i2];
                    h.ﾇ = 0;
                    while (true) {
                        int i7 = h.ﾇ;
                        if (i7 >= i2) {
                            break;
                        }
                        cArr4[i7] = cArr[(i2 - i7) - 1];
                        h.ﾇ = i7 + 1;
                    }
                    cArr = cArr4;
                }
                if (i3 > 0) {
                    h.ﾇ = 0;
                    while (true) {
                        int i8 = h.ﾇ;
                        if (i8 >= i2) {
                            break;
                        }
                        cArr[i8] = (char) (cArr[i8] - iArr[2]);
                        h.ﾇ = i8 + 1;
                    }
                }
                str2 = new String(cArr);
            }
            return str2;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) throws UnsupportedEncodingException {
            boolean z;
            String strM327;
            boolean z2 = false;
            if (!sQLiteDatabase.isReadOnly()) {
                int i = f361 + 95;
                f363 = i % 128;
                if (i % 2 == 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    strM327 = m327(false, new int[]{0, 21, 197, 10}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001");
                } else {
                    strM327 = m327(false, new int[]{0, 21, 197, 10}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001");
                }
                sQLiteDatabase.execSQL(strM327.intern());
            }
            sQLiteDatabase.execSQL(m327(true, new int[]{21, 67, 0, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001").intern());
            int i2 = f363 + 121;
            f361 = i2 % 128;
            if (i2 % 2 == 0) {
                z2 = true;
            }
            if (z2) {
            } else {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m320() {
        f358 = (char) 5;
        f356 = new char[]{'v', 'a', 'l', 'k', 'e', 'y', ' ', '=', '?', '_', 's', 't', 'o', 'r', 'L', 'I', 'K', 'E', 'C', 'O', 'U', 'N', 'T', '(', ')'};
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m322(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m321((byte) (60 - TextUtils.lastIndexOf("", '0', 0)), "\u0001\u0002©", View.getDefaultSize(0, 0) + 3).intern(), str2);
        if ((this.f360.update(m321((byte) (33 - KeyEvent.keyCodeFromString("")), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", 8 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), contentValues, m321((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 110), "\u0004\u0000\u0006\u0007\b\u0007\u00ad", 7 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), new String[]{str}) == 0 ? '$' : ',') == '$') {
            int i = f354 + 7;
            f355 = i % 128;
            int i2 = i % 2;
            contentValues.put(m321((byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 16), "\u0004\u0000\u0089", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 4).intern(), str);
            this.f360.replace(m321((byte) ((Process.myPid() >> 22) + 33), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", View.MeasureSpec.getMode(0) + 8).intern(), null, contentValues);
        }
        int i3 = f355 + 75;
        f354 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            int i4 = 40 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m323(String str) {
        int i = f354 + 73;
        f355 = i % 128;
        int i2 = i % 2;
        this.f360.delete(m321((byte) (32 - ((byte) KeyEvent.getModifierMetaStateMask())), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", Process.getGidForName("") + 9).intern(), m321((byte) (82 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "\u0004\u0000\u0006\b\u0090", AndroidCharacter.getMirror('0') - '+').intern(), new String[]{str});
        int i3 = f355 + 115;
        f354 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 30 : 'R') != 30) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized HashMap<String, String> m325(String str, int i) {
        String string;
        HashMap<String, String> map;
        Cursor cursorQuery = null;
        try {
            String strReplace = str.replace('*', '%');
            String strIntern = m321((byte) (TextUtils.lastIndexOf("", '0') + 26), "\u0004\u0000\u0006\u0007\n\u0013\u0011\u0012\u0007\t", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 9).intern();
            String[] strArr = {strReplace};
            if (i <= 0) {
                int i2 = f355 + 95;
                f354 = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 5 / 0;
                }
                string = null;
            } else {
                string = Integer.toString(i);
            }
            cursorQuery = this.f360.query(m321((byte) (View.resolveSize(0, 0) + 33), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", 7 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), f357, strIntern, strArr, null, null, null, string);
            map = new HashMap<>();
            while (true) {
                if ((cursorQuery != null ? 'c' : '!') != 'c') {
                    break;
                }
                if ((cursorQuery.moveToNext() ? 'P' : ']') == ']') {
                    break;
                }
                try {
                    map.put(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m321((byte) (16 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0004\u0000\u0089", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 3).intern())), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m321((byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 61), "\u0001\u0002©", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3).intern())));
                } catch (IllegalArgumentException unused) {
                }
            }
            if ((cursorQuery == null ? '3' : '_') != '3') {
                cursorQuery.close();
            }
            int i4 = f354 + 31;
            f355 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized String m326(String str) {
        Throwable th;
        int i = f354 + 119;
        f355 = i % 128;
        int i2 = i % 2;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.f360.query(m321((byte) (AndroidCharacter.getMirror('0') - 15), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", TextUtils.indexOf((CharSequence) "", '0') + 9).intern(), f357, m321((byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 110), "\u0004\u0000\u0006\u0007\b\u0007\u00ad", 8 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), new String[]{str}, null, null, null);
            if (!(cursorQuery == null)) {
                try {
                    if (cursorQuery.moveToNext()) {
                        int i3 = f355 + 55;
                        f354 = i3 % 128;
                        String string = cursorQuery.getString((i3 % 2 != 0 ? '.' : (char) 6) != 6 ? cursorQuery.getColumnIndexOrThrow(m321((byte) ((ViewConfiguration.getDoubleTapTimeout() << 35) * 59), "\u0001\u0002©", 4 >> ExpandableListView.getPackedPositionType(1L)).intern()) : cursorQuery.getColumnIndexOrThrow(m321((byte) (61 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "\u0001\u0002©", ExpandableListView.getPackedPositionType(0L) + 3).intern()));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static {
        char c;
        m320();
        f357 = new String[]{m321((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 16), "\u0004\u0000\u0089", 3 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), m321((byte) (61 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0001\u0002©", 3 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern()};
        int i = f354 + 119;
        f355 = i % 128;
        if (i % 2 == 0) {
            c = 3;
        } else {
            c = 5;
        }
        if (c != 3) {
        } else {
            throw null;
        }
    }

    public ii(Context context, String str) {
        d dVar = new d(context, str);
        this.f359 = dVar;
        this.f360 = dVar.getWritableDatabase();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m321(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f356;
            char c = f358;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized int m324(String str) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.f360.query(m321((byte) (33 - View.MeasureSpec.getSize(0)), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", 8 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), new String[]{m321((byte) (70 - Color.green(0)), "\u0013\u000f\u0015\u0016\u0017\u0018\u0001\u0002\u0004\u0016", 10 - Color.argb(0, 0, 0, 0)).intern()}, m321((byte) (TextUtils.indexOf("", "", 0) + 25), "\u0004\u0000\u0006\u0007\n\u0013\u0011\u0012\u0007\t", 10 - View.resolveSize(0, 0)).intern(), new String[]{str.replace('*', '%')}, null, null, null);
            if (cursorQuery != null) {
                if ((cursorQuery.moveToFirst() ? (char) 20 : (char) 27) == 20) {
                    int i = f354 + 21;
                    f355 = i % 128;
                    int i2 = i % 2;
                    int i3 = cursorQuery.getInt(0);
                    int i4 = f354 + 21;
                    f355 = i4 % 128;
                    int i5 = i4 % 2;
                    cursorQuery.close();
                    return i3;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
