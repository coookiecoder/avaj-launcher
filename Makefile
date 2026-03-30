all:
	find src -name "*.java" > sources.txt
	javac -d . @sources.txt

clean:
	find . -name "*.class" -delete
	rm -f sources.txt simulation.txt

run: all
	java com.cookie.simulator.Simulator scenario.txt

fclean: clean

re: fclean all
