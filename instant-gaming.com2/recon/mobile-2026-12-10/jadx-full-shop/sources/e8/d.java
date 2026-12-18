package e8;

import kotlin.Result;
import kotlin.jvm.internal.j;
import m8.l;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final c a(l lVar, c completion) {
        j.f(lVar, "<this>");
        j.f(completion, "completion");
        return new f(kotlin.coroutines.intrinsics.a.d(kotlin.coroutines.intrinsics.a.a(lVar, completion)), kotlin.coroutines.intrinsics.a.f());
    }

    public static final void b(p pVar, Object obj, c completion) {
        j.f(pVar, "<this>");
        j.f(completion, "completion");
        kotlin.coroutines.intrinsics.a.d(kotlin.coroutines.intrinsics.a.b(pVar, obj, completion)).resumeWith(Result.b(m.f18844a));
    }
}
