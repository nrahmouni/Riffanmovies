package sg.bigo.ads.controller.c;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:45:0x006c */
    /* JADX WARN: Code duplicated, block: B:46:0x006d */
    /* JADX WARN: Code duplicated, block: B:57:0x0055 */
    /* JADX WARN: Code duplicated, block: B:59:0x0050 */
    /* JADX WARN: Code duplicated, block: B:65:0x004b */
    /* JADX WARN: Code duplicated, block: B:71:0x0064 */
    /* JADX WARN: Code duplicated, block: B:75:0x005f */
    /* JADX WARN: Code duplicated, block: B:84:? */
    @Nullable
    @VisibleForTesting
    public static String a(byte[] bArr) throws Throwable {
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        Throwable th3;
        StringBuilder sb;
        BufferedReader bufferedReader = null;
        if (bArr == null) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
                    try {
                        try {
                            sb = new StringBuilder();
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        sb.append(line);
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (Exception unused2) {
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    if (gZIPInputStream != null) {
                                        try {
                                            gZIPInputStream.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    if (byteArrayInputStream != null) {
                                    }
                                    if (sb == null) {
                                        return null;
                                    }
                                    return sb.toString();
                                }
                            }
                            bufferedReader.close();
                            try {
                                gZIPInputStream.close();
                            } catch (IOException unused5) {
                            }
                        } catch (Exception unused6) {
                            sb = null;
                        }
                    } catch (Throwable th4) {
                        th3 = th4;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused7) {
                            }
                        }
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (IOException unused8) {
                            }
                        }
                        if (byteArrayInputStream != null) {
                            throw th3;
                        }
                        try {
                            byteArrayInputStream.close();
                            throw th3;
                        } catch (IOException unused9) {
                            throw th3;
                        }
                    }
                } catch (Exception unused10) {
                    sb = null;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused11) {
                        }
                    }
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused12) {
                        }
                    }
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused13) {
                        }
                    }
                    if (sb == null) {
                        return null;
                    }
                    return sb.toString();
                } catch (Throwable th5) {
                    bufferedReader = null;
                    th3 = th5;
                }
            } catch (Exception unused14) {
                gZIPInputStream = null;
            } catch (Throwable th6) {
                th2 = th6;
                th3 = th2;
                gZIPInputStream = null;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused15) {
                    }
                }
                if (gZIPInputStream != null) {
                    try {
                        gZIPInputStream.close();
                    } catch (IOException unused16) {
                    }
                }
                if (byteArrayInputStream != null) {
                    throw th3;
                }
                try {
                    byteArrayInputStream.close();
                    throw th3;
                } catch (IOException unused17) {
                    throw th3;
                }
            }
        } catch (Exception unused18) {
            gZIPInputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th7) {
            th2 = th7;
            byteArrayInputStream = null;
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException unused19) {
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }
}
