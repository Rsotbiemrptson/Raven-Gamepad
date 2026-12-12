package com.odin2.ds4bridgehelper;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.app.AlertDialog;
import android.graphics.Color;
import android.view.*;
import android.text.*;
import java.util.Locale;
import android.widget.*;

public final class AppearanceActivity extends BridgeScreen {
    @Override public void onCreate(Bundle saved){
        super.onCreate(saved);SharedPreferences preferences=getSharedPreferences("PickerActivity",MODE_PRIVATE);
        LinearLayout page=ui.column();page.setPadding(ui.dp(22),ui.dp(16),ui.dp(22),ui.dp(12));page.addView(ui.heading("Appearance"));
        LinearLayout card=ui.card();page.addView(card);TextView title=ui.text("Theme",18);title.setPadding(0,0,0,0);card.addView(title);ui.space(card,8);
        int mode=preferences.getInt("theme",0);boolean system=mode==0;
        LinearLayout row=new LinearLayout(this);row.setBaselineAligned(false);LinearLayout theme=ui.column(),color=ui.column();
        row.addView(theme,new LinearLayout.LayoutParams(0,-2,1));LinearLayout.LayoutParams colorLayout=new LinearLayout.LayoutParams(0,-2,1);colorLayout.leftMargin=ui.dp(10);row.addView(color,colorLayout);card.addView(row);
        Switch dark=new Switch(this);dark.setText("Dark mode");ui.styleToggle(dark);dark.setChecked(ui.dark);dark.setEnabled(!system);dark.setAlpha(system?.5f:1f);theme.addView(dark,new LinearLayout.LayoutParams(-1,ui.dp(44)));
        CheckBox follow=new CheckBox(this);follow.setText("Follow system");follow.setTextColor(ui.foreground);follow.setTextSize(14);follow.setButtonTintList(ColorStateList.valueOf(ui.accentText));follow.setChecked(system);theme.addView(follow,new LinearLayout.LayoutParams(-1,ui.dp(44)));
        dark.setOnCheckedChangeListener((button,checked)->{if(button.isPressed()||!system){int value=checked?2:1;preferences.edit().putInt("theme",value).putInt("manual_theme",value).apply();recreate();}});
        follow.setOnCheckedChangeListener((button,checked)->{int manual=preferences.getInt("manual_theme",mode==0?(ui.dark?2:1):mode);SharedPreferences.Editor edit=preferences.edit();if(checked)edit.putInt("manual_theme",ui.dark?2:1);edit.putInt("theme",checked?0:manual).apply();recreate();});
        Button accent=ui.button("Accent color",true);accent.setOnClickListener(v->chooseAccent());color.addView(accent,new LinearLayout.LayoutParams(-1,ui.dp(44)));
        TextView instructions=ui.note("Wheel, RGB or hex. Apply saves your color.");instructions.setTextSize(12);color.addView(instructions);
        ScrollView scroll=new ScrollView(this);scroll.addView(page);setContentView(scroll);
    }
    private void chooseAccent(){
        LinearLayout layout=ui.column();layout.setPadding(ui.dp(24),ui.dp(8),ui.dp(24),ui.dp(4));boolean narrow=getResources().getConfiguration().screenWidthDp<400;
        LinearLayout controls=new LinearLayout(this);controls.setOrientation(narrow?1:0);ColorWheelView wheel=new ColorWheelView(this,ui.accent,ui.foreground);controls.addView(wheel,new LinearLayout.LayoutParams(ui.dp(176),ui.dp(176)));
        LinearLayout fields=ui.column();fields.setPadding(narrow?0:ui.dp(20),0,0,0);controls.addView(fields,narrow?new LinearLayout.LayoutParams(-1,-2):new LinearLayout.LayoutParams(0,-2,1));
        TextView preview=ui.text("Accent preview",16);preview.setGravity(Gravity.CENTER);preview.setPadding(ui.dp(8),ui.dp(8),ui.dp(8),ui.dp(8));preview.setBackground(ui.shape(ui.accent,16));preview.setTextColor(AppearanceColors.ink(ui.accent));fields.addView(preview,new LinearLayout.LayoutParams(-1,ui.dp(44)));ui.space(fields,4);
        EditText hex=new EditText(this);hex.setSingleLine(true);hex.setTextColor(ui.foreground);hex.setHintTextColor(ui.secondary);hex.setHint("#RRGGBB");hex.setContentDescription("Accent hex color");hex.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);hex.setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_DONE|android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI);hex.setFilters(new InputFilter[]{new InputFilter.LengthFilter(7)});fields.addView(hex,new LinearLayout.LayoutParams(-1,ui.dp(44)));
        SeekBar[] rgb=new SeekBar[3];EditText[] numbers=new EditText[3];String[] channels={"Red","Green","Blue"};
        for(int i=0;i<3;i++){
            LinearLayout line=new LinearLayout(this);line.setGravity(Gravity.CENTER_VERTICAL);TextView label=ui.text(channels[i].substring(0,1),12);label.setPadding(0,0,0,0);line.addView(label,new LinearLayout.LayoutParams(ui.dp(20),ui.dp(44)));
            rgb[i]=new SeekBar(this);rgb[i].setMax(255);rgb[i].setProgressTintList(ColorStateList.valueOf(ui.accentText));rgb[i].setThumbTintList(ColorStateList.valueOf(ui.accentText));line.addView(rgb[i],new LinearLayout.LayoutParams(0,ui.dp(44),1));
            EditText number=new EditText(this);number.setSingleLine(true);number.setInputType(InputType.TYPE_CLASS_NUMBER);number.setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});number.setTextColor(ui.foreground);number.setTextSize(14);number.setGravity(Gravity.CENTER);number.setPadding(0,0,0,0);number.setSelectAllOnFocus(true);number.setContentDescription(channels[i]+" value, 0 to 255");numbers[i]=number;line.addView(number,new LinearLayout.LayoutParams(ui.dp(48),ui.dp(44)));fields.addView(line);
        }
        layout.addView(controls);ui.space(layout,8);
        LinearLayout swatches=new LinearLayout(this);String[] names={"Raven Backup","Raven App Control","Raven System Control","Raven Boot Animation","Raven Stick Control","Future Raven app"};int[] colors={0xff64c895,0xfffb0b24,0xffff8000,0xfff2c94c,0xffa875f5,0xff00bcd4};
        for(int i=0;i<colors.length;i++){final int color=colors[i];Button swatch=colorPreset(color,()->wheel.setColor(color));swatch.setContentDescription(names[i]+String.format(Locale.ROOT," #%06X",color&0xffffff));swatches.addView(swatch,new LinearLayout.LayoutParams(0,ui.dp(42),1));}
        layout.addView(swatches);ui.space(layout,8);
        final boolean[] updating={false};wheel.changed=color->{updating[0]=true;hex.setText(String.format(Locale.ROOT,"#%06X",color&0xffffff));hex.setError(null);int[] values={Color.red(color),Color.green(color),Color.blue(color)};for(int i=0;i<3;i++){rgb[i].setProgress(values[i]);numbers[i].setText(String.valueOf(values[i]));numbers[i].setSelection(numbers[i].length());numbers[i].setError(null);rgb[i].setContentDescription(channels[i]+" channel "+values[i]+" of 255");}preview.setBackground(ui.shape(color,16));preview.setTextColor(AppearanceColors.ink(color));updating[0]=false;};
        hex.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int c,int after){}public void onTextChanged(CharSequence s,int a,int before,int c){if(!updating[0]&&s.toString().matches("#[0-9a-fA-F]{6}")){wheel.setColor(Color.parseColor(s.toString()));hex.setSelection(hex.length());}}public void afterTextChanged(Editable e){}});
        for(int i=0;i<3;i++){
            final int channel=i;
            rgb[i].setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar bar,int value,boolean user){if(user&&!updating[0])wheel.setColor(Color.rgb(rgb[0].getProgress(),rgb[1].getProgress(),rgb[2].getProgress()));}public void onStartTrackingTouch(SeekBar bar){}public void onStopTrackingTouch(SeekBar bar){}});
            numbers[i].addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int c,int after){}public void onTextChanged(CharSequence s,int a,int before,int count){if(updating[0])return;try{int value=Integer.parseInt(s.toString());if(value>255){numbers[channel].setError("0 to 255");return;}int[] values={Color.red(wheel.color()),Color.green(wheel.color()),Color.blue(wheel.color())};values[channel]=value;wheel.setColor(Color.rgb(values[0],values[1],values[2]));}catch(NumberFormatException ignored){}}public void afterTextChanged(Editable e){}});
        }
        wheel.setColor(ui.accent);
        LinearLayout actions=new LinearLayout(this);actions.setGravity(Gravity.CENTER_VERTICAL);Button cancel=pickerAction("Cancel",false),defaults=pickerAction("Default",false),apply=pickerAction("Apply",true);
        actions.addView(cancel,new LinearLayout.LayoutParams(ui.dp(88),ui.dp(44)));actions.addView(new View(this),new LinearLayout.LayoutParams(0,1,1));LinearLayout.LayoutParams defaultLayout=new LinearLayout.LayoutParams(ui.dp(88),ui.dp(44));defaultLayout.leftMargin=ui.dp(4);actions.addView(defaults,defaultLayout);LinearLayout.LayoutParams applyLayout=new LinearLayout.LayoutParams(ui.dp(88),ui.dp(44));applyLayout.leftMargin=ui.dp(4);actions.addView(apply,applyLayout);layout.addView(actions);
        ScrollView scroll=new ScrollView(this);scroll.addView(layout);AlertDialog popup=ui.dialog().setTitle("Accent color").setView(scroll).create();layout.setFocusableInTouchMode(true);layout.requestFocus();popup.show();popup.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN|WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);popup.getWindow().setLayout(Math.min(getResources().getDisplayMetrics().widthPixels-ui.dp(40),ui.dp(600)),-2);
        cancel.setOnClickListener(v->popup.dismiss());defaults.setOnClickListener(v->wheel.setColor(0xff0070cc));
        apply.setOnClickListener(v->{for(EditText number:numbers){try{int value=Integer.parseInt(number.getText().toString());if(value<0||value>255)throw new NumberFormatException();}catch(NumberFormatException bad){number.setError("0 to 255");return;}}String value=hex.getText().toString();if(!value.matches("#[0-9a-fA-F]{6}")){hex.setError("Use #RRGGBB");return;}getSharedPreferences("PickerActivity",0).edit().putInt("accentColor",Color.parseColor(value)).apply();popup.dismiss();recreate();});
    }
    private Button colorPreset(int color,Runnable action){
        Button preset=new Button(this){final android.graphics.Paint paint=new android.graphics.Paint(3);@Override protected void onDraw(android.graphics.Canvas canvas){super.onDraw(canvas);paint.setColor(color);float radius=Math.max(0,Math.min(ui.dp(16),Math.min(getWidth(),getHeight())/2f-ui.dp(4)));canvas.drawCircle(getWidth()/2f,getHeight()/2f,radius,paint);}};
        preset.setText("");preset.setBackgroundTintList(null);preset.setBackground(null);preset.setStateListAnimator(null);preset.setElevation(0);preset.setMinHeight(0);preset.setMinimumHeight(0);preset.setMinWidth(0);preset.setMinimumWidth(0);preset.setPadding(0,0,0,0);preset.setOnClickListener(v->action.run());return preset;
    }
    private Button pickerAction(String label,boolean accent){
        Button action=ui.button(label,false);action.setBackgroundTintList(null);action.setBackground(null);action.setStateListAnimator(null);action.setElevation(0);action.setTextColor(accent?ui.accent:ui.foreground);return action;
    }
}
