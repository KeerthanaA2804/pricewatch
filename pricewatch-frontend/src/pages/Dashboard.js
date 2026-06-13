import React, { useState } from 'react';
import AddProduct from '../components/AddProduct';
import ProductList from '../components/ProductList';
import { useNavigate } from 'react-router-dom';

function Dashboard() {
    const navigate = useNavigate();
    const [refresh, setRefresh] = useState(false);

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate('/login');
    };

    const handleProductAdded = () => {
        setRefresh(!refresh);
    };

    return (
        <div style={styles.container}>
            <div style={styles.header}>
                <h2 style={styles.title}>🛒 PriceWatch Dashboard</h2>
                <button style={styles.logoutBtn} onClick={handleLogout}>
                    Logout
                </button>
            </div>
            <AddProduct onProductAdded={handleProductAdded} />
            <ProductList key={refresh} />
        </div>
    );
}

const styles = {
    container: { maxWidth: '900px', margin: '0 auto', padding: '20px' },
    header: { display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '30px' },
    title: { color: '#1a73e8' },
    logoutBtn: { padding: '8px 16px', backgroundColor: '#ff4444', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer' }
};

export default Dashboard;