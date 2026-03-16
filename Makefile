all:
	find src -name "*.java" > sources.txt
	javac -d . @sources.txt

clean:
	find . -name "*.class" -delete
	rm -f sources.txt simulation.txt

fclean: clean

re: fclean all
