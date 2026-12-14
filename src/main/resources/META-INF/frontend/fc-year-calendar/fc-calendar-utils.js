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

export function formatDate(date) {
  var offset = date.getTimezoneOffset() * 60000;
  return new Date(date.getTime() - offset).toISOString();
}

/**
 * Dispatches a `date-selected` event each time the user selects a date, including when the user
 * taps on the date that is already selected (which does not change `selectedDate`).
 */
export const DateSelectedMixin = superClass => class extends superClass {

  connectedCallback() {
    super.connectedCallback();
    this.addEventListener("selected-date-changed", this._onSelectedDateChanged);
    this.addEventListener("date-tap", this._onDateTap);
  }

  disconnectedCallback() {
    this.removeEventListener("selected-date-changed", this._onSelectedDateChanged);
    this.removeEventListener("date-tap", this._onDateTap);
    super.disconnectedCallback();
  }

  _onSelectedDateChanged(ev) {
    if (ev.detail.value) {
      // a tap that changes the selection is reported here; remember it so that _onDateTap does not report it again
      this.__selectionChanged = true;
      queueMicrotask(() => this.__selectionChanged = false);
      this._dispatchDateSelected(ev.detail.value);
    }
  }

  _onDateTap(ev) {
    // a tap on the date that is already selected does not change selectedDate, report it anyway
    const date = ev.detail && ev.detail.date;
    if (!this.__selectionChanged && date) {
      this._dispatchDateSelected(date);
    }
  }

  _dispatchDateSelected(date) {
    this.dispatchEvent(new CustomEvent("date-selected", {
      detail: { value: formatDate(date).substring(0, 10) }
    }));
  }

};
