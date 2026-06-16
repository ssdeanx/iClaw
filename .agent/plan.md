#a Project Plan

iClaw: An Android gateway for OpenClaw (Captain Claw open-source implementation) with full desktop-like features.

## Project Brief

# iClaw Project Brief

iClaw is a specialized Android gateway designed to bring the **OpenClaw** engine (the open-source implementation of the classic platformer Captain Claw) to mobile devices. It provides a modern, Material 3-compliant interface to manage, configure, and launch the game with desktop-class fidelity.

## Features
*   **Engine Integration & Launcher:** A robust bridge to initialize and run the OpenClaw engine core, managing native dependencies and game lifecycle.
*   **Adaptive Asset Manager:** A user-friendly interface to locate, verify, and link required game data files (.WAP) from local storage.
*   **Virtual Control Overlay:** High-performance, customizable on-screen touch controls (D-pad and action buttons) mapped to the engine's input system.
*   **Responsive Desktop-to-Mobile Experience:** A unified UI that adapts seamlessly across phones, tablets, and foldables, ensuring desktop-like management features on any form factor.

## High-Level Tech Stack
*   **Kotlin:** The primary language for app logic and engine interfacing.
*   **Jetpack Compose:** Used for building the modern, vibrant Material 3 user interface.
*   **Jetpack Navigation 3:** For state-driven, robust navigation between the launcher, settings, and game views.
*   **Compose Material Adaptive:** To provide optimized layouts for diverse Android screen sizes and orientations.
*   **Kotlin Coroutines:** For non-blocking asset indexing, engine initialization, and file I/O operations.
*   **DataStore Preferences:** To persist user configurations, control mappings, and game file paths.

## Implementation Steps
**Total Duration:** 17m 1s

### Task_1_Theme_and_Navigation: Set up Material 3 theme with vibrant colors, edge-to-edge display, and the core navigation structure using Jetpack Navigation 3. Create the main launcher landing screen.
- **Status:** COMPLETED
- **Updates:** Successfully implemented Task 1: Theme and Navigation.
- **Acceptance Criteria:**
  - App builds and launches to a placeholder home screen
  - Material 3 theme with light/dark support implemented using vibrant colors
  - Edge-to-edge display is active
  - Navigation 3 structure is functional
- **Duration:** 11m 30s

### Task_2_Asset_Management: Implement the Asset Manager UI and logic to locate, verify, and store the path to Captain Claw (.WAP) game files using DataStore and Storage Access Framework.
- **Status:** COMPLETED
- **Updates:** Completed Task 2: Asset Management.
- **Acceptance Criteria:**
  - User can select game asset location
  - Path is persisted across restarts via DataStore
  - Validation logic confirms the presence of required game assets
- **Duration:** 1m 32s

### Task_3_Engine_Bridge_and_Controls: Implement the bridge for OpenClaw engine initialization and the Virtual Control Overlay (D-pad and action buttons) for touch input.
- **Status:** COMPLETED
- **Updates:** Completed Task 3: Engine Bridge and Controls.
- **Acceptance Criteria:**
  - Virtual controls overlay is functional and responds to touch
  - Engine initialization bridge is established
  - Game view placeholder is accessible from the launcher
- **Duration:** 50s

### Task_4_Adaptive_UI_and_Assets: Refine layouts for adaptive support (phones, tablets, foldables) using Compose Material Adaptive. Create and integrate the adaptive app icon.
- **Status:** COMPLETED
- **Updates:** Successfully implemented Task 4: Adaptive UI and Assets.
- Implemented adaptive layouts for Launcher, Asset Manager, and Game screens using `currentWindowAdaptiveInfo`.
- Optimized the Game screen for landscape orientation.
- Refined the Material 3 theme and typography for a vibrant, energetic look.
- Integrated a polished adaptive app icon.
- Verified build compatibility with compileSdk 37.
- **Acceptance Criteria:**
  - UI adapts correctly to different screen sizes and orientations
  - Adaptive app icon is implemented and visible
  - Vibrant, energetic aesthetic is polished across all components
- **Duration:** 3m 9s

### Task_5_Run_and_Verify: Perform a final build and verification. Ensure application stability, test all navigation flows, and confirm the asset management system works as intended.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - Project builds successfully
  - App does not crash during asset selection or engine launch
  - All existing tests pass
  - Full alignment with Material 3 and iClaw functional requirements
- **StartTime:** 2026-06-16 08:19:51 EDT

