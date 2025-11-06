# TP2: Criptografía

Este proyecto permite cifrar y descifrar archivos usando AES-256.

## Instrucciones rápidas

- Abrir terminal en la carpeta raíz del proyecto (`TP2`):

```bash
C:\Users\TuUsuario\Desktop\tp2-seguridad-informatica
```

- Compilar todos los archivos:

```bash
C:\Users\TuUsuario\Desktop\tp2-seguridad-informatica javac *.java
```

- Para cifrar un archivo:

  - Poner tu archivo a cifrar en la carpeta llamada 'para_cifrar'
  - Luego ejecutar el siguente comando utilizando el nombre del archivo a cifrar

```bash
java Main cifrar archivo_a_cifrar.txt
```

- Para descifrar un archivo:

  - Poner tu archivo a descifrar en la carpeta llamada 'para_descifrar'
  - Luego ejecutar el siguente comando utilizando el nombre del archivo a descifrar y la clave para descifrar ese archivo.

```bash
java Main descifrar ejemplo.txt.aes <clave_hex>
```
