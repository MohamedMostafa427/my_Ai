package androidx.work.impl.constraints;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.internal.CombineKt;
import m8.q;
import n2.m0;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WorkConstraintsTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5609a;

    public WorkConstraintsTracker(List controllers) {
        kotlin.jvm.internal.k.f(controllers, "controllers");
        this.f5609a = controllers;
    }

    public final kotlinx.coroutines.flow.b a(m0 spec) {
        kotlin.jvm.internal.k.f(spec, "spec");
        List list = this.f5609a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((androidx.work.impl.constraints.controllers.d) obj).b(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((androidx.work.impl.constraints.controllers.d) obj2).a(spec.f15716j));
        }
        final kotlinx.coroutines.flow.b[] bVarArr = (kotlinx.coroutines.flow.b[]) kotlin.collections.k.k0(arrayList2).toArray(new kotlinx.coroutines.flow.b[0]);
        return kotlinx.coroutines.flow.d.i(new kotlinx.coroutines.flow.b() { // from class: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1

            /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            @kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", l = {288}, m = "invokeSuspend")
            public static final class AnonymousClass3 extends SuspendLambda implements q {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public AnonymousClass3(e8.c cVar) {
                    super(3, cVar);
                }

                @Override // m8.q
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.flow.c cVar, Object[] objArr, e8.c cVar2) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(cVar2);
                    anonymousClass3.L$0 = cVar;
                    anonymousClass3.L$1 = objArr;
                    return anonymousClass3.invokeSuspend(m.f18828a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    b bVar;
                    Object objF = kotlin.coroutines.intrinsics.a.f();
                    int i10 = this.label;
                    if (i10 == 0) {
                        kotlin.d.b(obj);
                        kotlinx.coroutines.flow.c cVar = (kotlinx.coroutines.flow.c) this.L$0;
                        b[] bVarArr = (b[]) ((Object[]) this.L$1);
                        int length = bVarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                bVar = null;
                                break;
                            }
                            bVar = bVarArr[i11];
                            if (!kotlin.jvm.internal.k.a(bVar, b.a.f5615a)) {
                                break;
                            }
                            i11++;
                        }
                        if (bVar == null) {
                            bVar = b.a.f5615a;
                        }
                        this.label = 1;
                        if (cVar.emit(bVar, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.d.b(obj);
                    }
                    return m.f18828a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            public static final class a implements m8.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.b[] f5611a;

                public a(kotlinx.coroutines.flow.b[] bVarArr) {
                    this.f5611a = bVarArr;
                }

                @Override // m8.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object[] invoke() {
                    return new b[this.f5611a.length];
                }
            }

            @Override // kotlinx.coroutines.flow.b
            public Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
                kotlinx.coroutines.flow.b[] bVarArr2 = bVarArr;
                Object objA = CombineKt.a(cVar, bVarArr2, new a(bVarArr2), new AnonymousClass3(null), cVar2);
                return objA == kotlin.coroutines.intrinsics.a.f() ? objA : m.f18828a;
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkConstraintsTracker(l2.m trackers) {
        this(kotlin.collections.k.q(new androidx.work.impl.constraints.controllers.b(trackers.a()), new androidx.work.impl.constraints.controllers.c(trackers.b()), new androidx.work.impl.constraints.controllers.i(trackers.e()), new androidx.work.impl.constraints.controllers.e(trackers.d()), new androidx.work.impl.constraints.controllers.h(trackers.d()), new androidx.work.impl.constraints.controllers.g(trackers.d()), new androidx.work.impl.constraints.controllers.f(trackers.d()), Build.VERSION.SDK_INT >= 28 ? WorkConstraintsTrackerKt.a(trackers.c()) : null));
        kotlin.jvm.internal.k.f(trackers, "trackers");
    }
}
