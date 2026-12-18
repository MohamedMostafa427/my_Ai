package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface t {
    Object getDefaultValue();

    Object readFrom(InputStream inputStream, e8.c cVar);

    Object writeTo(Object obj, OutputStream outputStream, e8.c cVar);
}
