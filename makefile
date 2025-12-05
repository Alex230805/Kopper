

all: raylib kopper

kopper: src/java/Allocator/Allocator.java src/java/Raylib/Raylib.java
	javac src/java/Raylib/Raylib.java
	javac src/java/Allocator/Allocator.java
	javac kopper.java


raylib: ./src/ffi/raylib/raylib.c ./src/java/Raylib/Raylib.java
	javac -h ./src/ffi/raylib/	./src/java/Raylib/Raylib.java
	gcc -I./src/ffi/raylib/include -I./src/ffi/raylib/ ./src/ffi/raylib/raylib.c --shared -o ./src/ffi/raylib/libraymw.so -L/usr/local/lib -lraylib -lm -framework CoreVideo -framework IOKit -framework Cocoa -framework GLUT -framework OpenGL	
	sudo mv -v src/ffi/raylib/libraymw.so /usr/local/lib

run:
	java -enable-native-access=ALL-UNNAMED kopper
