# File Encryption and Decryption System in JAVA
1st
This project provides a GUI-based user authentication and file selection facility using MySQL, JavaSwing, and the AES Cipher Algorithm. It supports encrypting and decrypting multiple file types.

## Features

- Users can choose a file (any type) and a key to encrypt the file and store it in a database or download the encrypted file.
- Users can select a file to decrypt and enter the same key used during the encryption of the file.

## Requirements

- Java 8 or higher
- MySQL
- JavaSwing library

## How to use

1. Run the program and enter your credentials to log in.
2. Select the option to encrypt or decrypt a file.
3. Choose the file and enter the key.
4. Click the "Encrypt" or "Decrypt" button to process the file.
5. If you chose to encrypt the file, you can choose to store it in the database or download it.

## Open encrypted files from File Explorer

You can open a `.encrypted` file directly from your system. It will prompt for the key, decrypt the file next to the encrypted file, and then open it with the default app.

1. Compile:
```powershell
mkdir out -ErrorAction SilentlyContinue
javac -cp "main/java/mysql-connector-j-8.0.45.jar" -d out main/java/*.java
```
2. Open a file by path:
```powershell
java -cp "out;main/java/mysql-connector-j-8.0.45.jar" main.java.OpenEncrypted "C:\Path\to\file.encrypted"
```
3. (Optional) Set a file association so double-clicking `.encrypted` uses the opener:
```powershell
ftype EncryptXEncrypted="C:\Program Files\Java\jre1.8.0_XXX\bin\javaw.exe" -cp "C:\Path\to\EncryptX\File-Encryption-System\out" main.java.OpenEncrypted "%1"
assoc .encrypted=EncryptXEncrypted
```
Adjust the Java path and project path for your system.

## Credits

- AES Cipher Algorithm
- MySQL
- JavaSwing library


