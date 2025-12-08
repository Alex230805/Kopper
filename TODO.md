## General

- Add Transform class and translation methods to comunicate with C
- Add matrix class and translation methodds to comunicate with C
- Finish model class based which use the Transform and the Matrix object

## On GameUtils.java

- Add read methods for updating the Camera3D from his allocated pointer, usable when C update the shared camera struct
- Add read methods for updating the Mesh from his allocated pointer, usable when C update the shared camera struct
- When Transform is finished, add read methods for updating the Transform object from his shared pointer
- When Matrix is finished, add read methods for updating the Matrix  object from his shared pointer
- Optimize Override methods for each type of Class ( for example Override Camera3D should call a method writeCamera3D which accept a his position inside the allocator, this to avoid copyed codes around the interface)

## Runtime

- Add a proper way to thread-schedule things alongside the main game loop


## Source code

- Create a proper organization to store each type of class
- Vector, Cube, Camera3D should have a base Model folder
- Transform, Matrix must be placed in a  Math folder 

