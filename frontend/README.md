# Employee Management System - Frontend

A beautiful React frontend for the Employee Management System with a pink gradient theme.

## 🎨 Features

### Search Features
- **Search Employees by Name**: Find employees by searching their names
- **Search Employees by ID**: Look up specific employees using their ID
- **Search Departments**: Find departments by name
- **Employees by Department**: View all employees belonging to a specific department

### Create Features (NEW)
- **Add Employee**: Create new employees with complete details (name, email, joining date, department)
- **Add Department**: Create new departments in the system

### UI Features
- **Beautiful Pink Theme**: Modern UI with pink gradients, glassmorphism, and smooth animations
- **Responsive Design**: Works perfectly on all screen sizes
- **Form Validation**: Client-side validation for all create forms
- **Real-time Feedback**: Success and error messages for all operations

## 🚀 Technology Stack

- **React 18**: Modern React with hooks
- **Vite**: Fast build tool and dev server
- **Axios**: HTTP client for API calls
- **CSS3**: Custom styling with gradients and animations

## 📁 Project Structure

```
frontend/
├── src/
│   ├── components/
│   │   ├── EmployeeCard.jsx         # Employee display card component
│   │   ├── DepartmentCard.jsx       # Department display card component
│   │   ├── CreateEmployeeForm.jsx   # Create employee form (NEW)
│   │   └── CreateDepartmentForm.jsx # Create department form (NEW)
│   ├── services/
│   │   └── api.js                   # API service layer with GET & POST methods
│   ├── App.jsx                      # Main application component with 6 tabs
│   ├── App.css                      # Styling with pink theme + form styles
│   └── main.jsx                     # Entry point
├── index.html                       # HTML template
├── package.json                     # Dependencies
└── vite.config.js                  # Vite configuration with proxy
```

## 🔧 Setup Instructions

### Prerequisites

- Node.js (v16 or higher)
- npm or yarn
- Backend server running on `http://localhost:8080`

### Installation

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm run dev
   ```

4. Open your browser and visit:
   ```
   http://localhost:3000
   ```

## 🔌 API Integration

The frontend connects to the Spring Boot backend via a proxy configuration in `vite.config.js`:

- Backend URL: `http://localhost:8080`
- Proxy path: `/api/*`

### API Endpoints Used

**Search Endpoints:**
1. **Search Employee by Name**
   - `GET /search/employee?name={name}`

2. **Search Employee by ID**
   - `GET /employees/get-employee-by-id/{id}`

3. **Search Department**
   - `GET /search/department?name={name}`

4. **Get Employees by Department**
   - `GET /search/employee-by-department?department={departmentName}`

**Create Endpoints (NEW):**
5. **Create Employee**
   - `POST /employees/add`
   - Request body: `{ name, email, joiningDate, departmentId }`

6. **Create Department**
   - `POST /departments/add-new-department`
   - Request body: `{ departmentName }`

**Helper Endpoints:**
7. **Get All Departments**
   - `GET /departments/get-departments`
   - Used to populate department dropdown in create employee form

## 🎨 Design Features

- **Pink Gradient Background**: Soft pink gradients with radial overlays
- **Glassmorphism**: Frosted glass effect on cards and search section
- **Smooth Animations**: Fade-in, slide-in, and hover animations
- **Interactive Cards**: Cards elevate and scale on hover
- **Tab Navigation**: Easy switching between search modes
- **Responsive Grid**: Adaptive layout for different screen sizes

## 📱 Responsive Breakpoints

- Desktop: 1400px max-width
- Tablet: 768px and below
- Mobile: Single column layout

## 🛠️ Build for Production

```bash
npm run build
```

The build output will be in the `dist/` directory.

## 📝 Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build

## 🎯 Usage

### Searching

1. **Select a Search Mode**: Click on any of the four search tabs at the top
2. **Enter Search Term**: Type the name, ID, or department in the search box
3. **Click Search**: View the results displayed as beautiful cards
4. **Hover Cards**: Hover over cards to see the elevation effect

### Creating New Records

1. **Add Employee**:
   - Click the "➕ Add Employee" tab
   - Fill in all required fields (name, email, joining date)
   - Select a department from the dropdown
   - Click "Create Employee"
   - See success message with the new employee ID

2. **Add Department**:
   - Click the "🏢 Add Department" tab
   - Enter the department name
   - Click "Create Department"
   - See success message with the new department ID

3. **Verify Creation**:
   - Switch to the appropriate search tab
   - Search for the newly created record to confirm

## 🌟 Highlights

- ✨ Modern, visually appealing pink theme
- 🎯 Tab-based navigation for different search modes
- 💫 Smooth animations and transitions
- 🎨 Glassmorphism and gradient effects
- 📱 Fully responsive design
- ⚡ Fast performance with Vite
- 🔄 Real-time search results
