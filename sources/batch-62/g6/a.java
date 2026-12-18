package g6;

/* JADX INFO: compiled from: ASCIIEncoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements g {
    public int c() {
        return 0;
    }

    public static char b(char c, char c2) {
        if (j.f(c) && j.f(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }

    @Override // g6.g
    public void a(h hVar) {
        if (j.a(hVar.d(), hVar.f) >= 2) {
            hVar.r(b(hVar.d().charAt(hVar.f), hVar.d().charAt(hVar.f + 1)));
            hVar.f += 2;
            return;
        }
        char c = hVar.c();
        int iN = j.n(hVar.d(), hVar.f, c());
        if (iN != c()) {
            if (iN != 1) {
                if (iN != 2) {
                    if (iN != 3) {
                        if (iN != 4) {
                            if (iN == 5) {
                                hVar.r((char) 231);
                                hVar.o(5);
                                return;
                            }
                            throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iN)));
                        }
                        hVar.r((char) 240);
                        hVar.o(4);
                        return;
                    }
                    hVar.r((char) 238);
                    hVar.o(3);
                    return;
                }
                hVar.r((char) 239);
                hVar.o(2);
                return;
            }
            hVar.r((char) 230);
            hVar.o(1);
            return;
        }
        if (j.g(c)) {
            hVar.r((char) 235);
            hVar.r((char) ((c - 128) + 1));
            hVar.f++;
        } else {
            hVar.r((char) (c + 1));
            hVar.f++;
        }
    }
}
