import React, { useState } from 'react';
import './App.css';
import {
    searchEmployee,
    searchDepartment,
    getEmployeesByDepartment,
    getEmployeeById
} from './services/api';
import EmployeeCard from './components/EmployeeCard';
import DepartmentCard from './components/DepartmentCard';
import CreateEmployeeForm from './components/CreateEmployeeForm';
import CreateDepartmentForm from './components/CreateDepartmentForm';

function App() {
    const [activeTab, setActiveTab] = useState('employee');
    const [searchQuery, setSearchQuery] = useState('');
    const [results, setResults] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);
    const [searched, setSearched] = useState(false);

    const handleSearch = async (e) => {
        e.preventDefault();

        if (!searchQuery.trim()) {
            setError('Please enter a search term');
            return;
        }

        setLoading(true);
        setError(null);
        setSearched(true);

        try {
            let data;

            switch (activeTab) {
                case 'employee':
                    data = await searchEmployee(searchQuery);
                    break;
                case 'employeeById':
                    data = [await getEmployeeById(searchQuery)];
                    break;
                case 'department':
                    data = await searchDepartment(searchQuery);
                    break;
                case 'employeesByDept':
                    data = await getEmployeesByDepartment(searchQuery);
                    break;
                default:
                    data = [];
            }

            setResults(data);
        } catch (err) {
            setError(err.response?.data?.message || 'An error occurred while searching. Please try again.');
            setResults([]);
        } finally {
            setLoading(false);
        }
    };

    const getPlaceholder = () => {
        switch (activeTab) {
            case 'employee':
                return 'Enter employee name...';
            case 'employeeById':
                return 'Enter employee ID...';
            case 'department':
                return 'Enter department name...';
            case 'employeesByDept':
                return 'Enter department name...';
            default:
                return 'Search...';
        }
    };

    const getSearchLabel = () => {
        switch (activeTab) {
            case 'employee':
                return 'Search by Name';
            case 'employeeById':
                return 'Search by ID';
            case 'department':
                return 'Search Department';
            case 'employeesByDept':
                return 'Search Employees';
            default:
                return 'Search';
        }
    };

    const handleTabChange = (tab) => {
        setActiveTab(tab);
        setResults([]);
        setSearchQuery('');
        setSearched(false);
        setError(null);
    };

    const isSearchTab = ['employee', 'employeeById', 'department', 'employeesByDept'].includes(activeTab);
    const isCreateTab = ['createEmployee', 'createDepartment'].includes(activeTab);

    return (
        <div className="app">
            <div className="container">
                <header className="header">
                    <h1>Employee Management System</h1>
                    <p>Search and manage employees & departments with ease</p>
                </header>

                <div className="search-section">
                    <div className="search-tabs">
                        <button
                            className={`tab-button ${activeTab === 'employee' ? 'active' : ''}`}
                            onClick={() => handleTabChange('employee')}
                        >
                            🔍 Search Employee by Name
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'employeeById' ? 'active' : ''}`}
                            onClick={() => handleTabChange('employeeById')}
                        >
                            🆔 Search Employee by ID
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'department' ? 'active' : ''}`}
                            onClick={() => handleTabChange('department')}
                        >
                            🏢 Search Department
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'employeesByDept' ? 'active' : ''}`}
                            onClick={() => handleTabChange('employeesByDept')}
                        >
                            👥 Employees by Department
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'createEmployee' ? 'active' : ''}`}
                            onClick={() => handleTabChange('createEmployee')}
                        >
                            ➕ Add Employee
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'createDepartment' ? 'active' : ''}`}
                            onClick={() => handleTabChange('createDepartment')}
                        >
                            🏢 Add Department
                        </button>
                    </div>

                    {isSearchTab && (
                        <>
                            <form onSubmit={handleSearch} className="search-form">
                                <input
                                    type="text"
                                    className="search-input"
                                    placeholder={getPlaceholder()}
                                    value={searchQuery}
                                    onChange={(e) => setSearchQuery(e.target.value)}
                                />
                                <button type="submit" className="search-button">
                                    {getSearchLabel()}
                                </button>
                            </form>

                            {error && <div className="error">{error}</div>}
                        </>
                    )}
                </div>

                {/* Show create forms */}
                {activeTab === 'createEmployee' && <CreateEmployeeForm />}
                {activeTab === 'createDepartment' && <CreateDepartmentForm />}

                {/* Show search results */}
                {isSearchTab && loading && <div className="loading">Searching...</div>}

                {isSearchTab && !loading && searched && (
                    <div className="results-section">
                        {results.length > 0 ? (
                            <>
                                <div className="results-header">
                                    <h2>
                                        {activeTab === 'department' || activeTab === 'departmentEmployees'
                                            ? 'Departments Found'
                                            : 'Employees Found'}
                                    </h2>
                                    <span className="results-count">
                                        {results.length} {results.length === 1 ? 'Result' : 'Results'}
                                    </span>
                                </div>
                                <div className="results-grid">
                                    {results.map((result, index) => (
                                        activeTab === 'department' ? (
                                            <DepartmentCard key={result.departmentId || index} department={result} />
                                        ) : (
                                            <EmployeeCard key={result.employeeId || index} employee={result} />
                                        )
                                    ))}
                                </div>
                            </>
                        ) : (
                            <div className="no-results">
                                <div className="no-results-icon">🔍</div>
                                <p>No results found for "{searchQuery}"</p>
                            </div>
                        )}
                    </div>
                )}
            </div>
        </div>
    );
}

export default App;
