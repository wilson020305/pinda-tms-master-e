I will update the `docs/system_prototypes.html` file to create a high-fidelity, interactive, and annotated prototype for both the Admin System and the Mobile App.

**Key Features of the Update:**

1. **Layout & Structure:**

   * **Dual View:** A split-screen layout displaying the **Web Admin Portal** (Left/Top) and **Mobile Driver App** (Right/Bottom).

   * **Fixed Canvas:** Using fixed-width containers (Admin: 1000px, Mobile: 375px) to ensure layout stability and precise annotation placement, solving the "misalignment" issue.

2. **Content Fidelity (Based on Code Analysis):**

   * **Admin Portal (`OrderList.vue`):**

     * **Search Bar:** Fields for Order No, Customer Name, Status, Date Range.

     * **Action Bar:** Buttons for "Create Order", "Batch Confirm", "Batch Dispatch", "Export".

     * **Data Table:** Columns for Order No, Customer, Sender, Receiver, Cargo, Amount, Status, Create Time, Operations.

     * **Status Tags:** Color-coded tags (Pending, Confirmed, In Transit, etc.).

   * **Mobile App (`order-list.wxml`):**

     * **Header:** Search input, Filter button, "Create Order" button.

     * **Tabs:** All, Pending, Confirmed, In Transit, Delivered, Completed.

     * **Card Design:** Route visual (Start -> End), Cargo info, Status, Quick Actions (Track, Contact, More).

3. **Interactivity:**

   * **Tabs:** Clicking Mobile tabs (e.g., "Pending", "In Transit") will filter the simulated list.

   * **Buttons:** Clicking buttons (e.g., "Create Order", "Export") will trigger browser alerts or simple modal overlays to demonstrate functionality.

   * **Hover Effects:** Buttons and rows will highlight on hover.

4. **Annotations (New Requirement):**

   * **Style:** Red/Blue text labels connected by thin lines to specific UI elements.

   * **Placement:**

     * **Admin:** Annotations for the Search Area, Batch Operation Toolbar, Data Grid, and Action Column.

     * **Mobile:** Annotations for the Status Tabs, Order Card Structure, and Quick Action Buttons.

   * **Implementation:** Using absolute positioning within the relative prototype container to ensure lines connect accurately to buttons/fields.

5. **Deliverable:**

   * A single, self-contained HTML file (`docs/system_prototypes.html`) containing all CSS, JS, and HTML structure.

   * Language: Chinese (as requested).

**Steps:**

1. Overwrite `docs/system_prototypes.html` with the new code implementing the above specifications.

