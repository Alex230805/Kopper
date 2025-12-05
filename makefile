
all: raylib kopper

kopper: src/java/Allocator/Allocator.java src/java/Raylib/Raylib.java src/java/Kopper/GameUtils.java src/java/Kopper/Vector2.java
	javac src/java/Kopper/Vector2.java
	javac src/java/Kopper/GameUtils.java
	javac src/java/Raylib/Raylib.java
	javac src/java/Allocator/Allocator.java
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
