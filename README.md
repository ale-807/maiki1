# Hello Kitty Biblioteca (versión divertida sin base de datos)

Proyecto Java simple que simula una biblioteca temática de Hello Kitty.

## Características

- Interfaz de consola
- Almacenamiento en memoria (no usa MySQL)
- Préstamos y devoluciones simuladas por nombre de 'fan'

## Ejecutar

Compilar con javac:
```bash
mkdir -p out
javac -d out src/main/java/hkapp/*.java
java -cp out hkapp.Main
```

O usar IDE y ejecutar la clase `hkapp.Main`.
