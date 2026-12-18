package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import q0.y0;
import r0.s;
import r0.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k extends q0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f4444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f4445e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a extends q0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k f4446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f4447e = new WeakHashMap();

        public a(k kVar) {
            this.f4446d = kVar;
        }

        @Override // q0.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            q0.a aVar = (q0.a) this.f4447e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // q0.a
        public t b(View view) {
            q0.a aVar = (q0.a) this.f4447e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // q0.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            q0.a aVar = (q0.a) this.f4447e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // q0.a
        public void g(View view, s sVar) {
            if (this.f4446d.o() || this.f4446d.f4444d.getLayoutManager() == null) {
                super.g(view, sVar);
                return;
            }
            this.f4446d.f4444d.getLayoutManager().S0(view, sVar);
            q0.a aVar = (q0.a) this.f4447e.get(view);
            if (aVar != null) {
                aVar.g(view, sVar);
            } else {
                super.g(view, sVar);
            }
        }

        @Override // q0.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            q0.a aVar = (q0.a) this.f4447e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // q0.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            q0.a aVar = (q0.a) this.f4447e.get(viewGroup);
            return aVar != null ? aVar.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // q0.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (this.f4446d.o() || this.f4446d.f4444d.getLayoutManager() == null) {
                return super.j(view, i10, bundle);
            }
            q0.a aVar = (q0.a) this.f4447e.get(view);
            if (aVar != null) {
                if (aVar.j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.j(view, i10, bundle)) {
                return true;
            }
            return this.f4446d.f4444d.getLayoutManager().m1(view, i10, bundle);
        }

        @Override // q0.a
        public void l(View view, int i10) {
            q0.a aVar = (q0.a) this.f4447e.get(view);
            if (aVar != null) {
                aVar.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // q0.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            q0.a aVar = (q0.a) this.f4447e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        q0.a n(View view) {
            return (q0.a) this.f4447e.remove(view);
        }

        void o(View view) {
            q0.a aVarL = y0.l(view);
            if (aVarL == null || aVarL == this) {
                return;
            }
            this.f4447e.put(view, aVarL);
        }
    }

    public k(RecyclerView recyclerView) {
        this.f4444d = recyclerView;
        q0.a aVarN = n();
        if (aVarN == null || !(aVarN instanceof a)) {
            this.f4445e = new a(this);
        } else {
            this.f4445e = (a) aVarN;
        }
    }

    @Override // q0.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().O0(accessibilityEvent);
        }
    }

    @Override // q0.a
    public void g(View view, s sVar) {
        super.g(view, sVar);
        if (o() || this.f4444d.getLayoutManager() == null) {
            return;
        }
        this.f4444d.getLayoutManager().R0(sVar);
    }

    @Override // q0.a
    public boolean j(View view, int i10, Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (o() || this.f4444d.getLayoutManager() == null) {
            return false;
        }
        return this.f4444d.getLayoutManager().k1(i10, bundle);
    }

    public q0.a n() {
        return this.f4445e;
    }

    boolean o() {
        return this.f4444d.hasPendingAdapterUpdates();
    }
}
