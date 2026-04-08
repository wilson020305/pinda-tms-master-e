I will completely rewrite `docs/system_prototypes.html` to address the issues of unresponsiveness, misalignment, and clutter.

**Key Changes:**
1.  **Fix Interactivity**: Rewrite the JavaScript to robustly handle tab switching using event listeners instead of inline `onclick`, ensuring reliable state toggling.
2.  **Fix Layout (Misalignment)**:
    *   Remove fixed-pixel widths (e.g., `1200px`) and absolute positioning that caused layout breakage.
    *   Use **Flexbox** for a responsive, centered layout that adapts to different screen sizes.
    *   Implement a "Browser Window" container for Web views and a "Phone Frame" container for App views to clearly delimit boundaries.
3.  **Simplify Visuals (Clarity)**:
    *   Adopt a **High-Fidelity Wireframe** style: Greyscale color palette (black, white, gray) to focus on structure.
    *   **Remove floating red annotations** which caused visual clutter and misalignment. Instead, use embedded text labels (e.g., "[Filter Area]") directly within the layout or a clean legend below the prototype.
    *   Ensure distinct visual separation between navigation, content, and action areas.

**Deliverable**: A single, polished HTML file that works flawlessly in the browser, allowing the user to click tabs to switch between the 4 system views (Admin, Customer, Driver, Courier) with a clean, professional look.