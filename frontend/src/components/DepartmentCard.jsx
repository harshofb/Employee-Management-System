import React from 'react';

const DepartmentCard = ({ department }) => {
    const getIcon = (name) => {
        const icons = {
            'IT': '💻',
            'HR': '👥',
            'Finance': '💰',
            'Marketing': '📱',
            'Sales': '📈',
            'Operations': '⚙️',
            'Engineering': '🔧',
            'Design': '🎨',
            'Support': '🎧',
            'Management': '👔'
        };

        // Check if department name contains any of the keywords
        for (const [key, icon] of Object.entries(icons)) {
            if (name?.toUpperCase().includes(key.toUpperCase())) {
                return icon;
            }
        }

        return '🏢'; // Default icon
    };

    return (
        <div className="card department-card">
            <div className="card-header">
                <div className="department-icon">
                    {getIcon(department.departmentName)}
                </div>
            </div>

            <h3 className="department-name">{department.departmentName || 'Unknown Department'}</h3>

            <div className="card-info">
                <div className="info-row">
                    <span className="info-label">🆔 Department ID</span>
                    <span className="info-value">{department.departmentId}</span>
                </div>
            </div>
        </div>
    );
};

export default DepartmentCard;
