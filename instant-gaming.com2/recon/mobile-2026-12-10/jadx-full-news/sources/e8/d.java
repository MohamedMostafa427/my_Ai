package e8;

import kotlin.Result;
import kotlin.jvm.internal.k;
import m8.l;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final c a(l lVar, c completion) {
        k.f(lVar, "<this>");
        k.f(completion, "completion");
        return new f(kotlin.coroutines.intrinsics.a.d(kotlin.coroutines.intrinsics.a.a(lVar, completion)), kotlin.coroutines.intrinsics.a.f());
    }

    public static final void b(p pVar, Object obj, c completion) {
        k.f(pVar, "<this>");
        k.f(completion, "completion");
        kotlin.coroutines.intrinsics.a.d(kotlin.coroutines.intrinsics.a.b(pVar, obj, completion)).resumeWith(Result.b(m.f18828a));
    }
}
