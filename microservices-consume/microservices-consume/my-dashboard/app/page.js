"use client";

import { useState } from "react";

export default function Home() {
  const [data, setData] = useState([]);
  const [loading, setLoading] = useState(false);
  const [activeTab, setActiveTab] = useState("");

  // Fetch Products
  const getProducts = async () => {
    setLoading(true);
    setActiveTab("products");

    try {
      const response = await fetch("http://localhost:8080/products");
      const result = await response.json();
      setData(result);
    } catch (error) {
      console.log("Error fetching products", error);
    }

    setLoading(false);
  };

  // Fetch Orders
  const getOrders = async () => {
    setLoading(true);
    setActiveTab("orders");

    try {
      const response = await fetch("http://localhost:8080/orders");
      const result = await response.json();
      setData(result);
    } catch (error) {
      console.log("Error fetching orders", error);
    }

    setLoading(false);
  };

  // Fetch Users
  const getUsers = async () => {
    setLoading(true);
    setActiveTab("users");

    try {
      const response = await fetch("http://localhost:8080/users");
      const result = await response.json();
      setData(result);
    } catch (error) {
      console.log("Error fetching users", error);
    }

    setLoading(false);
  };

  return (
    <div className="min-h-screen bg-gray-100 flex items-center justify-center p-5">
      <div className="w-full max-w-5xl bg-white rounded-2xl shadow-xl p-8">
        
        {/* Header */}
        <h1 className="text-4xl font-bold text-center text-gray-800">
          📊 Dashboard
        </h1>

        <p className="text-center text-gray-500 mt-2 mb-8">
          Click a tab to fetch API data
        </p>

        {/* Buttons */}
        <div className="flex justify-center gap-4 flex-wrap mb-8">
          <button
            onClick={getProducts}
            className={`px-6 py-3 rounded-lg font-semibold transition duration-300 shadow-md
              ${
                activeTab === "products"
                  ? "bg-blue-600 text-white"
                  : "bg-gray-200 text-black hover:bg-gray-300"
              }`}
          >
            Products
          </button>

          <button
            onClick={getOrders}
            className={`px-6 py-3 rounded-lg font-semibold transition duration-300 shadow-md
              ${
                activeTab === "orders"
                  ? "bg-blue-600 text-white"
                  : "bg-gray-200 text-black hover:bg-gray-300"
              }`}
          >
            Orders
          </button>

          <button
            onClick={getUsers}
            className={`px-6 py-3 rounded-lg font-semibold transition duration-300 shadow-md
              ${
                activeTab === "users"
                  ? "bg-blue-600 text-white"
                  : "bg-gray-200 text-black hover:bg-gray-300"
              }`}
          >
            Users
          </button>
        </div>

        {/* Data Display */}
        <div className="bg-gray-900 rounded-xl p-6 min-h-[350px] overflow-auto shadow-inner">
          {loading ? (
            <div className="flex items-center justify-center h-[300px]">
              <p className="text-white text-lg animate-pulse">
                ⏳ Loading data...
              </p>
            </div>
          ) : (
            <pre className="text-green-400 text-sm whitespace-pre-wrap break-words">
              {data.length > 0
                ? JSON.stringify(data, null, 2)
                : "No data loaded"}
            </pre>
          )}
        </div>
      </div>
    </div>
  );
}