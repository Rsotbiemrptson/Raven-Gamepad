package com.odin2.ds4bridgehelper;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;

/** Shared Raven navigation; add future sections here rather than duplicating each screen. */
final class RavenShell {
    interface Navigate { void open(Class<?> target); }
    static void configureWindow(Activity activity, SettingsUi ui) {
        Window window = activity.getWindow();
        if (android.os.Build.VERSION.SDK_INT >= 30) window.setDecorFitsSystemWindows(false);
        window.setStatusBarColor(android.graphics.Color.TRANSPARENT);
        window.setNavigationBarColor(android.graphics.Color.TRANSPARENT);
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        int flags = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION;
        if (!ui.dark) flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        window.getDecorView().setSystemUiVisibility(flags);
    }

    static View wrap(Activity activity,SettingsUi ui,View page,int selected,Navigate navigate){
        float fontScale=activity.getResources().getConfiguration().fontScale;
        int titleWidth=Math.max(96,(int)Math.ceil((83.31*fontScale+8)/8)*8);
        int sidebarWidth=72+titleWidth;
        LinearLayout root=new LinearLayout(activity);root.setOrientation(0);root.setBackgroundColor(ui.background);
        LinearLayout nav=new LinearLayout(activity);nav.setOrientation(1);nav.setGravity(Gravity.TOP);nav.setPadding(ui.dp(12),ui.dp(16),ui.dp(12),ui.dp(12));nav.setBackgroundColor(ui.surface);nav.setTag("raven-navigation");nav.setContentDescription("App navigation");
        LinearLayout brand=new LinearLayout(activity);brand.setOrientation(LinearLayout.HORIZONTAL);brand.setGravity(Gravity.CENTER_VERTICAL);brand.setMinimumHeight(ui.dp(Math.max(72,Math.round(72*fontScale))));brand.setTag("raven-brand");brand.addView(ui.logo(),new LinearLayout.LayoutParams(ui.dp(40),ui.dp(40)));
        TextView title=ui.text("Raven\nGamepad",18);title.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));title.setMaxLines(3);title.setGravity(Gravity.START|Gravity.CENTER_VERTICAL);title.setIncludeFontPadding(false);title.setLineHeight(Math.round(android.util.TypedValue.applyDimension(android.util.TypedValue.COMPLEX_UNIT_SP,24,activity.getResources().getDisplayMetrics())));title.setPadding(0,0,0,0);title.setTag("raven-brand-title");LinearLayout.LayoutParams titleParams=new LinearLayout.LayoutParams(ui.dp(titleWidth),-2);titleParams.setMarginStart(ui.dp(8));brand.addView(title,titleParams);nav.addView(brand,new LinearLayout.LayoutParams(-1,-2));ui.space(nav,24);
        String[] names={"Apps","Bridge controls","Controller mapping","Diagnostics"};
        Class<?>[] screens={PickerActivity.class,BridgeActivity.class,MappingActivity.class,DiagnosticsActivity.class};
        for(int i=0;i<names.length;i++){
            final Class<?> target=screens[i];Button tab=ui.button(names[i],false);tab.setTag(target);tab.setContentDescription("Navigate: "+names[i]);tab.setPadding(ui.dp(6),ui.dp(8),ui.dp(6),ui.dp(8));tab.setTextSize(14);tab.setOnClickListener(v->navigate.open(target));
            LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(-1,ui.dp(48));params.bottomMargin=ui.dp(8);nav.addView(tab,params);
        }
        root.addView(nav,new LinearLayout.LayoutParams(ui.dp(sidebarWidth),-1));root.addView(page,new LinearLayout.LayoutParams(0,-1,1));
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            int left, top, right, bottom, keyboard = 0;
            if (android.os.Build.VERSION.SDK_INT >= 30) {
                android.graphics.Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                left = bars.left; top = bars.top; right = bars.right; bottom = bars.bottom;
                keyboard = insets.getInsets(WindowInsets.Type.ime()).bottom;
            } else {
                left = insets.getSystemWindowInsetLeft();
                top = insets.getSystemWindowInsetTop();
                right = insets.getSystemWindowInsetRight();
                bottom = insets.getSystemWindowInsetBottom();
            }
            nav.setPadding(ui.dp(12)+left,ui.dp(16)+top,ui.dp(12),ui.dp(12)+bottom);
            ViewGroup.LayoutParams navParams=nav.getLayoutParams();navParams.width=ui.dp(sidebarWidth)+left;nav.setLayoutParams(navParams);
            page.setPadding(0,top,right,Math.max(bottom,keyboard));
            return android.os.Build.VERSION.SDK_INT >= 30
                    ? WindowInsets.CONSUMED : insets.consumeSystemWindowInsets();
        });
        root.requestApplyInsets();
        select(root,ui,activity.getClass());return root;
    }
    static void select(View root,SettingsUi ui,Class<?> target){
        ViewGroup nav=(ViewGroup)root.findViewWithTag("raven-navigation");
        for (int i = 0; i < nav.getChildCount(); i++) {
            if (!(nav.getChildAt(i) instanceof Button)) continue;
            Button tab = (Button) nav.getChildAt(i);
            Object type = tab.getTag();
            boolean active = type == target;
            tab.setVisibility(View.VISIBLE);
            tab.setSelected(active);
            tab.setBackground(ui.shape(active ? ui.accent : ui.panel, 24));
            tab.setTextColor(active ? AppearanceColors.ink(ui.accent) : ui.foreground);
        }
    }
    private RavenShell(){}
}
