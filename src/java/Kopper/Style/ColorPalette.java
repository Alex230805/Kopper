package src.java.Kopper.Style;


import src.java.Allocator.*;
import java.util.*;
import src.java.Kopper.*;

public interface ColorPalette{
	public static int[] LIGHTGRAY	   =  { 200, 200, 200, 255 };
	public static int[] GRAY		   =  { 130, 130, 130, 255 }; 
	public static int[] DARKGRAY	   =  { 80, 80, 80, 255 }; 
	public static int[] YELLOW		   =  { 253, 249, 0, 255 };
	public static int[] GOLD		   =  { 255, 203, 0, 255 };
	public static int[] ORANGE		   =  { 255, 161, 0, 255 };
	public static int[] PINK		   =  { 255, 109, 194, 255 };
	public static int[] RED			   =  { 230, 41, 55, 255 };
	public static int[] MAROON		   =  { 190, 33, 55, 255 };
	public static int[] GREEN		   =  { 0, 228, 48, 255 };
	public static int[] LIME		   =  { 0, 158, 47, 255 };    
	public static int[] DARKGREEN	   =  { 0, 117, 44, 255 };    
	public static int[] SKYBLUE	       =  { 102, 191, 255, 255 };
	public static int[] BLUE		   =  { 0, 121, 241, 255 };
	public static int[] DARKBLUE	   =  { 0, 82, 172, 255 };
	public static int[] PURPLE		   =  { 200, 122, 255, 255 };
	public static int[] VIOLET		   =  { 135, 60, 190, 255 };
	public static int[] DARKPURPLE	   =  { 112, 31, 126, 255 };
	public static int[] BEIGE		   =  { 211, 176, 131, 255 };
	public static int[] BROWN		   =  { 127, 106, 79, 255 };
	public static int[] DARKBROWN	   =  { 76, 63, 47, 255 };
	public static int[] WHITE		   =  { 255, 255, 255, 255 };
	public static int[] BLACK		   =  { 0, 0, 0, 255 };
	public static int[] BLANK		   =  { 0, 0, 0, 0 };
	public static int[] MAGENTA	       =  { 255, 0, 255, 255 };
	public static int[] RAYWHITE	   =  { 245, 245, 245, 255 };


	public List<Color> color_list = new ArrayList();

	public static void allocDefaultColors(Allocator mem) throws Exception{
		try{
			color_list.add(new Color(LIGHTGRAY));
			color_list.add(new Color(GRAY));	 
			color_list.add(new Color(DARKGRAY)); 
			color_list.add(new Color(YELLOW));	 
			color_list.add(new Color(GOLD));	 
			color_list.add(new Color(ORANGE));	 
			color_list.add(new Color(PINK));	 
			color_list.add(new Color(RED));		 
			color_list.add(new Color(MAROON));	 
			color_list.add(new Color(GREEN));	 
			color_list.add(new Color(LIME));	 
			color_list.add(new Color(DARKGREEN));
			color_list.add(new Color(SKYBLUE));	 
			color_list.add(new Color(BLUE));	 
			color_list.add(new Color(DARKBLUE));
			color_list.add(new Color(PURPLE));	 
			color_list.add(new Color(VIOLET));	 
			color_list.add(new Color(DARKPURPLE));
			color_list.add(new Color(BEIGE));	 
			color_list.add(new Color(BROWN));	 
			color_list.add(new Color(DARKBROWN));
			color_list.add(new Color(WHITE));	 
			color_list.add(new Color(BLACK));	 
			color_list.add(new Color(MAGENTA));	 
			color_list.add(new Color(RAYWHITE)); 
			
			for(int i=0;i<color_list.size();i++){
				GameUtils.allocColor(mem,color_list.get(i));
			}
		}catch(Exception ex){
			throw ex;	
		}
	}
}
