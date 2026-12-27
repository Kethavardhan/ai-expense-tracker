#!/bin/sh
# Run after the app has started: sh requests.sh (use an empty database)
B=http://localhost:9999/expense
J="Content-Type: application/json"

curl -s $B/hello; echo
curl -s -X POST $B/create -H "$J" -d '{"title": "Lunch", "description": "Office lunch", "amount": 500, "category": "Food", "paymentMode": "UPI", "expenseDate": "2026-12-20", "merchantName": "Paradise", "location": "Hyderabad"}'; echo
curl -s -X POST $B/create -H "$J" -d '{"title": "Shopping", "description": "Clothes shopping", "amount": 5000, "category": "Shopping", "paymentMode": "Credit Card", "expenseDate": "2026-12-20", "merchantName": "Lifestyle", "location": "Hyderabad"}'; echo
curl -s -X POST $B/create -H "$J" -d '{"title": "Dinner", "description": "Dinner with friends", "amount": 1500, "category": "Food", "paymentMode": "UPI", "expenseDate": "2026-12-21", "merchantName": "Restaurant", "location": "Hyderabad"}'; echo
curl -s -X POST $B/create -H "$J" -d '{"title": "Movie", "description": "Movie tickets", "amount": 1000, "category": "Entertainment", "paymentMode": "UPI", "expenseDate": "2026-12-21", "merchantName": "PVR", "location": "Hyderabad"}'; echo
curl -s -X POST $B/create -H "$J" -d '{"title": "Shopping", "description": "Online shopping", "amount": 7000, "category": "Shopping", "paymentMode": "Credit Card", "expenseDate": "2026-12-22", "merchantName": "Amazon", "location": "Online"}'; echo
curl -s -X POST $B/create -H "$J" -d '{"title": "Breakfast", "description": "Breakfast", "amount": 300, "category": "Food", "paymentMode": "Cash", "expenseDate": "2026-12-22", "merchantName": "Cafe", "location": "Hyderabad"}'; echo
curl -s $B/getExpenses; echo
curl -s $B/getExpense/1; echo
curl -s $B/getExpense/cat/Food; echo
curl -s $B/ai/analyze; echo
curl -s -X POST $B/ai/ask -H "$J" -d '{"chatData":"How can I reduce my monthly expenses?"}'; echo
curl -s -X PUT $B/update/1 -H "$J" -d '{"title": "Dinner", "description": "Dinner with friends", "amount": 800, "category": "Food", "paymentMode": "UPI", "expenseDate": "2026-12-20", "merchantName": "Paradise", "location": "Hyderabad"}'; echo
curl -s -X DELETE $B/del/1; echo
