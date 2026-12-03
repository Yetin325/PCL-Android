package com.tungsten.fcllibrary.component.view;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.tungsten.fcl.R;
import com.tungsten.fcllibrary.component.theme.ThemeEngine;
import com.tungsten.fcllibrary.util.ConvertUtils;

/**
 * PCL2 风格顶部导航栏胶囊标签（图标 + 文字）或纯图标按钮。
 * 选中时呈纯白圆角胶囊 + 主题主色图标与文字；未选中时透明底 + 白色/高对比图标与文字。
 */
public class FCLMenuView extends LinearLayout {

    private boolean isSelected;
    private OnSelectListener onSelectListener;
    private ImageView iconView;
    private TextView titleView;
    private boolean hasTitle;

    private void refreshTheme() {
        int themeColor = ThemeEngine.getInstance().getTheme().getOpaqueColor();
        int autoTint = ThemeEngine.getInstance().getTheme().getAutoTint();
        int normalContentColor = (autoTint == Color.WHITE) ? 0xE6FFFFFF : 0xD90E1624;
        int selectedPillBg = (autoTint == Color.WHITE) ? Color.WHITE : 0xFF1E293B;
        int selectedContentColor = (autoTint == Color.WHITE) ? themeColor : Color.WHITE;

        int contentColor = isSelected ? selectedContentColor : normalContentColor;
        iconView.setImageTintList(ColorStateList.valueOf(contentColor));
        if (hasTitle) {
            titleView.setTextColor(contentColor);
            titleView.setTypeface(null, isSelected ? Typeface.BOLD : Typeface.NORMAL);
        }

        GradientDrawable pillBg = new GradientDrawable();
        pillBg.setShape(GradientDrawable.RECTANGLE);
        pillBg.setCornerRadius(ConvertUtils.dip2px(getContext(), 16f));
        pillBg.setColor(isSelected ? selectedPillBg : Color.TRANSPARENT);

        GradientDrawable mask = new GradientDrawable();
        mask.setShape(GradientDrawable.RECTANGLE);
        mask.setCornerRadius(ConvertUtils.dip2px(getContext(), 16f));
        mask.setColor(Color.WHITE);

        int rippleColor = (autoTint == Color.WHITE) ? 0x33FFFFFF : 0x22000000;
        RippleDrawable ripple = new RippleDrawable(ColorStateList.valueOf(rippleColor), pillBg, mask);
        setBackground(ripple);
    }

    private void init(@Nullable AttributeSet attrs) {
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER);
        setClickable(true);
        setFocusable(true);

        int iconRes = 0;
        CharSequence titleText = null;
        if (attrs != null) {
            TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.FCLMenuView);
            iconRes = a.getResourceId(R.styleable.FCLMenuView_menu_icon, 0);
            titleText = a.getText(R.styleable.FCLMenuView_menu_title);
            a.recycle();
        }
        hasTitle = !TextUtils.isEmpty(titleText);

        int hPad = ConvertUtils.dip2px(getContext(), hasTitle ? 11f : 7f);
        int vPad = ConvertUtils.dip2px(getContext(), 5f);
        setPadding(hPad, vPad, hPad, vPad);

        iconView = new ImageView(getContext());
        int iconSize = ConvertUtils.dip2px(getContext(), hasTitle ? 16f : 20f);
        LayoutParams iconLp = new LayoutParams(iconSize, iconSize);
        iconView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (iconRes != 0) {
            iconView.setImageResource(iconRes);
        }
        addView(iconView, iconLp);

        titleView = new TextView(getContext());
        if (hasTitle) {
            titleView.setText(titleText);
            titleView.setSingleLine(true);
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
            LayoutParams textLp = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
            textLp.setMarginStart(ConvertUtils.dip2px(getContext(), 5f));
            addView(titleView, textLp);
        }

        setOnClickListener(view -> {
            if (!isSelected) {
                setSelected(true);
            }
        });
        setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), R.xml.anim_scale));
    }

    public void setImageResource(@DrawableRes int resId) {
        if (iconView != null) {
            iconView.setImageResource(resId);
        }
    }

    public void setSelected(boolean selected) {
        final boolean oldSelect = isSelected;
        isSelected = selected;
        refreshTheme();
        if (!oldSelect && selected && onSelectListener != null) {
            onSelectListener.onSelect(this);
        }
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.onSelectListener = onSelectListener;
    }

    public FCLMenuView(@NonNull Context context) {
        super(context);
        init(null);
        ThemeEngine.getInstance().registerEvent(this, this::refreshTheme);
    }

    public FCLMenuView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
        ThemeEngine.getInstance().registerEvent(this, this::refreshTheme);
    }

    public FCLMenuView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs);
        ThemeEngine.getInstance().registerEvent(this, this::refreshTheme);
    }

    public interface OnSelectListener {
        void onSelect(FCLMenuView view);
    }
}
