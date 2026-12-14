[![Published on Vaadin Directory](https://img.shields.io/badge/Vaadin%20Directory-published-00b4f0.svg)](https://vaadin.com/directory/component/year-month-calendar-add-on)
[![Stars on vaadin.com/directory](https://img.shields.io/vaadin-directory/star/year-month-calendar-add-on.svg)](https://vaadin.com/directory/component/year-month-calendar-add-on)
[![Build Status](https://github.com/FlowingCode/YearMonthCalendarAddon/actions/workflows/maven.yml/badge.svg)](https://github.com/FlowingCode/YearMonthCalendarAddon/actions/workflows/maven.yml)
[![Maven Central](https://img.shields.io/maven-central/v/org.vaadin.addons.flowingcode/year-month-calendar)](https://mvnrepository.com/artifact/org.vaadin.addons.flowingcode/year-month-calendar)
[![Javadoc](https://img.shields.io/badge/javadoc-00b4f0)](https://javadoc.flowingcode.com/artifact/org.vaadin.addons.flowingcode/year-month-calendar)

# Year/Month Calendar Add-on

Full year / month calendar for Vaadin 22+

## Features

* Java API for applying CSS class names to specific dates
* Selection listener
* Responsive layout

## Supported versions

| Vaadin Version | Add-on Version |
|---|---|
| 24-25 | 4.x |
| 23 | 2 |

## Online demo

[Online demo here](https://addonsv25.flowingcode.com/year-month-calendar)

## Download release

[Available in Vaadin Directory](https://vaadin.com/directory/component/year-month-calendar-add-on)

### Maven install

Add the following dependencies in your pom.xml file:

```xml
<dependency>
   <groupId>org.vaadin.addons.flowingcode</groupId>
   <artifactId>year-month-calendar</artifactId>
   <version>X.Y.Z</version>
</dependency>
```

Release versions since 4.6.2 are available from Maven Central repository. Earlier versions are available from the Vaadin add-on repository. SNAPSHOT versions are published to [GitHub Packages](https://github.com/FlowingCode/YearMonthCalendarAddon/packages) (`https://maven.pkg.github.com/FlowingCode/YearMonthCalendarAddon`), which requires authenticating with a GitHub token that has the `read:packages` scope.


## Building and running demo

- git clone repository
- mvn clean install jetty:run

To see the demo, navigate to http://localhost:8080/

## Release notes

See [here](https://github.com/FlowingCode/YearMonthCalendarAddon/releases)

## Issue tracking

The issues for this add-on are tracked on its github.com page. All bug reports and feature requests are appreciated. 

## Contributions

Contributions are welcome. There are two primary ways you can contribute: by reporting issues or by submitting code changes through pull requests. To ensure a smooth and effective process for everyone, please follow the guidelines below for the type of contribution you are making.

#### 1. Reporting Bugs and Requesting Features

Creating an issue is a highly valuable contribution. If you've found a bug or have an idea for a new feature, this is the place to start.

* Before creating an issue, please check the existing issues to see if your topic is already being discussed.
* If not, create a new issue, choosing the right option: "Bug Report" or "Feature Request". Try to keep the scope minimal but as detailed as possible.

> **A Note on Bug Reports**
> 
> Please complete all the requested fields to the best of your ability. Each piece of information, like the environment versions and a clear description, helps us understand the context of the issue.
> 
> While all details are important, the **[minimal, reproducible example](https://stackoverflow.com/help/minimal-reproducible-example)** is the most critical part of your report. It's essential because it removes ambiguity and allows our team to observe the problem firsthand, exactly as you are experiencing it.

#### 2. Contributing Code via Pull Requests

As a first step, please refer to our [Development Conventions](https://github.com/FlowingCode/DevelopmentConventions) page to find information about Conventional Commits & Code Style requirements.

Then, follow these steps for creating a contribution:
 
- Fork this project.
- Create an issue to this project about the contribution (bug or feature) if there is no such issue about it already. Try to keep the scope minimal.
- Develop and test the fix or functionality carefully. Only include minimum amount of code needed to fix the issue.
- For commit message, use [Conventional Commits](https://github.com/FlowingCode/DevelopmentConventions/blob/main/conventional-commits.md) to describe your change.
- Send a pull request for the original project.
- Comment on the original issue that you have implemented a fix for it.

## License & Author

This add-on is distributed under Apache License 2.0. For license terms, see LICENSE.txt.

YearMonthCalendar Add-on is written by Flowing Code S.A.

# Developer Guide

## Getting started

Instantiate the component and configure a `ClassNameGenerator`

```
YearCalendar calendar = new YearCalendar();

calendar.setClassNameGenerator(date -> {
   if (TestUtils.isPublicHoliday(date)) {
     return "holiday";
   }
   if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY) {
     return "weekend";
   }
   return null;
});
```

## Styling dates

Dates are rendered inside `vaadin-month-calendar`, so the styles for the class names returned by the `ClassNameGenerator` must be imported with `themeFor`:

```
@CssImport(value = "./styles/calendar-styles.css", themeFor = "vaadin-month-calendar")
```

The background of a date is set through the `--background-color` custom property, and its background on hover through `--hover-background-color`:

```
[part~='date'].holiday {
  color: white;
  --background-color: red;
  --hover-background-color: darkred;
}
```

## Handling date selection

`YearCalendar` and `MonthCalendar` notify every date the user selects, either by clicking on it or by moving with the arrow keys:

```
calendar.addDateSelectedListener(ev -> {
  LocalDate date = ev.getDate();
  ...
});
```

The listener is also called when the user clicks on the date that is already selected, so a listener that toggles dates is notified of repeated clicks on the same date. A listener that just shows the selected date will not show any visible change when the same date is clicked again.

However, events are debounced (200 ms, trailing): if several dates are selected within 200 ms (e.g. a double click on the same date), only the last one is notified.

The last selected date is highlighted by the calendar. Call `clearSelection()` to remove that highlight, for instance when the application keeps track of the selected dates by itself (clearing the selection does not fire a `DateSelectedEvent`, and keyboard navigation is not available until the user clicks on a date again):

```
Set<LocalDate> selectedDates = new HashSet<>();
calendar.setClassNameGenerator(date -> selectedDates.contains(date) ? "picked" : null);

calendar.addDateSelectedListener(ev -> {
  LocalDate date = ev.getDate();
  if (!selectedDates.remove(date)) {
    selectedDates.add(date);
  }
  calendar.clearSelection();
  calendar.refreshItem(date);
});
```

## Special configuration when using Spring

By default, Vaadin Flow only includes `com/vaadin/flow/component` to be always scanned for UI components and views. For this reason, the add-on might need to be allowed in order to display correctly. 

To do so, just add `com.flowingcode` to the `vaadin.allowed-packages` property in `src/main/resources/application.properties`, like:

```
vaadin.allowed-packages = com.vaadin,org.vaadin,dev.hilla,com.flowingcode
```
 
More information on Spring scanning configuration [here](https://vaadin.com/docs/latest/integrations/spring/configuration/#configure-the-scanning-of-packages).
