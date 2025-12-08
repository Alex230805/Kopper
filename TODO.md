## General

- Add Transform class and translation methods to comunicate with C
- Finish model class based which use the Transform

## On GameUtils.java

- Add read methods for updating the Camera3D from his allocated pointer, usable when C update the shared camera struct
- Add read methods for updating the Mesh from his allocated pointer, usable when C update the shared camera struct 
- When Transform is finished, add read methods for updating the Transform object from his shared pointer
- When Matrix is finished, add read methods for updating the Matrix  object from his shared pointer

## Runtime

- Add a proper way to thread-schedule things alongside the main game loop

