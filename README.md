## Name & Student ID
Name: Jamie Boseley
Student ID: 1368525
ID: jboseley

## Problem Description
The purpose of this program is to implement a basic day planner program and GUI using object-oriented methodologies in Java. The day planner contains support for home, school, and other activities where the user can add and search via the day planner.

## Assumptions & Limitations
Some assumptions for the day planner program include:
- The user enters the date in the format: YYYY/MM/DD, HH:MM.
- A leap year is divisible by 4, except for years that are divisible by 100 unless they are also divisible by 400.
Some limitaitons for the day planner program include:
- Activities can not be deleted from the day planner.

## User Guide
Start from one directory above dayplanner and run the following two commands to compile:
- javac dayplanner/*.java
- jar cvfe DayPlanner.jar dayplanner.Main dayplanner/*.class
Remaining one directory above dayplanner, run the following command to run the program with a file path:
- java -jar DayPlanner.jar 'path'

## Test Plan
### File I/O Testing
- No filename provided -> Show error and exit program
- Filename provided for first time -> No input but output to new file
- Filename provided for outputted file -> Input from file and output to same file
- Save empty dayplanner -> Write empty file
- Save dayplanner with multiple activites -> Write all activities to file separated by '\n'
- Save dayplanner containing an Other activity -> Write additional location field
### Command Menu Testing:
- Click Commands -> shows drop down menu.
- Click Add -> shows add activity interface.
- Click Search -> shows Search Activity interface.
- Click 'X' or Quit -> saves DayPlanner and quits program.
### Add Menu Testing
- Expected to require type, title, start time, and end time (location for other).
- Comment should be allowed to be optional.
- Click Reset -> Clear all fields
- Click Add -> Add activity to DayPlanner or show error.
## Time Validation Testing
- User entered strings that do not follow the following format (YYYY/MM/DD, HH:MM) should be rejected, show an error message.
- Leading zeroes should not be required and are expected to be shown regardless of if they are entered.
- The earliest time (1/1/1, 00:00), a regular time (2026/09/21, 20:00) and Febuary 29 with a leap year (2024/02/29, 12:01) are expected to be valid dates.
- The 31st of November is expected to be rejected (2026/11/31, 8:00).
- Time with invalid year, month, day, hour or minutes are expected to be rejected.
### Search Menu Testing
- Leaving activity type, start time, end time, or keywords empty is expected to leave them out of the search and display all activities.
- Searching by activity is expected to search the specified activity type.
- Start time is expected to be rejected if it proceeds end time.
- Searching by keywords is expected to match whole words.
- Searching by keywords is expected to ignore capitalization.
- Searching by keywords is expected to match words at beginning, middle, or end of title.
- Searching without start time xor end time is expected to filter only by the specified period.
- Searching an empty array is expected to show no results.
- Searching a full array is expected to show matching results.
- Searching a half full array is expected to show matching results
- Click Reset -> Clear all fields
- Click Search -> Perform search