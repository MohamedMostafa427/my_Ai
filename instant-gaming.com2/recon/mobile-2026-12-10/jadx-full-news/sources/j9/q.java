package j9;

import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    public static final void a(i9.a json, l writer, d9.c serializer, Object obj) {
        kotlin.jvm.internal.k.f(json, "json");
        kotlin.jvm.internal.k.f(writer, "writer");
        kotlin.jvm.internal.k.f(serializer, "serializer");
        new u(writer, json, WriteMode.OBJ, new i9.d[WriteMode.b().size()]).p(serializer, obj);
    }
}
