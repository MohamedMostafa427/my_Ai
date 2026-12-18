package u1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileChannel f17605b;

    public c(String filename) {
        j.f(filename, "filename");
        this.f17604a = filename + ".lck";
    }

    public final void a() throws IOException {
        if (this.f17605b != null) {
            return;
        }
        try {
            File file = new File(this.f17604a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f17605b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = this.f17605b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f17605b = null;
            throw new IllegalStateException("Unable to lock file: '" + this.f17604a + "'.", th);
        }
    }

    public final void b() {
        FileChannel fileChannel = this.f17605b;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.f17605b = null;
        }
    }
}
