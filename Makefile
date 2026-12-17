all: build

build: 
	@echo 'Building the EpollEventDrivenServer project...'
	mvn clean install

run: build
	@echo 'Running the EpollEventDrivenServer...'
	java -jar target/epoll-event-driven-server-1.0.0.jar

test-unit: 
	@echo 'Running unit tests...'
	mvn test

test-integration: 
	@echo 'Running integration tests...'
	./tests/test_runner

clean: 
	@echo 'Cleaning the project...'
	mvn clean
