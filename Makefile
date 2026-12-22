# Boo - virtual pet (Java)
#   make        -> compile
#   make run    -> play
#   make test   -> run the JUnit tests (downloads JUnit into lib/ the first time)

SRC_DIR   := src
TEST_DIR  := test
BUILD     := build
LIB       := lib
MAIN      := packProiektua.JokoNagusia

JUNIT     := $(LIB)/junit-4.13.2.jar
HAMCREST  := $(LIB)/hamcrest-core-1.3.jar
MAVEN     := https://repo1.maven.org/maven2

SRCS      := $(wildcard $(SRC_DIR)/packProiektua/*.java)
TEST_SRCS := $(wildcard $(TEST_DIR)/packProiektua/*.java)
TESTS     := $(patsubst $(TEST_DIR)/%.java,%,$(TEST_SRCS))
TEST_CP   := $(BUILD)/classes:$(BUILD)/test-classes:$(JUNIT):$(HAMCREST)

all: $(BUILD)/classes

$(BUILD)/classes: $(SRCS)
	@mkdir -p $@
	javac -encoding UTF-8 -Xlint:unchecked -d $@ $(SRCS)
	@touch $@

run: all
	java -cp $(BUILD)/classes $(MAIN)

deps: $(JUNIT) $(HAMCREST)

$(JUNIT):
	@mkdir -p $(LIB)
	curl -fsSL -o $@ $(MAVEN)/junit/junit/4.13.2/junit-4.13.2.jar

$(HAMCREST):
	@mkdir -p $(LIB)
	curl -fsSL -o $@ $(MAVEN)/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar

test: all deps
	@mkdir -p $(BUILD)/test-classes
	javac -encoding UTF-8 -cp $(TEST_CP) -d $(BUILD)/test-classes $(TEST_SRCS)
	java -cp $(TEST_CP) org.junit.runner.JUnitCore $(subst /,.,$(TESTS))

clean:
	rm -rf $(BUILD)

fclean: clean
	rm -rf $(LIB)

re: fclean all

.PHONY: all run deps test clean fclean re
