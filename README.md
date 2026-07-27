# JavaCore — Practice Code

> Code thực hành theo sách **Core Java, Volume I & II** (Cay S. Horstmann, 13th Edition).
> Note lý thuyết nằm ở vault: `dev-note/3 - Backend/Road to Backend Developer/02 - Java/`

## Quy ước

Thư mục đặt tên **theo chủ đề**, không theo số chương — tên package đọc có nghĩa
(`vol1.fundamentals.IntegerTypes` thay vì `vol1.ch03.IntegerTypes`).
Mỗi file là một class có `main()`, chạy độc lập được.

## Cấu trúc

```
src/
├── vol1/                     ← Volume I: Fundamentals
│   ├── fundamentals/         ch03  Fundamental Programming Structures  ← ĐANG HỌC
│   ├── objects/              ch04  Objects and Classes ⭐
│   ├── inheritance/          ch05  Inheritance ⭐
│   ├── interfaces/           ch06  Interfaces, Lambda, Inner Classes
│   ├── exceptions/           ch07  Exceptions, Assertions, Logging
│   ├── generics/             ch08  Generic Programming
│   ├── collections/          ch09  Collections ⭐
│   ├── concurrency/          ch10  Concurrency ⭐⭐
│   ├── annotations/          ch11  Annotations
│   └── modules/              ch12  Module System
│
└── vol2/                     ← Volume II: Advanced Features
    ├── streams/              ch01  Streams
    ├── io/                   ch02  Input and Output
    ├── xml/                  ch03  XML
    ├── networking/           ch04  Networking
    ├── database/             ch05  Database Programming ⭐
    ├── datetime/             ch06  Date and Time API
    ├── i18n/                 ch07  Internationalization
    ├── scripting/            ch08  Scripting, Compiling, Annotation Processing
    ├── modules/              ch09  Module System
    ├── security/             ch10  Security
    ├── swing/                ch11  Advanced Swing and Graphics
    └── nativemethods/        ch12  Native Methods
```

> ch01 (An Introduction to Java) và ch02 (The Java Programming Environment)
> là lý thuyết/setup, không có thư mục code.

Hiện tại mới có `vol1/fundamentals/`, các thư mục còn lại tạo dần khi học tới.

## Compile & Run

Class có `package` nên phải chạy **từ thư mục gốc project**, không `cd` vào trong.

```bash
# Compile 1 file vào bin/
javac -d bin src/vol1/fundamentals/IntegerTypes.java

# Chạy — dùng tên đầy đủ package.ClassName
java -cp bin vol1.fundamentals.IntegerTypes
```

```bash
# Compile cả package
javac -d bin src/vol1/fundamentals/*.java

# Compile toàn bộ project
find src -name "*.java" | xargs javac -d bin
```

Với file **một class, không package** thì chạy thẳng được (Java 11+):

```bash
java src/App.java
```

## JDK

Temurin 21 (LTS) — kiểm tra bằng `javac --version`.
