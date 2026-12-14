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
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;

@CssImport(value = "./styles/test_year-month-calendar.css", themeFor = "vaadin-month-calendar")
@PageTitle("Multiple selection")
@DemoSource
@Route(value = "year-month-calendar/year-multiple-selection", layout = YearMonthCalendarDemoView.class)
public class YearMultipleSelectionDemo extends Div {

  public YearMultipleSelectionDemo() {
    addClassName("year-demo");
    YearCalendar calendar = new YearCalendar();
    Set<LocalDate> selectedDates = new TreeSet<>();
    Span summary = new Span("Click on a date to select it, click it again to unselect it.");

    calendar.setClassNameGenerator(date -> selectedDates.contains(date) ? "picked" : null);

    calendar.addDateSelectedListener(ev -> {
      LocalDate date = ev.getDate();
      // toggle the clicked date (the listener is called again when clicking the same date)
      if (!selectedDates.remove(date)) {
        selectedDates.add(date);
      }
      // the selection is tracked by the application, hide the calendar's own highlight
      calendar.clearSelection();
      calendar.refreshItem(date);
      summary.setText("Selected dates: " + selectedDates);
    });

    Button clear = new Button("Clear all", ev -> {
      new ArrayList<>(selectedDates).forEach(date -> {
        selectedDates.remove(date);
        calendar.refreshItem(date);
      });
      summary.setText("Selected dates: " + selectedDates);
    });

    HorizontalLayout controls = new HorizontalLayout(clear, summary); // hide-source
    controls.setAlignItems(Alignment.BASELINE); // hide-source
    add(controls); // hide-source
    add(calendar);
  }

}
