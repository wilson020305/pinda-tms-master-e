I will create a high-fidelity, interactive HTML prototype for the Pinda TMS Admin System, based on the `pd-admin-web-prd.md` requirements and the `pd-admin-ui` frontend structure.

**Prototype Features:**

1. **Layout:**

   * **Sidebar Navigation:** Dashboard, Order Management, Transport Dispatch, Base Data.

   * **Top Header:** Logo, User Profile, Notification Bell.

   * **Main Content Area:** Dynamic content switching based on navigation.

2. **Interactive Modules:**

   * **Dashboard:**

     * **Stats Cards:** Hover effects, simulated data counters.

     * **Charts:** ECharts-like placeholders (Bar chart for Order Trend, Map for Distribution).

   * **Order Management:**

     * **Search Bar:** Input fields for Order No, Customer, Status (Dropdown).

     * **Action Bar:** Buttons for Create, Batch Confirm, Export (with click alerts).

     * **Data Table:** Checkbox selection, Status tags (colored), Pagination.

   * **Transport Dispatch:**

     * **Dispatch Dialog:** A modal window for assigning Driver/Vehicle (Step-by-step simulation).

     * **Timeline:** Vertical timeline for transport tracking.

3. **Annotations (Per Request):**

   * **Overlay Layer:** Semi-transparent overlay with descriptive text.

   * **Guide Lines:** CSS-drawn lines connecting text to UI elements.

   * **Content:** Detailed explanations of business logic (e.g., "Batch Confirm logic", "Dispatch Status Flow").

4. **Tech Stack:**

   * Single HTML file with embedded CSS/JS.

   * Flexbox/Grid for layout.

   * Vanilla JS for tab switching, modals, and interaction simulation.

**File Structure:**

* `docs/pd-admin-prototype-v1.0.html`: The main prototype file.

**Action Plan:**

1. Create `docs/pd-admin-prototype-v1.0.html` with the complete HTML/CSS/JS code.
2. Implement the Dashboard view with stats and charts.
3. Implement the Order List view with search and table.
4. Implement the Dispatch Dialog interaction.
5. Add the annotation layer with guide lines and text.
6. Verify responsiveness and interactivity.

**Version Control:**

* File name includes version `v1.0` matching the PRD.

* Comments in code will reference PRD sections (e.g., `<!-- Ref: PRD 4.1 Dashboard -->`).

