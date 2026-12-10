package com.fordmatrix.localseva;

import android.content.Context;
import android.graphics.*;
import android.os.SystemClock;
import android.view.View;

/** Offline, resolution-independent startup animation. */
public final class HandshakeSplash extends View {
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final long start = SystemClock.uptimeMillis();
    public HandshakeSplash(Context context) {
        super(context); setClickable(true); setContentDescription("LocalSeva. Connecting People, Empowering Communities. Loading.");
    }
    private void setPaintColor(String c) { p.setColor(Color.parseColor(c)); p.setStyle(Paint.Style.FILL); }
    private void drawHandPolygon(Canvas c, String fill, float... xy) {
        Path path=new Path(); path.moveTo(xy[0],xy[1]); for(int i=2;i<xy.length;i+=2)path.lineTo(xy[i],xy[i+1]); path.close(); setPaintColor(fill); c.drawPath(path,p);
        setPaintColor("#713F32"); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(1.4f); p.setStrokeJoin(Paint.Join.ROUND); c.drawPath(path,p); p.setStyle(Paint.Style.FILL);
    }
    private void drawCenteredLabel(Canvas c,String value,float y,float size,String col,boolean bold){setPaintColor(col);p.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));p.setTextAlign(Paint.Align.CENTER);p.setTextSize(size);c.drawText(value,0,y,p);}
    @Override protected void onDraw(Canvas c){
        super.onDraw(c); float w=getWidth(),h=getHeight(); if(w==0||h==0)return;
        float t=(SystemClock.uptimeMillis()-start)/1000f;
        p.setShader(new LinearGradient(0,0,w,h,new int[]{0xff081827,0xff12394a,0xff081827},null,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);p.setShader(null);
        c.save();c.translate(w/2,h*0.46f);float scale=Math.min(w/340f,h/440f);c.scale(scale,scale);
        float a=Math.min(1,t/0.85f);a=a*a*(3-2*a);float offset=65*(1-a);float shake=t>0.85f&&t<1.65f?(float)Math.sin((t-0.85f)*25)*5*(1-(t-0.85f)/0.8f):0;
        setPaintColor("#194455");c.drawCircle(0,-65,78,p);setPaintColor("#367a82");p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.5f);c.drawCircle(0,-65,88,p);p.setStyle(Paint.Style.FILL);
        c.save();c.translate(-offset,shake);
        drawHandPolygon(c,"#E9AD7C",-68,-90,-43,-105,-20,-101,1,-86,25,-61,17,-48,5,-43,-7,-47,-37,-69,-53,-63);
        drawHandPolygon(c,"#20A99C",-100,-97,-69,-110,-48,-65,-78,-50);
        drawHandPolygon(c,"#E8F5F2",-72,-109,-62,-113,-40,-69,-50,-64);c.restore();
        c.save();c.translate(offset,shake);
        drawHandPolygon(c,"#F6C99D",68,-91,44,-105,19,-103,-4,-94,-25,-76,-19,-67,-10,-67,4,-78,27,-56,40,-64,53,-62);
        drawHandPolygon(c,"#3978B9",100,-97,69,-110,48,-65,78,-50);
        drawHandPolygon(c,"#E8F5F2",72,-109,62,-113,40,-69,50,-64);c.restore();
        if(a>0.93f){c.save();c.translate(0,shake);drawHandPolygon(c,"#F6C99D",-28,-68,-22,-74,-15,-71,-7,-61,-8,-55,-14,-52,-20,-55);drawHandPolygon(c,"#F6C99D",-15,-56,-8,-63,-2,-61,5,-52,3,-46,-3,-43,-9,-47);drawHandPolygon(c,"#F6C99D",0,-48,6,-54,12,-51,17,-44,13,-38,7,-37);c.restore();}
        drawCenteredLabel(c,"LocalSeva",57,35,"#FFFFFF",true);drawCenteredLabel(c,"CONNECTING PEOPLE",83,13,"#79E1D0",true);drawCenteredLabel(c,"Empowering Communities",104,13,"#C5DCE3",false);
        setPaintColor("#315364");c.drawRoundRect(-64,139,64,144,3,3,p);setPaintColor("#54D6BD");float pos=(t%1.4f)/1.4f*90;c.drawRoundRect(-64+pos,139,-26+pos,144,3,3,p);drawCenteredLabel(c,"Connecting your community...",166,11,"#B6CED8",false);
        c.restore();postInvalidateOnAnimation();
    }
}
