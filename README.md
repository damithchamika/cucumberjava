# Running the tests

The project requires JDK 17 or newer. Maven automatically selects an installed
JDK for compilation and tests; if it cannot find one, set `JAVA_HOME` to the
JDK or configure a JDK toolchain in `~/.m2/toolchains.xml`.

The browser scenario also requires Chrome and a ChromeDriver compatible with
the installed Chrome version. The configured driver in
`src/main/resources/Configuration.properties` is a Windows executable. On
other platforms, install a native ChromeDriver and override the path:

```sh
mvn clean test -Dwebdriver.chrome.driver=/path/to/chromedriver
```

ChromeDriver downloads and version matching information are available from
[Chrome for Testing](https://googlechromelabs.github.io/chrome-for-testing/).

Run the cart scenario by tag:

```sh
mvn test -Dcucumber.filter.tags="@addLaptopToCart"
```

Amazon may require human verification after opening the search result. This
automation-only scenario fails with a message when it detects that check; it
does not complete the verification.
