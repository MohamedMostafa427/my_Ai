package u1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileChannel f17590b;

    public c(String filename) {
        k.f(filename, "filename");
        this.f17589a = filename + ".lck";
    }

    public final void a() throws IOException {
        if (this.f17590b != null) {
            return;
        }
        try {
            File file = new File(this.f17589a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f17590b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = this.f17590b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f17590b = null;
            throw new IllegalStateException("Unable to lock file: '" + this.f17589a + "'.", th);
        }
    }

    public final void b() {
        FileChannel fileChannel = this.f17590b;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.f17590b = null;
        }
    }
}
