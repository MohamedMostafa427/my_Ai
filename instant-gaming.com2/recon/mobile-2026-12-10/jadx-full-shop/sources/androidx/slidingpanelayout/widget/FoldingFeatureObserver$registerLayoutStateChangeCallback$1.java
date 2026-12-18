package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.layout.x;
import com.karumi.dexter.R;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.l0;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@d(c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1", f = "FoldingFeatureObserver.kt", l = {R.styleable.AppCompatTheme_selectableItemBackground}, m = "invokeSuspend")
final class FoldingFeatureObserver$registerLayoutStateChangeCallback$1 extends SuspendLambda implements p {
    final /* synthetic */ Activity $activity;
    int label;
    final /* synthetic */ FoldingFeatureObserver this$0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FoldingFeatureObserver f4858a;

        public a(FoldingFeatureObserver foldingFeatureObserver) {
            this.f4858a = foldingFeatureObserver;
        }

        @Override // kotlinx.coroutines.flow.c
        public Object emit(Object obj, e8.c cVar) {
            m mVar;
            androidx.window.layout.p pVar = (androidx.window.layout.p) obj;
            FoldingFeatureObserver.a aVar = this.f4858a.f4857d;
            if (aVar == null) {
                mVar = null;
            } else {
                aVar.a(pVar);
                mVar = m.f18844a;
            }
            return mVar == kotlin.coroutines.intrinsics.a.f() ? mVar : m.f18844a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FoldingFeatureObserver$registerLayoutStateChangeCallback$1(FoldingFeatureObserver foldingFeatureObserver, Activity activity, e8.c cVar) {
        super(2, cVar);
        this.this$0 = foldingFeatureObserver;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this.this$0, this.$activity, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            final b bVarB = this.this$0.f4854a.b(this.$activity);
            final FoldingFeatureObserver foldingFeatureObserver = this.this$0;
            b bVarI = kotlinx.coroutines.flow.d.i(new b() { // from class: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
                public static final class AnonymousClass2 implements c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ c f4861a;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ FoldingFeatureObserver f4862c;

                    /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    @d(c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "FoldingFeatureObserver.kt", l = {138}, m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(e8.c cVar) {
                            super(cVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= RecyclerView.UNDEFINED_DURATION;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(c cVar, FoldingFeatureObserver foldingFeatureObserver) {
                        this.f4861a = cVar;
                        this.f4862c = foldingFeatureObserver;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.c
                    public Object emit(Object obj, e8.c cVar) throws Throwable {
                        AnonymousClass1 anonymousClass1;
                        if (cVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) cVar;
                            int i10 = anonymousClass1.label;
                            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                                anonymousClass1.label = i10 - RecyclerView.UNDEFINED_DURATION;
                            } else {
                                anonymousClass1 = new AnonymousClass1(cVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object objF = a.f();
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            kotlin.d.b(obj2);
                            c cVar2 = this.f4861a;
                            androidx.window.layout.p pVarD = this.f4862c.d((x) obj);
                            if (pVarD != null) {
                                anonymousClass1.label = 1;
                                if (cVar2.emit(pVarD, anonymousClass1) == objF) {
                                    return objF;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.d.b(obj2);
                        }
                        return m.f18844a;
                    }
                }

                @Override // kotlinx.coroutines.flow.b
                public Object a(c cVar, e8.c cVar2) {
                    Object objA = bVarB.a(new AnonymousClass2(cVar, foldingFeatureObserver), cVar2);
                    return objA == a.f() ? objA : m.f18844a;
                }
            });
            a aVar = new a(this.this$0);
            this.label = 1;
            if (bVarI.a(aVar, this) == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        return m.f18844a;
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((FoldingFeatureObserver$registerLayoutStateChangeCallback$1) create(l0Var, cVar)).invokeSuspend(m.f18844a);
    }
}
