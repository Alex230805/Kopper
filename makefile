
# main kopper source file path
KP=src/java/Kopper
# allocator and memory related source file
AP=src/java/Allocator
# raylib java path
RLP=src/java/Raylib
# exception and error path
EXP=src/java/Exceptions
# renderer path
KRP=src/java/Renderer

KOPPER_DEP=$(AP)/Allocator.java $(RLP)/Raylib.java $(KP)/GameUtils.java $(KP)/Counter.java
KOPPER_M=$(KP)/Vector2.java $(KP)/Vector3.java $(KP)/Line.java $(KP)/CompCStruct.java $(KP)/Camera3D.java $(KP)/CameraMode.java $(KP)/Mesh.java $(KP)/Model.java
KOPPER_STYLE=$(KP)/Color.java $(KP)/ColorPalette.java
KOPPER_ERROR=$(EXP)/NoGraphicException.java $(EXP)/Vector3AllocationException.java $(EXP)/Vector2AllocationException.java $(EXP)/ColorStructAllocationException.java $(EXP)/Vector3ReadException.java $(EXP)/Vector2ReadException.java $(EXP)/GenericMemorySegmentException.java
KOPPER_RENDER=$(KRP)/Renderer.java 

linux: raylib kopper

macos: raylib_macos kopper

kopper: $(KOPPER_DEP) kopper_exceptions kopper_style kopper_math kopper_render
	javac $(AP)/Allocator.java 
	javac $(RLP)/Raylib.java 
	javac $(KP)/GameUtils.java
	javac $(KP)/Counter.java
	javac kopper.java

kopper_exceptions: $(KOPPER_ERROR)
	javac $(EXP)/NoGraphicException.java
	javac $(EXP)/Vector3AllocationException.java 
	javac $(EXP)/Vector2AllocationException.java 
	javac $(EXP)/ColorStructAllocationException.java
	javac $(EXP)/Vector3ReadException.java 
	javac $(EXP)/Vector2ReadException.java
	javac $(EXP)/GenericMemorySegmentException.java

kopper_style: $(KOPPER_STYLE)
	javac $(KP)/Color.java
	javac $(KP)/ColorPalette.java

kopper_math: $(KOPPER_M)
	javac $(KP)/CompCStruct.java
	javac $(KP)/Vector2.java 
	javac $(KP)/Vector3.java 
	javac $(KP)/Line.java 
	javac $(KP)/Camera3D.java
	javac $(KP)/CameraMode.java
	javac $(KP)/Mesh.java
	javac $(KP)/Model.java


kopper_render: $(KOPPER_RENDER)
	javac $(KRP)/Renderer.java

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
