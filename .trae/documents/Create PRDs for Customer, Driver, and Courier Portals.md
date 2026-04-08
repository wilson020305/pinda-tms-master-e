I will create three new Product Requirement Documents (PRDs) to supplement the existing documentation, covering the Customer Portal, Driver App, and Courier App. These documents will match the style of the existing Admin UI PRD and reflect the capabilities defined in the backend services (`pd-web-customer`, `pd-web-driver`, `pd-web-courier`).

## 1. Customer Portal PRD (`docs/pd-web-customer-prd.html`)
**Goal:** Define requirements for the customer-facing portal.
**Key Features:**
- **Order Management:** Create orders, batch import, query order status.
- **Tracking:** Real-time cargo tracking.
- **Address Book:** Manage sender/receiver addresses.
- **Reconciliation:** View bills and payment status.

## 2. Driver App PRD (`docs/pd-web-driver-prd.html`)
**Goal:** Define requirements for the line-haul driver application.
**Key Features:**
- **Transport Tasks:** View assigned transport tasks (`CargoTranTask`).
- **Execution:** Report departure, arrival, and en-route exceptions.
- **Navigation:** Route guidance (integration with map services).
- **Vehicle Info:** View vehicle and device status.

## 3. Courier App PRD (`docs/pd-web-courier-prd.html`)
**Goal:** Define requirements for the pickup/delivery courier application.
**Key Features:**
- **Pickup Tasks:** Receive and execute pickup tasks.
- **Dispatch Tasks:** Receive and execute delivery tasks.
- **Handover:** Electronic signature, photo upload, payment collection.
- **Performance:** View daily tasks and performance stats.

I will use the existing `pd-admin-ui-prd.html` as a template to ensure consistency in visual style (HTML/CSS) and structure (Background, User Stories, Functional Requirements, API Dependencies).