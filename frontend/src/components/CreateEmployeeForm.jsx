import React, { useState, useEffect } from 'react';
import { createEmployee, getAllDepartments } from '../services/api';

const CreateEmployeeForm = () => {
    const [formData, setFormData] = useState({
        name: '',
        email: '',
        joiningDate: '',
        departmentId: ''
    });

    const [departments, setDepartments] = useState([]);
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState({ type: '', text: '' });

    // Fetch departments on component mount
    useEffect(() => {
        const fetchDepartments = async () => {
            try {
                const data = await getAllDepartments();
                setDepartments(data);
            } catch (error) {
                console.error('Error fetching departments:', error);
                setMessage({
                    type: 'error',
                    text: 'Failed to load departments. Please refresh the page.'
                });
            }
        };

        fetchDepartments();
    }, []);

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData(prev => ({
            ...prev,
            [name]: value
        }));
        // Clear message when user starts typing
        if (message.text) {
            setMessage({ type: '', text: '' });
        }
    };

    const validateForm = () => {
        if (!formData.name.trim()) {
            setMessage({ type: 'error', text: 'Please enter employee name' });
            return false;
        }

        if (!formData.email.trim()) {
            setMessage({ type: 'error', text: 'Please enter email address' });
            return false;
        }

        // Basic email validation
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(formData.email)) {
            setMessage({ type: 'error', text: 'Please enter a valid email address' });
            return false;
        }

        if (!formData.joiningDate) {
            setMessage({ type: 'error', text: 'Please select joining date' });
            return false;
        }

        if (!formData.departmentId) {
            setMessage({ type: 'error', text: 'Please select a department' });
            return false;
        }

        return true;
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (!validateForm()) {
            return;
        }

        setLoading(true);
        setMessage({ type: '', text: '' });

        try {
            const response = await createEmployee({
                name: formData.name,
                email: formData.email,
                joiningDate: formData.joiningDate,
                departmentId: parseInt(formData.departmentId)
            });

            setMessage({
                type: 'success',
                text: `Employee "${response.name}" created successfully! (ID: ${response.employeeId})`
            });

            // Reset form
            setFormData({
                name: '',
                email: '',
                joiningDate: '',
                departmentId: ''
            });
        } catch (error) {
            setMessage({
                type: 'error',
                text: error.response?.data?.message || 'Failed to create employee. Please try again.'
            });
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="form-container">
            <div className="form-header">
                <h2>➕ Add New Employee</h2>
                <p>Fill in the details to create a new employee</p>
            </div>

            <form onSubmit={handleSubmit} className="create-form">
                <div className="form-group">
                    <label htmlFor="name">
                        <span className="label-icon">👤</span>
                        Employee Name *
                    </label>
                    <input
                        type="text"
                        id="name"
                        name="name"
                        value={formData.name}
                        onChange={handleChange}
                        placeholder="Enter employee name"
                        className="form-input"
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="email">
                        <span className="label-icon">📧</span>
                        Email Address *
                    </label>
                    <input
                        type="email"
                        id="email"
                        name="email"
                        value={formData.email}
                        onChange={handleChange}
                        placeholder="employee@example.com"
                        className="form-input"
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="joiningDate">
                        <span className="label-icon">📅</span>
                        Joining Date *
                    </label>
                    <input
                        type="date"
                        id="joiningDate"
                        name="joiningDate"
                        value={formData.joiningDate}
                        onChange={handleChange}
                        className="form-input"
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="departmentId">
                        <span className="label-icon">🏢</span>
                        Department *
                    </label>
                    <select
                        id="departmentId"
                        name="departmentId"
                        value={formData.departmentId}
                        onChange={handleChange}
                        className="form-input form-select"
                    >
                        <option value="">Select a department</option>
                        {departments.map(dept => (
                            <option key={dept.departmentId} value={dept.departmentId}>
                                {dept.departmentName}
                            </option>
                        ))}
                    </select>
                </div>

                {message.text && (
                    <div className={`form-message ${message.type}`}>
                        {message.type === 'success' ? '✅' : '⚠️'} {message.text}
                    </div>
                )}

                <button
                    type="submit"
                    className="form-submit-button"
                    disabled={loading}
                >
                    {loading ? 'Creating Employee...' : '➕ Create Employee'}
                </button>
            </form>
        </div>
    );
};

export default CreateEmployeeForm;
