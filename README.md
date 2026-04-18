# FileManager

Simple console file manager in Java.

This is an entry-level learning project where I practice:
- Java OOP
- working with files and folders (`java.nio.file`)
- building a small command-line app

## What it can do

Commands available now:
- `ls [path]`
- `cd <path>`
- `pwd`
- `touch <path>`
- `rm <path>`
- `mkdir [-p] <path>`
- `mv <source> <destination>`
- `cp [-r] <source> <destination>`
- `cat <path>`
- `find <path> [-name <pattern>] [-type f|d]`
- `tail [-n <lines>] [-c <bytes>] [-q] [-v] <path>`
- `exit`

## Stack

- Java 18
- Maven

## Run the project

Requirements:
- JDK 18+
- Maven

Build:
```bash
mvn clean package
```

Start:
```bash
mvn -q compile
java -cp target/classes org.example.Main
```

Example session:
```text
pwd
ls
mkdir demo
cd demo
touch notes.txt
ls
exit
```

## Current limitations

- Start folder is hardcoded right now.
- Paths with spaces are not fully supported.
- No tests yet.

## Next steps

- Improve start directory logic
- Add `help` command
- Add basic tests (JUnit)
