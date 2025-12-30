import React from 'react';

const EmployeeCard = ({ employee }) => {
    const getInitial = (name) => {
        return name ? name.charAt(0).toUpperCase() : '?';
    };

    const formatDate = (dateString) => {
        if (!dateString) return 'N/A';
        const date = new Date(dateString);
        return date.toLocaleDateString('en-US', {
            year: 'numeric',
            month: 'long',
            day: 'numeric'
        });
    };

    return (
        <div className="card employee-card">
            <div className="card-header">
                <div className="employee-avatar">
                    {getInitial(employee.name)}
                </div>
                <div>
                    <h3 className="employee-name">{employee.name || 'Unknown'}</h3>
                    <div className="info-value" style={{ fontSize: '0.875rem', opacity: 0.8 }}>
                        ID: {employee.employeeId}
                    </div>
                </div>
            </div>

            <div className="card-info">
                {employee.email && (
                    <div className="info-row">
                        <span className="info-label">📧 Email</span>
                        <span className="info-value">{employee.email}</span>
                    </div>
                )}

                {employee.joiningDate && (
                    <div className="info-row">
                        <span className="info-label">📅 Joined</span>
                        <span className="info-value">{formatDate(employee.joiningDate)}</span>
                    </div>
                )}

                {employee.departmentName && (
                    <div className="info-row">
                        <span className="info-label">🏢 Department</span>
                        <span className="info-value">{employee.departmentName}</span>
                    </div>
                )}

                {employee.departmentId && (
                    <div className="info-row">
                        <span className="info-label">🔢 Dept ID</span>
                        <span className="info-value">{employee.departmentId}</span>
                    </div>
                )}
            </div>
        </div>
    );
};

export default EmployeeCard;
