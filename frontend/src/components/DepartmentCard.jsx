import React from 'react';

const DepartmentCard = ({ department }) => {
    return (
        <div className="result-card">
            <div className="card-header">
                <div className="card-avatar" style={{ background: 'linear-gradient(135deg, #fce7f3, #e0e7ff)' }}>
                    🏢
                </div>
                <div>
                    <div className="card-title">{department.departmentName}</div>
                    <div className="card-subtitle">Department</div>
                </div>
            </div>

            <div className="card-body">
                <div className="info-row">
                    <span className="info-icon">🆔</span>
                    <span>ID: {department.departmentId}</span>
                </div>
                <div className="info-row">
                    <span className="info-icon">📋</span>
                    <span>Active Department</span>
                </div>
            </div>
        </div>
    );
};

export default DepartmentCard;
