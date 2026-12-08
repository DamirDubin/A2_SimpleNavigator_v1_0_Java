# --- Настройки ---
JAVAC = javac
JAR = jar
JAVA = java
SRC_DIR = src
OUT_DIR = out
LIB_DIR = lib
TEST_DIR = test

# JUnit для запуска тестов из консоли
JUNIT_JAR = lib/junit-platform-console-standalone.jar

# --- Поиск исходников ---
GRAPH_SRC = $(wildcard $(SRC_DIR)/graph/*.java) $(wildcard $(SRC_DIR)/containers/*.java)
ALGO_SRC = $(wildcard $(SRC_DIR)/algorithms/*.java)
TEST_SRC = $(wildcard $(TEST_DIR)/*/*.java) $(wildcard $(TEST_DIR)/*.java)

# --- Цели ---
all: s21_graph s21_graph_algorithms main

# 1. Создаем папки (без вложенности, только плоские)
$(OUT_DIR) $(LIB_DIR):
	@cmd /c "if not exist $(OUT_DIR) mkdir $(OUT_DIR)"
	@cmd /c "if not exist $(LIB_DIR) mkdir $(LIB_DIR)"

# 2. Библиотека s21_graph
s21_graph: $(GRAPH_SRC) | $(OUT_DIR) $(LIB_DIR)
	$(JAVAC) -d $(OUT_DIR) $(GRAPH_SRC)
	cd $(OUT_DIR) && $(JAR) cf ../$(LIB_DIR)/s21_graph.jar graph containers

# 3. Библиотека s21_graph_algorithms
s21_graph_algorithms: s21_graph $(ALGO_SRC) | $(OUT_DIR) $(LIB_DIR)
	$(JAVAC) -d $(OUT_DIR) -cp $(OUT_DIR) $(ALGO_SRC)
	cd $(OUT_DIR) && $(JAR) cf ../$(LIB_DIR)/s21_graph_algorithms.jar algorithms

# 4. Запуск тестов (компилируем прямо в out, без подпапок!)
test: all | $(OUT_DIR)
	@if not exist $(JUNIT_JAR) (echo Error: Download JUnit to lib/ && exit 1)
	$(JAVAC) -d $(OUT_DIR) -cp "$(OUT_DIR);$(JUNIT_JAR)" $(TEST_SRC)
	$(JAVA) -jar $(JUNIT_JAR) --class-path "$(OUT_DIR)" --scan-class-path

#  Сборка консольного интерфейса
MAIN_SRC = $(wildcard $(SRC_DIR)/main/*.java)

main: s21_graph_algorithms $(MAIN_SRC) | $(OUT_DIR)
	$(JAVAC) -d $(OUT_DIR) -cp $(OUT_DIR) $(MAIN_SRC)

# Запуск интерфейса
run: main
	$(JAVA) -cp $(OUT_DIR) main.Main

# Очистка (JUnit сохраняется)
clean:
	@if exist $(OUT_DIR) rmdir /s /q $(OUT_DIR)
	@if exist $(LIB_DIR)\s21_graph.jar del /q $(LIB_DIR)\s21_graph.jar
	@if exist $(LIB_DIR)\s21_graph_algorithms.jar del /q $(LIB_DIR)\s21_graph_algorithms.jar