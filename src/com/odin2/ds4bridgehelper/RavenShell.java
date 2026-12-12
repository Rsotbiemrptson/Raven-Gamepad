package com.odin2.ds4bridgehelper;

import android.app.Activity;
import android.content.res.Configuration;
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
        boolean wide=activity.getResources().getConfiguration().orientation==Configuration.ORIENTATION_LANDSCAPE;
        LinearLayout root=new LinearLayout(activity);root.setOrientation(0);root.setBackgroundColor(ui.background);
        LinearLayout nav=new LinearLayout(activity);nav.setOrientation(1);nav.setGravity(Gravity.TOP);nav.setPadding(ui.dp(12),ui.dp(16),ui.dp(12),ui.dp(12));nav.setBackgroundColor(ui.surface);nav.setTag("raven-navigation");nav.setContentDescription("App navigation");
        LinearLayout brand=new LinearLayout(activity);brand.setOrientation(wide?0:1);brand.setGravity(wide?Gravity.CENTER_VERTICAL:Gravity.START);brand.addView(ui.logo(),new LinearLayout.LayoutParams(ui.dp(40),ui.dp(40)));
        TextView title=ui.text("Raven Gamepad",wide?18:16);title.setTypeface(null,Typeface.BOLD);title.setMaxLines(3);title.setPadding(wide?ui.dp(6):0,wide?0:ui.dp(6),0,0);brand.addView(title,wide?new LinearLayout.LayoutParams(0,-2,1):new LinearLayout.LayoutParams(-1,-2));nav.addView(brand,new LinearLayout.LayoutParams(-1,-2));ui.space(nav,24);
        String[] names={"Apps","Appearance","Bridge controls","Controller mapping","Diagnostics"};
        Class<?>[] screens={PickerActivity.class,AppearanceActivity.class,BridgeActivity.class,MappingActivity.class,DiagnosticsActivity.class};
        for(int i=0;i<names.length;i++){
            final Class<?> target=screens[i];Button tab=ui.button(names[i],false);tab.setTag(target);tab.setContentDescription("Navigate: "+names[i]);tab.setPadding(ui.dp(6),ui.dp(8),ui.dp(6),ui.dp(8));tab.setTextSize(14);tab.setOnClickListener(v->navigate.open(target));
            LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(-1,ui.dp(48));params.bottomMargin=ui.dp(8);nav.addView(tab,params);
            if (target == PickerActivity.class && activity instanceof PickerActivity) {
                PickerActivity picker = (PickerActivity) activity;
                Button enabled = ui.button("Enabled", false);
                enabled.setTag("enabled-apps");
                enabled.setContentDescription("Navigate: Enabled");
                enabled.setPadding(ui.dp(6), ui.dp(8), ui.dp(6), ui.dp(8));
                enabled.setTextSize(14);
                enabled.setOnClickListener(v -> picker.openApps(true));
                nav.addView(enabled, new LinearLayout.LayoutParams(params));
            }
        }
        root.addView(nav,new LinearLayout.LayoutParams(ui.dp(wide?148:112),-1));root.addView(page,new LinearLayout.LayoutParams(0,-1,1));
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
            ViewGroup.LayoutParams navParams=nav.getLayoutParams();navParams.width=ui.dp(wide?148:112)+left;nav.setLayoutParams(navParams);
            page.setPadding(0,top,right,Math.max(bottom,keyboard));
            return android.os.Build.VERSION.SDK_INT >= 30
                    ? WindowInsets.CONSUMED : insets.consumeSystemWindowInsets();
        });
        root.requestApplyInsets();
        select(root,ui,activity.getClass());return root;
    }
    static void select(View root,SettingsUi ui,Class<?> target){
        ViewGroup nav=(ViewGroup)root.findViewWithTag("raven-navigation");boolean settings=target!=PickerActivity.class;
        boolean enabledOnly = ui.activity instanceof PickerActivity
                && ((PickerActivity) ui.activity).isEnabledOnly();
        for (int i = 0; i < nav.getChildCount(); i++) {
            if (!(nav.getChildAt(i) instanceof Button)) continue;
            Button tab = (Button) nav.getChildAt(i);
            Object type = tab.getTag();
            boolean enabledTab = "enabled-apps".equals(type);
            boolean active = enabledTab ? !settings && enabledOnly
                    : type == target && (settings || !enabledOnly);
            tab.setVisibility(type == PickerActivity.class || (enabledTab ? !settings : settings)
                    ? View.VISIBLE : View.GONE);
            tab.setSelected(active);
            tab.setBackground(ui.shape(active ? ui.accent : ui.panel, 24));
            tab.setTextColor(active ? AppearanceColors.ink(ui.accent) : ui.foreground);
        }
    }
    private RavenShell(){}
}
