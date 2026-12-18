package com.ironsource;

import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface rj extends pm<Integer, Integer> {

    public static final class a {
        public static final a a = new a();
        public static final int b = 2201;
        public static final int c = 2203;
        public static final int d = 2005;
        public static final int e = 2210;
        public static final int f = 2006;
        public static final int g = 2204;
        public static final int h = 2507;
        public static final int i = 2211;
        public static final int j = 2212;

        private a() {
        }
    }

    public static final class b {
        public static final b a = new b();
        public static final int b = 2002;
        public static final int c = 2003;
        public static final int d = 2200;
        public static final int e = 2503;
        public static final int f = 2504;
        public static final int g = 2300;

        private b() {
        }
    }

    public static final class c implements rj {
        public Integer a(int i) throws IllegalArgumentException {
            int i2;
            if (i == 206) {
                i2 = b.e;
            } else if (i == 207) {
                i2 = b.f;
            } else if (i == 401) {
                i2 = a.b;
            } else if (i == 410) {
                i2 = a.i;
            } else if (i != 411) {
                switch (i) {
                    case R$styleable.AppCompatTheme_switchStyle /* 101 */:
                        i2 = d.b;
                        break;
                    case R$styleable.AppCompatTheme_textAppearanceLargePopupMenu /* 102 */:
                        i2 = d.c;
                        break;
                    case R$styleable.AppCompatTheme_textAppearanceListItem /* 103 */:
                        i2 = d.h;
                        break;
                    case R$styleable.AppCompatTheme_textAppearanceListItemSecondary /* 104 */:
                        i2 = d.d;
                        break;
                    case R$styleable.AppCompatTheme_textAppearanceListItemSmall /* 105 */:
                        i2 = d.e;
                        break;
                    default:
                        switch (i) {
                            case R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu /* 109 */:
                                i2 = d.g;
                                break;
                            case R$styleable.AppCompatTheme_textColorAlertDialogListItem /* 110 */:
                                i2 = d.f;
                                break;
                            case R$styleable.AppCompatTheme_textColorSearchUrl /* 111 */:
                                i2 = d.i;
                                break;
                            case R$styleable.AppCompatTheme_toolbarNavigationButtonStyle /* 112 */:
                                i2 = d.j;
                                break;
                            default:
                                switch (i) {
                                    case 201:
                                        i2 = b.b;
                                        break;
                                    case 202:
                                        i2 = b.c;
                                        break;
                                    case 203:
                                        i2 = b.d;
                                        break;
                                    case 204:
                                        i2 = b.g;
                                        break;
                                    default:
                                        switch (i) {
                                            case 403:
                                                i2 = a.c;
                                                break;
                                            case 404:
                                                i2 = a.d;
                                                break;
                                            case 405:
                                                i2 = a.e;
                                                break;
                                            case 406:
                                                i2 = a.f;
                                                break;
                                            case 407:
                                                i2 = a.g;
                                                break;
                                            case 408:
                                                i2 = a.h;
                                                break;
                                            default:
                                                throw new IllegalArgumentException("Unknown event code: " + i);
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                i2 = a.j;
            }
            return Integer.valueOf(i2);
        }

        public /* bridge */ /* synthetic */ Object a(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public static final class d {
        public static final d a = new d();
        public static final int b = 82500;
        public static final int c = 82510;
        public static final int d = 82300;
        public static final int e = 82002;
        public static final int f = 83004;
        public static final int g = 88002;
        public static final int h = 82301;
        public static final int i = 82302;
        public static final int j = 82076;

        private d() {
        }
    }
}
