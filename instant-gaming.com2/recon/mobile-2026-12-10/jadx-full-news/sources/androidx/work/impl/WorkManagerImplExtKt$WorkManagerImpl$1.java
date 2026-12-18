package androidx.work.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class WorkManagerImplExtKt$WorkManagerImpl$1 extends FunctionReferenceImpl implements m8.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WorkManagerImplExtKt$WorkManagerImpl$1 f5562a = new WorkManagerImplExtKt$WorkManagerImpl$1();

    WorkManagerImplExtKt$WorkManagerImpl$1() {
        super(6, WorkManagerImplExtKt.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    @Override // m8.t
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final List f(Context p10, androidx.work.b p11, o2.b p12, WorkDatabase p13, l2.m p14, s p15) {
        kotlin.jvm.internal.k.f(p10, "p0");
        kotlin.jvm.internal.k.f(p11, "p1");
        kotlin.jvm.internal.k.f(p12, "p2");
        kotlin.jvm.internal.k.f(p13, "p3");
        kotlin.jvm.internal.k.f(p14, "p4");
        kotlin.jvm.internal.k.f(p15, "p5");
        return WorkManagerImplExtKt.b(p10, p11, p12, p13, p14, p15);
    }
}
