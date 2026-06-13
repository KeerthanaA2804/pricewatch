import React, { useState, useEffect } from 'react';
import { getProducts, deleteProduct } from '../services/api';

function ProductList() {
    const [products, setProducts] = useState([]);

    useEffect(() => {
        fetchProducts();
    }, []);

    const fetchProducts = async () => {
        try {
            const response = await getProducts();
            setProducts(response.data);
        } catch (err) {
            console.error('Error fetching products:', err);
        }
    };

    const handleDelete = async (id) => {
        try {
            await deleteProduct(id);
            fetchProducts();
        } catch (err) {
            console.error('Error deleting product:', err);
        }
    };

    return (
        <div style={styles.card}>
            <h3 style={styles.title}>📋 My Watchlist</h3>
            {products.length === 0 ? (
                <p style={styles.empty}>No products added yet! Add one above 👆</p>
            ) : (
                products.map(product => (
                    <div key={product.id} style={styles.productCard}>
                        <div style={styles.productInfo}>
                            <h4 style={styles.productName}>{product.productName}</h4>
                            <p style={styles.price}>
                                🎯 Target: <strong>₹{product.targetPrice}</strong>
                            </p>
                            <p style={styles.price}>
                                💰 Current: <strong>
                                    {product.currentPrice ? `₹${product.currentPrice}` : 'Checking...'}
                                </strong>
                            </p>
                            <p style={styles.status}>
                                {product.alertSent ? '✅ Alert Sent!' : '⏳ Watching...'}
                            </p>
                            <a href={product.productUrl} target="_blank" 
                               rel="noreferrer" style={styles.link}>
                                View Product 🔗
                            </a>
                        </div>
                        <button
                            style={styles.deleteBtn}
                            onClick={() => handleDelete(product.id)}>
                            🗑️ Delete
                        </button>
                    </div>
                ))
            )}
        </div>
    );
}

const styles = {
    card: { backgroundColor: 'white', padding: '30px', borderRadius: '10px', boxShadow: '0 2px 4px rgba(0,0,0,0.1)' },
    title: { color: '#333', marginBottom: '20px' },
    empty: { textAlign: 'center', color: '#666', padding: '20px' },
    productCard: { display: 'flex', justifyContent: 'space-between', alignItems: 'center', padding: '15px', marginBottom: '15px', borderRadius: '8px', border: '1px solid #eee', backgroundColor: '#f9f9f9' },
    productInfo: { flex: 1 },
    productName: { color: '#1a73e8', marginBottom: '5px' },
    price: { margin: '3px 0', fontSize: '14px' },
    status: { margin: '5px 0', fontSize: '13px', color: '#666' },
    link: { color: '#1a73e8', fontSize: '13px' },
    deleteBtn: { padding: '8px 12px', backgroundColor: '#ff4444', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer' }
};

export default ProductList;