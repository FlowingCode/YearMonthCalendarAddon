/*-
 * #%L
 * Year Month Calendar Add-on
 * %%
 * Copyright (C) 2021 - 2026 Flowing Code
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package com.flowingcode.addons.ycalendar;

import com.flowingcode.vaadin.addons.demo.DemoSource;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@CssImport(value = "./styles/test_year-month-calendar.css", themeFor = "vaadin-month-calendar")
@PageTitle("Repeated clicks")
@DemoSource
@Route(value = "year-month-calendar/year-repeated-clicks", layout = YearMonthCalendarDemoView.class)
public class YearRepeatedClickDemo extends Div {

  public YearRepeatedClickDemo() {
    addClassName("year-demo");
    YearCalendar calendar = new YearCalendar();
    Map<LocalDate, Integer> clicks = new HashMap<>();
    Span summary = new Span("Click on a date, then click on it again.");

    calendar.addDateSelectedListener(ev -> {
      // the listener is also called when the user clicks on the date that is already selected
      LocalDate date = ev.getDate();
      int count = clicks.merge(date, 1, Integer::sum);
      summary.setText(String.format("%s clicked %d time(s)", date, count));
    });

    add(summary); // hide-source
    add(calendar);
  }

}
