# DIYForge Feature Modules

Standalone Java extension foundations for DIYForge.

These modules provide reusable validation and helper methods for DIY project workflows.
They do not automatically integrate with the main application.

All classes are written without external framework dependencies.


## 3. Add project task management

- **Java class:** `ProjectTaskBoard.java`
- **Feature key:** `project-task-board`
- **Purpose:** Maintain project tasks with owners, priorities, and due dates.
## 5. Add reusable DIY project templates

- **Java class:** `ProjectTemplateLibrary.java`
- **Feature key:** `project-template-library`
- **Purpose:** Store reusable project templates with categories and preparation notes.
## 6. Add project notes management

- **Java class:** `ProjectNotesManager.java`
- **Feature key:** `project-notes-manager`
- **Purpose:** Organize project notes with titles, content, and project references.
## 7. Add project version history

- **Java class:** `ProjectVersionHistory.java`
- **Feature key:** `project-version-history`
- **Purpose:** Record project revisions, change summaries, and revision dates.
## 8. Add project preparation checklists

- **Java class:** `ProjectChecklists.java`
- **Feature key:** `project-checklists`
- **Purpose:** Manage preparation checklist items and completion status.
## 9. Add DIY material inventory

- **Java class:** `MaterialInventory.java`
- **Feature key:** `material-inventory`
- **Purpose:** Track available materials, quantities, units, and storage locations.
## 10. Add material usage tracking

- **Java class:** `MaterialUsageTracker.java`
- **Feature key:** `material-usage-tracker`
- **Purpose:** Record material consumption against planned project requirements.
## 11. Add material cost estimation

- **Java class:** `MaterialCostEstimator.java`
- **Feature key:** `material-cost-estimator`
- **Purpose:** Calculate material costs from quantities and unit prices.
## 12. Add material shortage alerts

- **Java class:** `MaterialShortageAlerts.java`
- **Feature key:** `material-shortage-alerts`
- **Purpose:** Identify inventory items below their configured minimum quantities.
## 13. Add supplier directory

- **Java class:** `SupplierDirectory.java`
- **Feature key:** `supplier-directory`
- **Purpose:** Maintain supplier names, contact details, and supplied material categories.
## 14. Add supplier price comparison

- **Java class:** `SupplierPriceComparison.java`
- **Feature key:** `supplier-price-comparison`
- **Purpose:** Compare material prices across suppliers using consistent units.
## 15. Add DIY shopping list builder

- **Java class:** `ShoppingListBuilder.java`
- **Feature key:** `shopping-list-builder`
- **Purpose:** Build project shopping lists with quantities and purchase status.
## 4. Add project progress tracking

- **Java class:** `ProjectProgressTracker.java`
- **Feature key:** `project-progress-tracker`
- **Purpose:** Calculate project completion from completed and total task counts.
## 2. Add project milestone tracking

- **Java class:** `ProjectMilestones.java`
- **Feature key:** `project-milestones`
- **Purpose:** Track project milestones, planned dates, and completion status.
## 1. Add DIY project planning

- **Java class:** `ProjectPlanner.java`
- **Feature key:** `project-planner`
- **Purpose:** Organize DIY projects with goals, descriptions, priorities, and target dates.
- **Validation:** Checks required feature fields.
- **Helpers:** Readiness validation, text normalization, and completion calculation.

