# NatWest Assignment - Ocean Explorer Kata

You are part of a team that explores the bottom of the sea using a remotely controlled submersible probe. Develop the
API that allows control of the probe from the surface using a set of interpreted controls.

## Requirement

You have a defined grid representing the ocean floor where the probe location can be identified using x/y co-ordinates

You are given an initial starting point (x/y) for the probe and direction it is facing

The probe will receive a set of commands:

* I should be able to
* Move forwards and backwards
* Turn left and right
* Stay on the grid
* Avoid obstacles in the grid
* Print a summary of the co-ordinates visited

## Solution Notes

The solution is developed in Java using Spring Boot. There are a few dependencies to make sure the request and response
are validated and an appropriate response and status code is maintained. You'll need Java 17 to run this application.

**POST /v1/probe/move** - This API expects a body that contains the following information

* commands - string: Set of commands
* startingDirection - string/enum (NORTH/SOUTH/EAST/WEST): The starting direction in which the probe is facing
* startingColIdx - Integer: Starting index of the probe along x-axis
* startingRowIdx - Integer: Starting index of the probe along the y-axis
* numCols - Integer: Width of the ocean or number of columns
* numRows - Integer: Height of the ocean or number of rows
* obstacles - List<Point>: A point is a coordinate (col, row) on the ocean, This will be used to set the obstacles

`Note: Obstacles are denoted by 1 and Path is denoted by 0`

To make sure a valid request is passed, the application utilizes the capabilities
of [Spring Boot Starter Validation](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-validation).

Following validations are applied to the request:

* commands - Mandatory, Commands must only contain L (Left), R (Right), F (Forward), B (Backward)
* startingDirection - Mandatory, Allowed Values - [NORTH, WEST, SOUTH, EAST]
* startingColIdx - Mandatory, >=0 (Index starting from 0)
* startingRowIdx - Mandatory, >=0 (Index starting from 0)
* numCols - Mandatory, >0 (Starting from 1)
* numRows - Mandatory, >0 (Starting from 1)
* obstacles - Mandatory, Can be an empty list

Validations on a [Point](src/main/java/py/natwest/assignment/model/dto/Point.java)

* row - Mandatory, >=0
* col - Mandatory, >=0

Apart from these, to add a custom validations, I've gone with @interface to create a class level annotation that runs checks like

* Commands must only contain L (Left), R (Right), F (Forward), B (Backward)
* Obstacle coordinates must be within grid
* Starting row and column index must be within grid bounds

### Cases

I've added two cases for visualizing the process, you can refer them at:

* [Case 1](cases/Case1.jpeg)
* [Case 2](cases/Case2.jpeg)
* Test Cases are also written covering more cases - [More Tests](src/test/java/py/natwest/assignment/service/implementations/ProbeServiceImplTest.java)

### Run this application

* Run `mvn clean install`
* Run `mvn spring-boot:run` or click run button on your IDE
* Application should start at port 8080 by default

### Important URLs

* Swagger - http://localhost:8080/swagger-ui/index.html
* If you want to postman, you can make a POST API call to http://localhost:8080/v1/probe/move with the following sample JSON body

### Sample Request and Response

Request

`{
    "numRows": 3,
    "numCols": 3,
    "startingRowIdx": 0,
    "startingColIdx": 0,
    "startingDirection": "SOUTH",
    "commands": "FFBBLFRFLFLF",
    "obstacles": [
        {
            "row": 0,
            "col": 2
        }
    ]
}`

Response

`{
    "grid": "[[0, 0, 1], [0, 0, 0], [0, 0, 0]]",
    "finalRow": 1,
    "finalCol": 2,
    "direction": "NORTH",
    "visited": [
        {
            "col": 0,
            "row": 0
        },
        {
            "col": 0,
            "row": 1
        },
        {
            "col": 0,
            "row": 2
        },
        {
            "col": 0,
            "row": 1
        },
        {
            "col": 0,
            "row": 0
        },
        {
            "col": 1,
            "row": 0
        },
        {
            "col": 1,
            "row": 1
        },
        {
            "col": 2,
            "row": 1
        }
    ],
    "stopped": true
}`