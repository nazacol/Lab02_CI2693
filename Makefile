all: compile run

compile:
	kotlinc Sudoku.kt -include-runtime -d Sudoku.jar

run:
	java -jar Sudoku.jar 600900030200305001001806400008102900700000008006708200002609500800203009005010300

clean:
	rm -f Sudoku.jar