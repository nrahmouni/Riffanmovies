package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.util.Arrays;
import wh.p;

/* JADX INFO: renamed from: okio.-DeprecatedOkio, reason: invalid class name */
/* JADX INFO: compiled from: -DeprecatedOkio.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class DeprecatedOkio {
    public static final DeprecatedOkio INSTANCE = new DeprecatedOkio();

    private DeprecatedOkio() {
    }

    public final BufferedSink buffer(Sink sink) {
        p.g(sink, "sink");
        return Okio.buffer(sink);
    }

    public final Sink sink(File file) {
        p.g(file, "file");
        return Okio.sink$default(file, false, 1, null);
    }

    public final Source source(File file) {
        p.g(file, "file");
        return Okio.source(file);
    }

    public final Sink appendingSink(File file) {
        p.g(file, "file");
        return Okio.appendingSink(file);
    }

    public final BufferedSource buffer(Source source) {
        p.g(source, "source");
        return Okio.buffer(source);
    }

    public final Sink sink(OutputStream outputStream) {
        p.g(outputStream, "outputStream");
        return Okio.sink(outputStream);
    }

    public final Source source(InputStream inputStream) {
        p.g(inputStream, "inputStream");
        return Okio.source(inputStream);
    }

    public final Sink blackhole() {
        return Okio.blackhole();
    }

    public final Sink sink(java.nio.file.Path path, OpenOption... openOptionArr) {
        p.g(path, "path");
        p.g(openOptionArr, "options");
        return Okio.sink(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    public final Source source(java.nio.file.Path path, OpenOption... openOptionArr) {
        p.g(path, "path");
        p.g(openOptionArr, "options");
        return Okio.source(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    public final Sink sink(Socket socket) {
        p.g(socket, "socket");
        return Okio.sink(socket);
    }

    public final Source source(Socket socket) {
        p.g(socket, "socket");
        return Okio.source(socket);
    }
}
