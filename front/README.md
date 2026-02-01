# Food Product Management System

A simple Angular frontend application for managing food products.

## Features

- **Admin Dashboard**:
  - Login as Admin.
  - Search for food products using TheMealDB API.
  - Approve items to be listed in the User store.
  - Remove items from the store.
- **User Dashboard**:
  - Login as User.
  - Browse approved grocery items.
  - View details (Calories, Price, Brand, Instructions).
- **Tech Stack**: Angular 17+ (Standalone Components), HTML/CSS, LocalStorage.

## Getting Started

1. **Install Dependencies** (if not done):

   ```bash
   npm install
   ```

2. **Run the Application**:

   ```bash
   ng serve
   ```

   or

   ```bash
   npm start
   ```

3. **Open Browser**:
   Navigate to `http://localhost:4200`

## Login Credentials

| Role      | Username | Password |
| --------- | -------- | -------- |
| **Admin** | `admin`  | `admin`  |
| **User**  | `user`   | `user`   |

> **Note**: Data is persisted in your browser's LocalStorage. To reset, clear your browser data or delete the `approvedProducts` key.
