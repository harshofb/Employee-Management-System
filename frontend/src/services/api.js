import axios from 'axios';

const API_BASE_URL = '/api';

// Create axios instance with default config
const apiClient = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

// Search APIs
// Search APIs (Updated to use new Backend Endpoints)
export const searchEmployee = async (name) => {
    // Uses the new smart search by name endpoint
    const response = await apiClient.get(`/search/employee/by-name`, {
        params: { name }
    });
    return response.data;
};

export const searchDepartment = async (name) => {
    // Uses the existing smart search for department
    const response = await apiClient.get(`/search/department`, {
        params: { name }
    });
    return response.data;
};

export const getEmployeesByDepartment = async (departmentName) => {
    // Uses the new search employees by department name endpoint
    const response = await apiClient.get(`/search/employee/by-department`, {
        params: { departmentName }
    });
    return response.data;
};

// Employee APIs
export const getEmployeeById = async (id) => {
    const response = await apiClient.get(`/employees/get-employee-by-id/${id}`);
    return response.data;
};

export const getAllEmployees = async () => {
    const response = await apiClient.get(`/employees/get-all-employee`);
    return response.data;
};

// Department APIs
export const getAllDepartments = async () => {
    const response = await apiClient.get(`/departments/get-departments`);
    return response.data;
};

export const getDepartmentById = async (id) => {
    const response = await apiClient.get(`/departments/get-department-by-id/${id}`);
    return response.data;
};

// Create APIs
export const createEmployee = async (employeeData) => {
    const response = await apiClient.post(`/employees/add`, employeeData);
    return response.data;
};

export const createDepartment = async (departmentData) => {
    const response = await apiClient.post(`/departments/add-new-department`, departmentData);
    return response.data;
};
