.PHONY: all test clean

all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java

run:
	java -cp classes org.ioopm.calculator.Calculator

test:
	javac -cp "classes:junit-platform-console-standalone-1.8.1.jar" -d classes tests/*.java
	java -jar junit-platform-console-standalone-1.8.1.jar --class-path classes --scan-class-path

systemtest:
	java -cp classes org.ioopm.calculator.Calculator -test < tests/testdata/input1.txt > tests/testdata/output1.txt
	java -cp classes org.ioopm.calculator.Calculator -test < tests/testdata/input2.txt > tests/testdata/output2.txt
	diff -u tests/testdata/expected_output1.txt tests/testdata/output1.txt
	diff -u tests/testdata/expected_output2.txt tests/testdata/output2.txt

clean:
	rm -rf classes
	rm -f src/org/ioopm/calculator/ast/*.class