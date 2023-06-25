(cls && javac *.java -Xlint:-unchecked && java %~n1 && del *.class) || (echo [cow] compilation failed ) || (clear && javac *.java -Xlint:-unchecked && java $(basename "$1" .java) && rm *.class)
