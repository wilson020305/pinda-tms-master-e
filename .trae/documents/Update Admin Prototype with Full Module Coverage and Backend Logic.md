I will update the `docs/pd-admin-prototype-v1.0.html` file to create a comprehensive, high-fidelity prototype that accurately reflects the `pd-admin-ui` structure and backend business logic.

**Key Updates:**

1. **Menu Expansion**:

   * Expand the sidebar to include all modules found in the frontend source: **Dashboard, Order, Transport, Billing, Cargo, Customer, Partner, Waybill, Base Data**.

   * Implement tab switching logic for all these modules.

2. **Detailed Module Implementation**:

   * **Order Management**:

     * **Columns**: Order No, Type, Customer, Cargo Info (Name/Weight/Vol), Pickup/Delivery Address, Status (mapped from backend enums), Create Time.

     * **Search**: Add fields for Order Type, Payment Status.

     * **Logic**: Annotate status flow (Created -> Pending -> In Transit -> Signed).

   * **Transport Dispatch**:

     * **Columns**: Task No, Route, Vehicle/Driver, Load Ratio, Status.

     * **Interaction**: "Smart Dispatch" simulation (simulating algorithm selection).

   * **Billing**:

     * **View**: Payable List mock with Amount, Status (Unpaid/Paid).

   * **Resource (Base Data)**:

     * **Views**: Driver List, Vehicle List (with status: Idle/In Transit).

3. **Enhanced Annotations**:

   * Add detailed business logic descriptions derived from backend code (e.g., "Order Status 2000 = Driver Arrived").

   * Use guide lines to point to specific columns/buttons explaining their backend triggers.

4. **Data Realism**:

   * Replace generic placeholders with realistic Chinese logistics data (e.g., specific addresses, cargo types like "Electronic Components").

**Deliverable**:

* Updated `docs/pd-admin-prototype-v1.0.html` containing the complete, single-file HTML/CSS/JS prototype.

**Steps**:

1. Rewrite the HTML structure to support the expanded sidebar.
2. Implement the JavaScript view rendering logic for all new modules.
3. Populate each view with realistic tables and forms based on the entity fields found in research.
4. Add the annotation layer with specific backend-logic descriptions.
5. Verify interactivity (tab switching, modals).

