# Workspace Project
(Project still in early development) 

## Project Overview
This project, named "Workspace," is a Spring Boot application designed to provide a HomeLab app for managing various functionalities. It includes modules for authentication, dashboard features, and common utilities. A key feature is the `apps` module, which houses distinct RESTful services for managing tasks, notes, and network-attached storage (NAS) operations. The application uses an H2 database for data persistence and provides a flexible file storage mechanism.


## Screenshot of the UI
<img width="1920" height="1080" alt="Screenshot From 2026-07-24 23-53-19" src="https://github.com/user-attachments/assets/f26a1f45-c9bb-4b69-978c-d146d5a20b6e" />
<img width="1920" height="1080" alt="Screenshot From 2026-07-24 23-53-24" src="https://github.com/user-attachments/assets/1aaec271-a3db-4aff-ab5e-f702673ff9b1" />
<img width="1920" height="1080" alt="Screenshot From 2026-07-24 23-53-28" src="https://github.com/user-attachments/assets/6661a1e9-4481-4bfe-aacf-ff520001b04b" />

<img width="1920" height="1080" alt="Screenshot From 2026-07-24 23-53-33" src="https://github.com/user-attachments/assets/5c9594af-5aa1-4022-ac07-be2b982d941a" />



## Technologies Used
*   **Spring Boot**: The foundational framework for building the application, enabling rapid development of production-ready Spring applications.
*   **Java 25**: The programming language version used, leveraging modern Java features.
*   **Maven**: The primary tool for dependency management and project build automation.
*   **Spring Data JPA**: Simplifies data access layers by providing powerful repository abstractions for interacting with the database.
*   **H2 Database**: A lightweight, in-memory relational database used for development and testing, easily configurable for file-based persistence.
*   **Spring Boot Starter WebMVC**: Provides all necessary dependencies for building RESTful APIs using Spring MVC.
*   **Spring Boot Starter Validation**: Facilitates robust data validation for incoming requests.
*   **Lombok**: A library that reduces boilerplate code for common Java patterns (e.g., getters, setters, constructors).

## Setup and Installation

### Prerequisites
*   Java Development Kit (JDK) 25
*   Apache Maven 3.x

### Steps
1.  **Clone the repository:**
    ```bash
    git clone <repository_url>
    cd Workspace
    ```
2.  **Build the project:**
    Use Maven to clean and install project dependencies and compile the code.
    ```bash
    mvn clean install
    ```
3.  **Run the application:**
    Start the Spring Boot application. It will typically run on port 8080.
    ```bash
    mvn spring-boot:run
    ```
    The application will start on the default Spring Boot port (usually 8080).

## Module Details

The core logic of the application is organized within `src/main/java/org/core/workspace/`.

### `org.core.workspace.WorkspaceApplication`
This is the main entry point of the Spring Boot application, responsible for bootstrapping the entire application context.

### `org.core.workspace.Authentication`
This module is dedicated to handling all aspects of user authentication and authorization. It provides REST endpoints for user registration, login, session management, and securing access to other application resources.

### `org.core.workspace.Dashboard`
This module focuses on providing API endpoints and business logic for dashboard-related functionalities. This might include fetching aggregated data, user-specific summaries, or quick access features.

### `org.core.workspace.apps`
This directory serves as a container for various independent RESTful applications or feature sets. Each subdirectory within `apps` represents a distinct micro-application with its own set of controllers, services, and data models.

*   #### `org.core.workspace.apps.nas`
    This module implements Network Attached Storage (NAS) functionalities. It provides REST endpoints for managing files, including uploading, downloading, deleting, and listing files stored in the configured `nas-storage` directory.
*   #### `org.core.workspace.apps.Notes`
    This module offers a RESTful API for managing user notes. It allows users to create, read, update, and delete notes, providing a simple yet effective note-taking service.
*   #### `org.core.workspace.apps.Tasks`
    This module provides a RESTful API for task management. Users can interact with endpoints to create, retrieve, update, and delete tasks, supporting basic to-do list or project task functionalities.

### `org.core.workspace.common`
This module acts as a shared library for the entire project. It contains common utilities, helper classes, data transfer objects (DTOs), custom exceptions, and shared configurations that are utilized across multiple other modules to ensure consistency and promote code reusability.

## Configuration

The `application.properties` file (`src/main/resources/application.properties`) is central to configuring the application's behavior:

*   **Application Name**: `spring.application.name=Workspace` - Identifies the application.
*   **H2 Database**:
    *   `spring.datasource.url=jdbc:h2:file:./data/atlasInventory`: Configures the H2 database to persist data in a file named `atlasInventory` within the `data` directory.
    *   `spring.datasource.username=sa`: Username for H2 database access.
    *   `spring.datasource.password=`: Password for H2 database access (empty by default).
*   **JPA Configuration**:
    *   `spring.jpa.database-platform=org.hibernate.dialect.H2Dialect`: Specifies the dialect for Hibernate to interact with H2.
    *   `spring.jpa.hibernate.ddl-auto=update`: Configures Hibernate to update the database schema automatically on application startup.
    *   `spring.jpa.show-sql=true`: Enables logging of SQL statements executed by Hibernate.
*   **H2 Console**:
    *   `spring.h2.console.path=/acp`: Sets the URL path for accessing the H2 database console.
    *   `spring.h2.console.enabled=true`: Enables the H2 console for database management.
*   **NAS Configuration**:
    *   `nas.storage.root=./nas-storage`: Defines the root directory where files for NAS operations will be stored, relative to the project's root.
    *   `spring.servlet.multipart.max-file-size=500MB`: Sets the maximum allowed size for individual file uploads.
    *   `spring.servlet.multipart.max-request-size=500MB`: Sets the maximum allowed size for a multipart request, including all files and form data.

## Usage

Once the application is running, you can interact with its various services:

*   **H2 Console**: Access the H2 database management console by navigating to `http://localhost:8080/acp` (or your configured port and path) in your web browser.
*   **API Endpoints**: Utilize tools like Postman, Insomnia, or `curl` to interact with the application's RESTful APIs.
    *   **Authentication**: Endpoints for user registration, login, etc.
    *   **Dashboard**: Endpoints for fetching dashboard-related data.
    *   **NAS**: Endpoints for file upload, download, deletion, and listing (e.g., `http://localhost:8080/api/nas/...`).
    *   **Notes**: Endpoints for managing notes (e.g., `http://localhost:8080/api/notes/...`).
    *   **Tasks**: Endpoints for managing tasks (e.g., `http://localhost:8080/api/tasks/...`).

The `nas-storage` directory at the project root will be used by the application to store files, as configured by `nas.storage.root`.


