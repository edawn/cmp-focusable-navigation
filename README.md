This demonstrates the broken tab navigation in Compose Multiplatform 1.10.0-rc01 on web

Run
```shell
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```
Click on any of the elements (to focus it) and press the tab key repeatedly to cycle focus through
all of the focusable elements.

Observed behavior: the focus moves between the elements, but as soon as there is a transition from
a TextField to a non-TextField focusable, focus appears to be lost and goes back to the very
first element on the next tab press.  

Expected behavior: focus goes through every focusable element in a round robin fashion.

The expected behavior can be observed in the desktop build:
  ```shell
  ./gradlew :composeApp:run
  ```

Additional observations in the WasmJs build:

- When focus moves from a TextField to a non-TextField focusable element, then the non-TextField 
element is not really focused: neither the enter nor the space keys trigger their action.
- When a non-TextField focusable element is directly focused using the mouse pointer, then switching
the focus with tab works as expected until a TextField is followed by a non-TextField focusable
element.
