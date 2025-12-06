
# main kopper source file path
KP=src/java/Kopper
# allocator and memory related source file
AP=src/java/Allocator
# raylib java path
RLP=src/java/Raylib

KOPPER_DEP=$(AP)/Allocator.java $(RLP)/Raylib.java $(KP)/GameUtils.java 
KOPPER_M=$(KP)/Vector2.java $(KP)/Vector3.java $(KP)/Line.java $(KP)/CompCStruct.java
KOPPER_STYLE=$(KP)/Color.java $(KP)/ColorPalette.java



all: raylib kopper

kopper: $(KOPPER_DEP) $(KOPPER_M)
	javac $(KP)/CompCStruct.java
	javac $(KP)/Vector2.java 
	javac $(KP)/Vector3.java 
	javac $(KP)/Line.java 
	javac $(AP)/Allocator.java 
	javac $(RLP)/Raylib.java 
	javac $(KP)/GameUtils.java
	javac $(KP)/Color.java
	javac $(KP)/ColorPalette.java
	javac kopper.java

raylib_macos: ./src/ffi/raylib/raylib.c ./src/java/Raylib/Raylib.java
	javac -h ./src/ffi/raylib/	./src/java/Raylib/Raylib.java
	clang --shared -framework CoreVideo -framework IOKit -framework Cocoa -framework GLUT -framework OpenGL -I./src/ffi/raylib/include -I./src/ffi/raylib/ ./src/ffi/raylib/raylib.c -o ./src/ffi/raylib/libraymw.so -L/usr/local/lib -lraylib -lm 
	sudo mv -v src/ffi/raylib/libraymw.so /usr/local/lib

raylib: ./src/ffi/raylib/raylib.c ./src/java/Raylib/Raylib.java
	javac -h ./src/ffi/raylib/	./src/java/Raylib/Raylib.java
	clang --shared  -I./src/ffi/raylib/include -I./src/ffi/raylib/ ./src/ffi/raylib/raylib.c -o ./src/ffi/raylib/libraymw.so -L/usr/local/lib -lraylib -lm 
	sudo mv -v src/ffi/raylib/libraymw.so /usr/local/lib

run:
	java -Xcheck:jni -XstartOnFirstThread -XX:+ShowMessageBoxOnError -XX:+UseSignalChaining -XX:+ShowCodeDetailsInExceptionMessages kopper 
