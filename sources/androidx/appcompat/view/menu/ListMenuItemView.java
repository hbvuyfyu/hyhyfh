package androidx.appcompat.view.menu;

import L.C0011l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.xver.app.R;
import f.AbstractC0112a;
import k.o;
import k.z;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements z, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f1318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f1319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f1320c;
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f1321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f1322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f1323g;
    public ImageView h;
    public LinearLayout i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f1324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f1326l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1327m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f1328n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1329o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f1330p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1331q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0011l c0011lS = C0011l.s(getContext(), attributeSet, AbstractC0112a.f2237r, R.attr.listMenuViewStyle);
        this.f1324j = c0011lS.h(5);
        TypedArray typedArray = (TypedArray) c0011lS.f350c;
        this.f1325k = typedArray.getResourceId(1, -1);
        this.f1327m = typedArray.getBoolean(7, false);
        this.f1326l = context;
        this.f1328n = c0011lS.h(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f1329o = typedArrayObtainStyledAttributes.hasValue(0);
        c0011lS.u();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f1330p == null) {
            this.f1330p = LayoutInflater.from(getContext());
        }
        return this.f1330p;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f1323g;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // k.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(k.o r11) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.a(k.o):void");
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        rect.top = this.h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // k.z
    public o getItemData() {
        return this.f1318a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1324j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.d = textView;
        int i = this.f1325k;
        if (i != -1) {
            textView.setTextAppearance(this.f1326l, i);
        }
        this.f1322f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f1323g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1328n);
        }
        this.h = (ImageView) findViewById(R.id.group_divider);
        this.i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f1319b != null && this.f1327m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1319b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f1320c == null && this.f1321e == null) {
            return;
        }
        if ((this.f1318a.f2873x & 4) != 0) {
            if (this.f1320c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1320c = radioButton;
                LinearLayout linearLayout = this.i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1320c;
            view = this.f1321e;
        } else {
            if (this.f1321e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1321e = checkBox;
                LinearLayout linearLayout2 = this.i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1321e;
            view = this.f1320c;
        }
        if (z2) {
            compoundButton.setChecked(this.f1318a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f1321e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f1320c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f1318a.f2873x & 4) != 0) {
            if (this.f1320c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1320c = radioButton;
                LinearLayout linearLayout = this.i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1320c;
        } else {
            if (this.f1321e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1321e = checkBox;
                LinearLayout linearLayout2 = this.i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1321e;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f1331q = z2;
        this.f1327m = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility((this.f1329o || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1318a.f2863n.getClass();
        boolean z2 = this.f1331q;
        if (z2 || this.f1327m) {
            ImageView imageView = this.f1319b;
            if (imageView == null && drawable == null && !this.f1327m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f1319b = imageView2;
                LinearLayout linearLayout = this.i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f1327m) {
                this.f1319b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f1319b;
            if (!z2) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f1319b.getVisibility() != 0) {
                this.f1319b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.d.getVisibility() != 8) {
                this.d.setVisibility(8);
            }
        } else {
            this.d.setText(charSequence);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
        }
    }
}
