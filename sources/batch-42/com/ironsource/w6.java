package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface w6 extends pm<Integer, Integer> {

    public static final class a {
        public static final a a = new a();
        public static final int b = 3009;
        public static final int c = 3008;

        private a() {
        }
    }

    public static final class b {
        public static final b a = new b();
        public static final int b = 3002;
        public static final int c = 3005;
        public static final int d = 3300;
        public static final int e = 3503;
        public static final int f = 3504;

        private b() {
        }
    }

    public static final class c implements w6 {
        public Integer a(int i) throws IllegalArgumentException {
            int i2;
            if (i == 206) {
                i2 = b.e;
            } else if (i == 207) {
                i2 = b.f;
            } else if (i == 405) {
                i2 = a.b;
            } else if (i != 406) {
                switch (i) {
                    case 101:
                        i2 = d.b;
                        break;
                    case 102:
                        i2 = d.c;
                        break;
                    case 103:
                        i2 = d.h;
                        break;
                    case 104:
                        i2 = d.d;
                        break;
                    default:
                        switch (i) {
                            case 109:
                                i2 = 88002;
                                break;
                            case 110:
                                i2 = d.f;
                                break;
                            case 111:
                                break;
                            case 112:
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
                                    default:
                                        throw new IllegalArgumentException("Unknown event code: " + i);
                                }
                                break;
                        }
                    case 105:
                        i2 = 83302;
                        break;
                }
            } else {
                i2 = a.c;
            }
            return Integer.valueOf(i2);
        }

        @Override // com.ironsource.pm
        public /* bridge */ /* synthetic */ Integer a(Integer num) {
            return a(num.intValue());
        }
    }

    public static final class d {
        public static final d a = new d();
        public static final int b = 83500;
        public static final int c = 83510;
        public static final int d = 83300;
        public static final int e = 83302;
        public static final int f = 83004;
        public static final int g = 88002;
        public static final int h = 83301;
        public static final int i = 83302;
        public static final int j = 3305;

        private d() {
        }
    }
}
