# selenium-manager-bug

This sample project demonstrates issue https://github.com/SeleniumHQ/selenium/issues/16314

How to run:
1. Clone the project
2. Run `./gradlew`

Expected result:
* All tests run quickly

Actual result:
* Some tests fail with SeleniumManager errors like `"Cannot run program "/home/runner/.cache/selenium/manager/0.4.35/selenium-manager": error=26, Text file busy"` 
