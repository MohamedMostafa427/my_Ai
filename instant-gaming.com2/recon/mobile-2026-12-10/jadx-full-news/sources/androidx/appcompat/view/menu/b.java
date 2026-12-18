package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f855a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f856c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f857e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected LayoutInflater f858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected LayoutInflater f859i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k.a f860j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f861k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f862l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected l f863m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f864n;

    public b(Context context, int i10, int i11) {
        this.f855a = context;
        this.f858h = LayoutInflater.from(context);
        this.f861k = i10;
        this.f862l = i11;
    }

    protected void b(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f863m).addView(view, i10);
    }

    public abstract void c(g gVar, l.a aVar);

    @Override // androidx.appcompat.view.menu.k
    public boolean collapseItemActionView(e eVar, g gVar) {
        return false;
    }

    public l.a d(ViewGroup viewGroup) {
        return (l.a) this.f858h.inflate(this.f862l, viewGroup, false);
    }

    protected boolean e(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean expandItemActionView(e eVar, g gVar) {
        return false;
    }

    public k.a f() {
        return this.f860j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View g(g gVar, View view, ViewGroup viewGroup) {
        l.a aVarD = view instanceof l.a ? (l.a) view : d(viewGroup);
        c(gVar, aVarD);
        return (View) aVarD;
    }

    @Override // androidx.appcompat.view.menu.k
    public int getId() {
        return this.f864n;
    }

    public l h(ViewGroup viewGroup) {
        if (this.f863m == null) {
            l lVar = (l) this.f858h.inflate(this.f861k, viewGroup, false);
            this.f863m = lVar;
            lVar.initialize(this.f857e);
            updateMenuView(true);
        }
        return this.f863m;
    }

    public void i(int i10) {
        this.f864n = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void initForMenu(Context context, e eVar) {
        this.f856c = context;
        this.f859i = LayoutInflater.from(context);
        this.f857e = eVar;
    }

    public abstract boolean j(int i10, g gVar);

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(e eVar, boolean z10) {
        k.a aVar = this.f860j;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z10);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.k
    public boolean onSubMenuSelected(p pVar) {
        k.a aVar = this.f860j;
        e eVar = pVar;
        if (aVar == null) {
            return false;
        }
        if (pVar == null) {
            eVar = this.f857e;
        }
        return aVar.a(eVar);
    }

    @Override // androidx.appcompat.view.menu.k
    public void setCallback(k.a aVar) {
        this.f860j = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f863m;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f857e;
        int i10 = 0;
        if (eVar != null) {
            eVar.t();
            ArrayList arrayListG = this.f857e.G();
            int size = arrayListG.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                g gVar = (g) arrayListG.get(i12);
                if (j(i11, gVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    g itemData = childAt instanceof l.a ? ((l.a) childAt).getItemData() : null;
                    View viewG = g(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewG.setPressed(false);
                        viewG.jumpDrawablesToCurrentState();
                    }
                    if (viewG != childAt) {
                        b(viewG, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!e(viewGroup, i10)) {
                i10++;
            }
        }
    }
}
