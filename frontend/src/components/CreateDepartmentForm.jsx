import React, { useState } from 'react';
import { createDepartment } from '../services/api';

const CreateDepartmentForm = () => {
    const [departmentName, setDepartmentName] = useState('');
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState({ type: '', text: '' });

    const handleChange = (e) => {
        setDepartmentName(e.target.value);
        // Clear message when user starts typing
        if (message.text) {
            setMessage({ type: '', text: '' });
        }
    };

    const validateForm = () => {
        if (!departmentName.trim()) {
            setMessage({ type: 'error', text: 'Please enter department name' });
            return false;
        }

        if (departmentName.trim().length < 2) {
            setMessage({ type: 'error', text: 'Department name must be at least 2 characters' });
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
            const response = await createDepartment({
                departmentName: departmentName.trim()
            });

            setMessage({
                type: 'success',
                text: `Department "${response.departmentName}" created successfully! (ID: ${response.departmentId})`
            });

            // Reset form
            setDepartmentName('');
        } catch (error) {
            const errorMessage = error.response?.data?.message ||
                error.response?.data ||
                'Failed to create department. It may already exist.';
            setMessage({
                type: 'error',
                text: errorMessage
            });
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="form-container">
            <div className="form-header">
                <h2>🏢 Add New Department</h2>
                <p>Create a new department in the organization</p>
            </div>

            <form onSubmit={handleSubmit} className="create-form">
                <div className="form-group">
                    <label htmlFor="departmentName">
                        <span className="label-icon">🏢</span>
                        Department Name *
                    </label>
                    <input
                        type="text"
                        id="departmentName"
                        name="departmentName"
                        value={departmentName}
                        onChange={handleChange}
                        placeholder="Enter department name (e.g., Engineering, HR)"
                        className="form-input"
                    />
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
                    {loading ? 'Creating Department...' : '🏢 Create Department'}
                </button>
            </form>
        </div>
    );
};

export default CreateDepartmentForm;
