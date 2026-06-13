import React, { useState } from 'react';
import { addProduct } from '../services/api';

function AddProduct({ onProductAdded }) {
    const [productName, setProductName] = useState('');
    const [productUrl, setProductUrl] = useState('');
    const [targetPrice, setTargetPrice] = useState('');
    const [message, setMessage] = useState('');

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await addProduct({ productName, productUrl, targetPrice: parseFloat(targetPrice) });
            setMessage('✅ Product added successfully!');
            setProductName('');
            setProductUrl('');
            setTargetPrice('');
            if (onProductAdded) onProductAdded();
            setTimeout(() => setMessage(''), 3000);
        } catch (err) {
            setMessage('❌ Failed to add product!');
        }
    };

    return (
        <div style={styles.card}>
            <h3 style={styles.title}>➕ Add Product to Watch</h3>
            {message && <p style={styles.message}>{message}</p>}
            <form onSubmit={handleSubmit}>
                <input
                    style={styles.input}
                    type="text"
                    placeholder="Product Name (e.g. iPhone 15)"
                    value={productName}
                    onChange={(e) => setProductName(e.target.value)}
                    required
                />
                <input
                    style={styles.input}
                    type="url"
                    placeholder="Product URL (Amazon/Flipkart link)"
                    value={productUrl}
                    onChange={(e) => setProductUrl(e.target.value)}
                    required
                />
                <input
                    style={styles.input}
                    type="number"
                    placeholder="Target Price (₹)"
                    value={targetPrice}
                    onChange={(e) => setTargetPrice(e.target.value)}
                    required
                />
                <button style={styles.button} type="submit">
                    🔔 Start Watching
                </button>
            </form>
        </div>
    );
}

const styles = {
    card: { backgroundColor: 'white', padding: '30px', borderRadius: '10px', boxShadow: '0 2px 4px rgba(0,0,0,0.1)', marginBottom: '30px' },
    title: { color: '#333', marginBottom: '20px' },
    input: { width: '100%', padding: '12px', marginBottom: '15px', borderRadius: '5px', border: '1px solid #ddd', fontSize: '14px', boxSizing: 'border-box' },
    button: { width: '100%', padding: '12px', backgroundColor: '#1a73e8', color: 'white', border: 'none', borderRadius: '5px', fontSize: '16px', cursor: 'pointer' },
    message: { textAlign: 'center', marginBottom: '10px', fontWeight: 'bold' }
};

export default AddProduct;