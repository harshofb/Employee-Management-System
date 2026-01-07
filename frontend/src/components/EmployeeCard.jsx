import React from 'react';

const EmployeeCard = ({ employee }) => {
    return (
        <div className="result-card">
            <div className="card-header">
                <div className="card-avatar">
                    {employee.name ? employee.name.charAt(0).toUpperCase() : 'U'}
                </div>
                <div>
                    <div className="card-title">{employee.name}</div>
                    <div className="card-subtitle">ID: {employee.employeeId}</div>
                </div>
            </div>

            <div className="card-body">
                {employee.departmentName && (
                    <div className="info-row">
                        <span className="info-icon">🏢</span>
                        <span>{employee.departmentName}</span>
                    </div>
                )}

                {employee.email && (
                    <div className="info-row">
                        <span className="info-icon">📧</span>
                        <span>{employee.email}</span>
                    </div>
                )}

                <div className="info-row">
                    <span className="info-icon">🆔</span>
                    <span>Employee #{employee.employeeId}</span>
                </div>
            </div>
        </div>
    );
};

export default EmployeeCard;
