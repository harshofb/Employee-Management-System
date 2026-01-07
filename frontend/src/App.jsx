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
                return 'Type employee name (e.g. John)...';
            case 'employeeById':
                return 'Enter numerical Employee ID...';
            case 'department':
                return 'Type department name (e.g. IT, HR)...';
            case 'employeesByDept':
                return 'Type department name to list employees...';
            default:
                return 'Search...';
        }
    };

    const getSearchLabel = () => {
        switch (activeTab) {
            case 'employee':
                return 'Find Employee';
            case 'employeeById':
                return 'Find by ID';
            case 'department':
                return 'Find Department';
            case 'employeesByDept':
                return 'List Employees';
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
                    <h1>Employee Nexus</h1>
                    <p>Advanced Management & Search System</p>
                </header>

                <div className="glass-panel">
                    <div className="search-tabs">
                        <button
                            className={`tab-button ${activeTab === 'employee' ? 'active' : ''}`}
                            onClick={() => handleTabChange('employee')}
                        >
                            🔍 Employee Name
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'employeesByDept' ? 'active' : ''}`}
                            onClick={() => handleTabChange('employeesByDept')}
                        >
                            👥 Employees by Dept
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'department' ? 'active' : ''}`}
                            onClick={() => handleTabChange('department')}
                        >
                            🏢 Department Name
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'employeeById' ? 'active' : ''}`}
                            onClick={() => handleTabChange('employeeById')}
                        >
                            🆔 Employee ID
                        </button>

                        <div style={{ flex: 1 }}></div>

                        <button
                            className={`tab-button ${activeTab === 'createEmployee' ? 'active' : ''}`}
                            onClick={() => handleTabChange('createEmployee')}
                            style={{ color: 'var(--primary-color)' }}
                        >
                            + New Employee
                        </button>
                        <button
                            className={`tab-button ${activeTab === 'createDepartment' ? 'active' : ''}`}
                            onClick={() => handleTabChange('createDepartment')}
                            style={{ color: 'var(--secondary-color)' }}
                        >
                            + New Department
                        </button>
                    </div>

                    {isSearchTab && (
                        <div style={{ marginTop: '2rem', marginBottom: '1rem' }}>
                            <form onSubmit={handleSearch} className="search-form">
                                <input
                                    type="text"
                                    className="search-input"
                                    placeholder={getPlaceholder()}
                                    value={searchQuery}
                                    onChange={(e) => setSearchQuery(e.target.value)}
                                    autoFocus
                                />
                                <button type="submit" className="search-button">
                                    {getSearchLabel()}
                                </button>
                            </form>

                            {error && (
                                <div className="error">
                                    <span style={{ marginRight: '8px' }}>⚠️</span>
                                    {error}
                                </div>
                            )}
                        </div>
                    )}

                    {/* Show create forms */}
                    {activeTab === 'createEmployee' && <CreateEmployeeForm />}
                    {activeTab === 'createDepartment' && <CreateDepartmentForm />}
                </div>

                {/* Show search results outside glass panel for better grid layout */}
                {isSearchTab && loading && (
                    <div className="loading">
                        <div style={{ fontSize: '2rem', marginBottom: '1rem' }}>⌛</div>
                        Searching global database...
                    </div>
                )}

                {isSearchTab && !loading && searched && (
                    <div className="results-section">
                        {results.length > 0 ? (
                            <>
                                <div className="results-header">
                                    <h2>
                                        {activeTab === 'department'
                                            ? 'Departments Found'
                                            : 'Search Results'}
                                    </h2>
                                    <span className="results-count">
                                        {results.length} matches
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
                                <h3>No matches found</h3>
                                <p style={{ marginTop: '0.5rem' }}>
                                    We couldn't find anything matching "<strong>{searchQuery}</strong>".
                                    <br />Try checking for typos or use fewer keywords.
                                </p>
                            </div>
                        )}
                    </div>
                )}
            </div>
        </div>
    );
}

export default App;
