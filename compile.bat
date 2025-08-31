@echo off
echo ================================================
echo Learning Management System - Compilation Script
echo Developed by: Mushtaque Ali, Farhan Ali, Haseeb
echo ================================================

REM Create directories if they don't exist
if not exist "bin" mkdir bin

echo.
echo [INFO] Compiling Java source files...

REM Compile all Java files explicitly
javac -d bin ^
src\main\java\com\lms\Main.java ^
src\main\java\com\lms\models\User.java ^
src\main\java\com\lms\models\Student.java ^
src\main\java\com\lms\models\Instructor.java ^
src\main\java\com\lms\models\Course.java ^
src\main\java\com\lms\models\Enrollment.java ^
src\main\java\com\lms\dao\UserDAO.java ^
src\main\java\com\lms\dao\CourseDAO.java ^
src\main\java\com\lms\dao\EnrollmentDAO.java ^
src\main\java\com\lms\services\UserService.java ^
src\main\java\com\lms\services\CourseService.java ^
src\main\java\com\lms\services\EnrollmentService.java ^
src\main\java\com\lms\exceptions\UserNotFoundException.java ^
src\main\java\com\lms\exceptions\CourseNotFoundException.java ^
src\main\java\com\lms\exceptions\DuplicateUserException.java ^
src\main\java\com\lms\exceptions\InvalidInputException.java ^
src\main\java\com\lms\utils\ValidationUtils.java ^
src\main\java\com\lms\utils\DatabaseConnection.java

if %errorlevel% neq 0 (
    echo [ERROR] Main source compilation failed!
    echo Please check if all source files exist in the correct directories.
    pause
    exit /b 1
)

echo [SUCCESS] Main source files compiled successfully!

REM Compile test files if they exist and JUnit is available
if exist "lib\junit-4.13.2.jar" (
    if exist "src\test" (
        echo [INFO] Compiling test files...
        javac -cp "bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" -d bin ^
        src\test\java\com\lms\services\UserServiceTest.java ^
        src\test\java\com\lms\services\CourseServiceTest.java ^
        src\test\java\com\lms\services\EnrollmentServiceTest.java ^
        src\test\java\com\lms\models\StudentTest.java ^
        src\test\java\com\lms\models\CourseTest.java
        
        if %errorlevel% equ 0 (
            echo [SUCCESS] Test files compiled successfully!
        ) else (
            echo [WARNING] Test compilation failed, but main application should work.
        )
    )
) else (
    echo [INFO] JUnit not found - skipping test compilation
)

echo.
echo ================================================
echo Compilation completed successfully!
echo You can now run the application using run.bat
echo ================================================
pause
