package l;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.xver.app.R;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: l.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0249q0 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3116c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0245o0 f3119g;
    public boolean h;
    public final boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public R.g f3121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public D0.i f3122l;

    public C0249q0(Context context, boolean z2) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f3114a = new Rect();
        this.f3115b = 0;
        this.f3116c = 0;
        this.d = 0;
        this.f3117e = 0;
        this.i = z2;
        setCacheColorHint(0);
    }

    public final int a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(android.view.MotionEvent r18, int r19) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C0249q0.b(android.view.MotionEvent, int):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f3114a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f3122l != null) {
            return;
        }
        super.drawableStateChanged();
        C0245o0 c0245o0 = this.f3119g;
        if (c0245o0 != null) {
            c0245o0.f3106b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f3120j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.i && this.h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f3122l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f3122l == null) {
            D0.i iVar = new D0.i(11, this);
            this.f3122l = iVar;
            post(iVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i < 30 || !AbstractC0241m0.d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        AbstractC0241m0.f3097a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        AbstractC0241m0.f3098b.invoke(this, Integer.valueOf(iPointToPosition));
                        AbstractC0241m0.f3099c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    } catch (InvocationTargetException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f3120j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f3118f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        D0.i iVar = this.f3122l;
        if (iVar != null) {
            C0249q0 c0249q0 = (C0249q0) iVar.f105b;
            c0249q0.f3122l = null;
            c0249q0.removeCallbacks(iVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z2) {
        this.h = z2;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C0245o0 c0245o0 = null;
        if (drawable != null) {
            C0245o0 c0245o02 = new C0245o0();
            Drawable drawable2 = c0245o02.f3105a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c0245o02.f3105a = drawable;
            drawable.setCallback(c0245o02);
            c0245o02.f3106b = true;
            c0245o0 = c0245o02;
        }
        this.f3119g = c0245o0;
        super.setSelector(c0245o0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f3115b = rect.left;
        this.f3116c = rect.top;
        this.d = rect.right;
        this.f3117e = rect.bottom;
    }
}
