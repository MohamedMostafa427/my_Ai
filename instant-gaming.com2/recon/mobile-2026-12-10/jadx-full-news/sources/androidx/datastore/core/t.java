package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface t {
    Object getDefaultValue();

    Object readFrom(InputStream inputStream, e8.c cVar);

    Object writeTo(Object obj, OutputStream outputStream, e8.c cVar);
}
