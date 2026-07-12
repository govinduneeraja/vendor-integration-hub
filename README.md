# Vendor Integration Hub

A Java-based application that demonstrates vendor data integration using MongoDB. The project connects to a MongoDB database, processes vendor information, and performs CRUD operations using the MongoDB Java Driver.

## Features

- Connects to MongoDB database
- Performs vendor data integration
- Uses MongoDB Java Driver (Sync)
- JSON parsing using Gson
- Simple Java application without build tools

## Project Structure

```
vendor-integration-hub/
│
├── VendorIntegrationHub.java         # Main Java source file
├── VendorIntegrationHub.class        # Compiled Java class
├── bson-4.11.0.jar                   # BSON Library
├── mongodb-driver-core-4.11.0.jar    # MongoDB Core Driver
├── mongodb-driver-sync-4.11.0.jar    # MongoDB Sync Driver
├── CLASS PATH EXECUTION AND COMPILE.txt
└── README.md
```

## Technologies Used

- Java
- MongoDB
- MongoDB Java Driver 4.11.0
- Gson 4.11.0

## Prerequisites

Before running the project, make sure you have:

- Java JDK 8 or above
- MongoDB installed locally or MongoDB Atlas account
- Command Prompt or Terminal
- MongoDB Java Driver libraries
- Gson library

## Setup

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/vendor-integration-hub.git
cd vendor-integration-hub
```

### 2. Configure MongoDB

Update the MongoDB connection string inside `VendorIntegrationHub.java`.

Example:

```java
MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
```

Or for MongoDB Atlas:

```java
MongoClient mongoClient = MongoClients.create("your-atlas-connection-string");
```

## Compile

Windows

```bash
javac -cp ".;mongodb-driver-sync-4.11.0.jar;mongodb-driver-core-4.11.0.jar;bson-4.11.0.jar;gson-4.11.0.jar" VendorIntegrationHub.java
```

Linux/macOS

```bash
javac -cp ".:mongodb-driver-sync-4.11.0.jar:mongodb-driver-core-4.11.0.jar:bson-4.11.0.jar:gson-4.11.0.jar" VendorIntegrationHub.java
```

## Run

Windows

```bash
java -cp ".;mongodb-driver-sync-4.11.0.jar;mongodb-driver-core-4.11.0.jar;bson-4.11.0.jar;gson-4.11.0.jar" VendorIntegrationHub
```

Linux/macOS

```bash
java -cp ".:mongodb-driver-sync-4.11.0.jar:mongodb-driver-core-4.11.0.jar:bson-4.11.0.jar:gson-4.11.0.jar" VendorIntegrationHub
```

## Project Workflow

1. Connect to MongoDB.
2. Read vendor data.
3. Convert data using Gson.
4. Insert or update vendor information.
5. Display processed vendor details.
6. Close the database connection.

## Dependencies

- MongoDB Driver Sync 4.11.0
- MongoDB Driver Core 4.11.0
- BSON 4.11.0
- Gson


