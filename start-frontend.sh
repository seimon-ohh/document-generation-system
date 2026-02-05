#!/bin/bash

echo "==================================="
echo "Starting Document Generation System - Frontend"
echo "==================================="

cd frontend

if [ ! -d "node_modules" ]; then
    echo ""
    echo "Installing dependencies..."
    npm install
fi

echo ""
echo "Starting React development server..."
echo "Frontend will be available at: http://localhost:3000"
echo ""
npm start
