package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f535m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f540r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f541s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f542t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f543u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f544v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f545w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f546x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f547y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f548z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f536n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class RecycleListView extends ListView {
        private final int mPaddingBottomNoButtons;
        private final int mPaddingTopNoTitle;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public void setHasDecor(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.mPaddingTopNoTitle, getPaddingRight(), z11 ? getPaddingBottom() : this.mPaddingBottomNoButtons);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.j.f14029m2);
            this.mPaddingBottomNoButtons = typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.j.f14034n2, -1);
            this.mPaddingTopNoTitle = typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.j.f14039o2, -1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f537o && (message3 = alertController.f539q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f541s || (message2 = alertController.f543u) == null) {
                messageObtain = (view != alertController.f545w || (message = alertController.f547y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f524b).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f551b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f553d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f556g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f557h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f558i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f559j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f560k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f561l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f562m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f563n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f564o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f565p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f566q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f568s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f569t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f570u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f571v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f572w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f573x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f574y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f575z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f552c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f554e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f567r = true;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a extends ArrayAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f576a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f576a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.F;
                if (zArr != null && zArr[i10]) {
                    this.f576a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0021b extends CursorAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f578a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f579c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ RecycleListView f580e;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ AlertController f581h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0021b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f580e = recycleListView;
                this.f581h = alertController;
                Cursor cursor2 = getCursor();
                this.f578a = cursor2.getColumnIndexOrThrow(b.this.L);
                this.f579c = cursor2.getColumnIndexOrThrow(b.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f578a));
                this.f580e.setItemChecked(cursor.getPosition(), cursor.getInt(this.f579c) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f551b.inflate(this.f581h.M, viewGroup, false);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f583a;

            c(AlertController alertController) {
                this.f583a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                b.this.f573x.onClick(this.f583a.f524b, i10);
                if (b.this.H) {
                    return;
                }
                this.f583a.f524b.dismiss();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f585a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AlertController f586c;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f585a = recycleListView;
                this.f586c = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.F;
                if (zArr != null) {
                    zArr[i10] = this.f585a.isItemChecked(i10);
                }
                b.this.J.onClick(this.f586c.f524b, i10, this.f585a.isItemChecked(i10));
            }
        }

        public b(Context context) {
            this.f550a = context;
            this.f551b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f551b.inflate(alertController.L, (ViewGroup) null);
            if (!this.G) {
                bVar = this;
                alertController2 = alertController;
                int i10 = bVar.H ? alertController2.N : alertController2.O;
                if (bVar.K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f550a, i10, bVar.K, new String[]{bVar.L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f572w;
                    if (dVar == null) {
                        dVar = new d(bVar.f550a, i10, R.id.text1, bVar.f571v);
                    }
                }
            } else if (this.K == null) {
                bVar = this;
                dVar = bVar.new a(this.f550a, alertController.M, R.id.text1, this.f571v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0021b(bVar.f550a, bVar.K, false, recycleListView, alertController2);
            }
            alertController2.H = dVar;
            alertController2.I = bVar.I;
            if (bVar.f573x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (bVar.J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f529g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f556g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f555f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f553d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i10 = this.f552c;
                if (i10 != 0) {
                    alertController.l(i10);
                }
                int i11 = this.f554e;
                if (i11 != 0) {
                    alertController.l(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f557h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f558i;
            if (charSequence3 == null && this.f559j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f560k, null, this.f559j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f561l;
            if (charSequence4 != null || this.f562m != null) {
                alertController2.j(-2, charSequence4, this.f563n, null, this.f562m);
            }
            CharSequence charSequence5 = this.f564o;
            if (charSequence5 != null || this.f565p != null) {
                alertController2.j(-3, charSequence5, this.f566q, null, this.f565p);
            }
            if (this.f571v != null || this.K != null || this.f572w != null) {
                b(alertController2);
            }
            View view2 = this.f575z;
            if (view2 != null) {
                if (this.E) {
                    alertController2.s(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i12 = this.f574y;
            if (i12 != 0) {
                alertController2.q(i12);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f588a;

        public c(DialogInterface dialogInterface) {
            this.f588a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f588a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d extends ArrayAdapter {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, o oVar, Window window) {
        this.f523a = context;
        this.f524b = oVar;
        this.f525c = window;
        this.R = new c(oVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, j.j.H, j.a.f13828n, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(j.j.I, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(j.j.K, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(j.j.M, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(j.j.N, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(j.j.P, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(j.j.L, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(j.j.O, true);
        this.f526d = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.j.J, 0);
        typedArrayObtainStyledAttributes.recycle();
        oVar.k(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i10 = this.K;
        if (i10 == 0) {
            return this.J;
        }
        return this.Q == 1 ? i10 : this.J;
    }

    private void o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f525c.findViewById(j.f.A);
        View viewFindViewById2 = this.f525c.findViewById(j.f.f13912z);
        y0.x0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f537o = button;
        button.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f538p) && this.f540r == null) {
            this.f537o.setVisibility(8);
            i10 = 0;
        } else {
            this.f537o.setText(this.f538p);
            Drawable drawable = this.f540r;
            if (drawable != null) {
                int i11 = this.f526d;
                drawable.setBounds(0, 0, i11, i11);
                this.f537o.setCompoundDrawables(this.f540r, null, null, null);
            }
            this.f537o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f541s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f542t) && this.f544v == null) {
            this.f541s.setVisibility(8);
        } else {
            this.f541s.setText(this.f542t);
            Drawable drawable2 = this.f544v;
            if (drawable2 != null) {
                int i12 = this.f526d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f541s.setCompoundDrawables(this.f544v, null, null, null);
            }
            this.f541s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f545w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f546x) && this.f548z == null) {
            this.f545w.setVisibility(8);
        } else {
            this.f545w.setText(this.f546x);
            Drawable drawable3 = this.f548z;
            if (drawable3 != null) {
                int i13 = this.f526d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f545w.setCompoundDrawables(this.f548z, null, null, null);
            }
            this.f545w.setVisibility(0);
            i10 |= 4;
        }
        if (y(this.f523a)) {
            if (i10 == 1) {
                b(this.f537o);
            } else if (i10 == 2) {
                b(this.f541s);
            } else if (i10 == 4) {
                b(this.f545w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f525c.findViewById(j.f.B);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f528f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f529g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f529g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f530h;
        if (viewInflate == null) {
            viewInflate = this.f531i != 0 ? LayoutInflater.from(this.f523a).inflate(this.f531i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f525c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f525c.findViewById(j.f.f13901o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f536n) {
            frameLayout.setPadding(this.f532j, this.f533k, this.f534l, this.f535m);
        }
        if (this.f529g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f525c.findViewById(j.f.T).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f525c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f527e) || !this.P) {
            this.f525c.findViewById(j.f.T).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f525c.findViewById(j.f.f13897k);
        this.E = textView;
        textView.setText(this.f527e);
        int i10 = this.B;
        if (i10 != 0) {
            this.D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
        } else {
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f525c.findViewById(j.f.f13911y);
        int i10 = j.f.U;
        View viewFindViewById4 = viewFindViewById3.findViewById(i10);
        int i11 = j.f.f13900n;
        View viewFindViewById5 = viewFindViewById3.findViewById(i11);
        int i12 = j.f.f13898l;
        View viewFindViewById6 = viewFindViewById3.findViewById(i12);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(j.f.f13902p);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i10);
        View viewFindViewById8 = viewGroup.findViewById(i11);
        View viewFindViewById9 = viewGroup.findViewById(i12);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(j.f.P)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f528f == null && this.f529g == null) ? null : viewGroupH.findViewById(j.f.S);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(j.f.Q)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f529g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).setHasDecor(z11, z12);
        }
        if (!z10) {
            View view = this.f529g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                o(viewGroupH2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f529g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i13 = this.I;
        if (i13 > -1) {
            listView2.setItemChecked(i13, true);
            listView2.setSelection(i13);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(j.a.f13827m, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f523a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f529g;
    }

    public void e() {
        this.f524b.setContentView(i());
        x();
    }

    public boolean f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public void j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f546x = charSequence;
            this.f547y = message;
            this.f548z = drawable;
        } else if (i10 == -2) {
            this.f542t = charSequence;
            this.f543u = message;
            this.f544v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f538p = charSequence;
            this.f539q = message;
            this.f540r = drawable;
        }
    }

    public void k(View view) {
        this.G = view;
    }

    public void l(int i10) {
        this.C = null;
        this.B = i10;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f528f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f527e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i10) {
        this.f530h = null;
        this.f531i = i10;
        this.f536n = false;
    }

    public void r(View view) {
        this.f530h = view;
        this.f531i = 0;
        this.f536n = false;
    }

    public void s(View view, int i10, int i11, int i12, int i13) {
        this.f530h = view;
        this.f531i = 0;
        this.f536n = true;
        this.f532j = i10;
        this.f533k = i11;
        this.f534l = i12;
        this.f535m = i13;
    }
}
