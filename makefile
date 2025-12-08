

MODEL_PATH:=src/java/Kopper/Model
STYLE_PATH:=src/java/Kopper/Style
MATH_PATH:=src/java/Kopper/Math
CAMERA_PATH:=src/java/Kopper/Camera
RUNNABLE_PATH:=src/java/Kopper/Runnable
ENTITY_PATH:=src/java/Kopper/Entity

linux: raylib kopper

macos: raylib_macos kopper

camera: $(CAMERA_PATH)/Camera3D.java $(CAMERA_PATH)/CameraMode.java
	javac $(CAMERA_PATH)/Camera3D.java
	javac $(CAMERA_PATH)/CameraMode.java


model: $(MODEL_PATH)/Mesh.java $(MODEL_PATH)/Model.java 
	javac $(MODEL_PATH)/Mesh.java 
	javac $(MODEL_PATH)/Model.java 

style: $(STYLE_PATH)/Color.java $(STYLE_PATH)/ColorPalette.java 
	javac $(STYLE_PATH)/Color.java 
	javac $(STYLE_PATH)/ColorPalette.java 

math: $(MATH_PATH)/Line.java $(MATH_PATH)/Matrix.java $(MATH_PATH)/Vector2.java $(MATH_PATH)/Vector3.java 
	javac  $(MATH_PATH)/Line.java 
	javac $(MATH_PATH)/Matrix.java 
	javac $(MATH_PATH)/Vector2.java 
	javac $(MATH_PATH)/Vector3.java 

runnable: $(RUNNABLE_PATH)/Counter.java
	javac $(RUNNABLE_PATH)/Counter.java

entity: $(ENTITY_PATH)/Cube.java
	javac $(ENTITY_PATH)/Cube.java

kopper: camera model style math runnable entity
	javac src/java/Kopper/CompCStruct.java
	javac src/java/Kopper/GameUtils.java
	javac kopper.java




raylib_macos: ./src/ffi/raylib/raylib.c ./src/java/Raylib/Raylib.java
	javac -h ./src/ffi/raylib/	./src/java/Raylib/Raylib.java
	clang --shared -framework CoreVideo -framework IOKit -framework Cocoa -framework GLUT -framework OpenGL -I./src/ffi/raylib/include -I./src/ffi/raylib/ ./src/ffi/raylib/raylib.c -o ./src/ffi/raylib/libraymw.so -L/usr/local/lib -lraylib -lm 
	sudo mv -v src/ffi/raylib/libraymw.so /usr/local/lib

raylib: ./src/ffi/raylib/raylib.c ./src/java/Raylib/Raylib.java
	javac -h ./src/ffi/raylib/	./src/java/Raylib/Raylib.java
	clang --shared  -I./src/ffi/raylib/include -I./src/ffi/raylib/ ./src/ffi/raylib/raylib.c -o ./src/ffi/raylib/libraymw.so -L/usr/local/lib -lraylib -lm 
	sudo mv -v src/ffi/raylib/libraymw.so /usr/local/lib

run_macos:
	java -Xcheck:jni -XstartOnFirstThread -XX:+ShowMessageBoxOnError -XX:+UseSignalChaining -XX:+ShowCodeDetailsInExceptionMessages kopper 

run_linux:
	java -Xcheck:jni -XX:+ShowMessageBoxOnError -XX:+UseSignalChaining -XX:+ShowCodeDetailsInExceptionMessages kopper 


clean:
	rm $(MODEL_PATH)/*.class
	rm $(STYLE_PATH)/*.class
	rm $(MATH_PATH)/*.class
	rm $(CAMERA_PATH)/*.class
	rm $(RUNNABLE_PATH)/*.class
	rm $(ENTITY_PATH)/*.class
	rm src/java/Kopper/*.class
	rm *.class
