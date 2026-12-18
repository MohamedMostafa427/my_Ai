package r0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17096a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t f17097a;

        a(t tVar) {
            this.f17097a = tVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            s sVarB = this.f17097a.b(i10);
            if (sVarB == null) {
                return null;
            }
            return sVarB.O0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i10) {
            List listC = this.f17097a.c(str, i10);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((s) listC.get(i11)).O0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            s sVarD = this.f17097a.d(i10);
            if (sVarD == null) {
                return null;
            }
            return sVarD.O0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f17097a.f(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b extends a {
        b(t tVar) {
            super(tVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f17097a.a(i10, s.P0(accessibilityNodeInfo), str, bundle);
        }
    }

    public t() {
        this.f17096a = new b(this);
    }

    public s b(int i10) {
        return null;
    }

    public List c(String str, int i10) {
        return null;
    }

    public s d(int i10) {
        return null;
    }

    public Object e() {
        return this.f17096a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public t(Object obj) {
        this.f17096a = obj;
    }

    public void a(int i10, s sVar, String str, Bundle bundle) {
    }
}
