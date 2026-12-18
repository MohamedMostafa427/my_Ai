package j8;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final long a(Reader reader, Writer out, int i10) throws IOException {
        kotlin.jvm.internal.j.f(reader, "<this>");
        kotlin.jvm.internal.j.f(out, "out");
        char[] cArr = new char[i10];
        int i11 = reader.read(cArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(cArr, 0, i11);
            j10 += (long) i11;
            i11 = reader.read(cArr);
        }
        return j10;
    }

    public static /* synthetic */ long b(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = UserMetadata.MAX_INTERNAL_KEY_SIZE;
        }
        return a(reader, writer, i10);
    }

    public static final byte[] c(URL url) {
        kotlin.jvm.internal.j.f(url, "<this>");
        InputStream inputStreamOpenStream = FirebasePerfUrlConnection.openStream(url);
        try {
            kotlin.jvm.internal.j.c(inputStreamOpenStream);
            byte[] bArrC = a.c(inputStreamOpenStream);
            b.a(inputStreamOpenStream, null);
            return bArrC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(inputStreamOpenStream, th);
                throw th2;
            }
        }
    }

    public static final String d(Reader reader) {
        kotlin.jvm.internal.j.f(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        kotlin.jvm.internal.j.e(string, "toString(...)");
        return string;
    }
}
