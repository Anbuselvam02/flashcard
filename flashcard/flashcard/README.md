### Flashcard Microservice
# Overview

- Flashcard Microservice provides functionality to store, manage, and retrieve flashcards for users based on their incorrect answers in questionnaires or quizzes. Users can review and practice their wrong answers, improving learning outcomes.

### Configuration Files

To run the service in different environments (localhost, development, production), update the following files:

### 1. flashcard-service/src/main/resources/application.properties

# Database Configuration:

# Environment	URL	Username	Password
-localhost	jdbc:mysql://127.0.0.1:3306/flashcards	root	pass
-dev	jdbc:mysql://dev-mysql:3306/flashcards	devuser	devpass
-prod	jdbc:mysql://prod-mysql:3306/flashcards	produser	prodpass


