#!/bin/bash
mkdir -p out
echo "Compiling..."
javac -cp "lib/*" -d out src/*.java tests/*.java
if [ $? -ne 0 ]; then
    echo "❌ Compilation failed. Fix the errors above and try again."
    exit 1
fi
echo "Running tests..."
java -jar lib/junit-platform-console-standalone-1.10.2.jar --class-path out --scan-classpath --details verbose
