This is a Demo crypto orderBook using Vert.x and java
_____________________________________________________
Technologies used :
--------------------------------
successfully built on using below:
Java 21 + Vert.x + Swagger + Allure + Docker + Render Cloud

Backend
---------
Vert.x event-driven server
Order matching engine
REST API layer
-------------------
Infrastructure
-------------------
Render cloud deployment

Cloudflare edge routing

Dynamic port binding

--------------------
Observability
--------------------
Swagger UI

Allure reports

HTTP headers visibility


Hosted in onRender.com

-------------------------
End point URLS to Access
------------------------
https://orderbookvertx.onrender.com/docs/index.html

https://orderbookvertx.onrender.com/docs/

https://orderbookvertx.onrender.com/api/health

------------ STATIC ALLURE REPOT DASHBOARD FOR TEST CASES ---------

https://orderbookvertx.onrender.com/allure/index.html

WHAT IS WORKING PERFECTLY
----------------------------

 Order placement
 Order tracking
 API authentication
 Cloud routing
 Docker deployment
 Static UI (Swagger + Allure)

ONE SMALL ARCHITECTURE NOTE (IMPORTANT)
-----------------------------------------
Right now:

 Allure reports are build-time only

That means:

They reflect tests during Docker build
Not runtime API execution

API Features:
*******************
Order Management, 
Place BUY / SELL orders, 
Real-time matching engine, 
Partial and full execution support. 

Order Book
********************
Live bids and asks aggregation, 
Symbol-based segregation.

Trade History
***************
Completed trade tracking per symbol.

Sample API Endpoints :
************************
Place Order :
POST /api/orders 
{
  "side": "BUY",
  "price": 100,
  "symbol": "BTCZAR",
  "quantity": 1
}
---------------------------
Order Book :
GET /api/{symbol}/tradehistory      [BTCZAR - use this as a symbol for south african currency]
---------------------------
Trade History:
GET /api/{symbol}/tradehistory      [BTCZAR - use this as a symbol for south african currency]
---------------------------
Open Orders:
GET /api/{symbol}/orders           [BTCZAR - use this as a symbol for south african currency]
---------------------------
Security (Enabled) :
****************
API Key based authentication (X-API-KEY), 
Swagger protected endpoints support, 
Public endpoints can be configured via router rules.

Swagger UI :
************************
http://localhost:8080/swagger-ui/index.html

Testing & Reports 
*****************************
Run Tests : mvn clean test

Generate Extent Report
**********************
mvn test

View Report, Typical location:
*************************
target/extent-report/index.html

Docker Setup :
************************
Build Image : docker build -t orderbook-vertx .
Run Container : docker run -p 8080:8080 orderbook-vertx

Key Features :
*****************
Reactive Vert.x event-driven architecture
High-performance order matching engine
In-memory trading simulation
Multi-symbol support
Swagger API documentation
Extent Report test visualization
Docker-ready deployment

Learning Highlights
*********************************
This project demonstrates:

Reactive programming with Vert.x, 
Event-driven architecture design, 
REST API development without Spring Boot, 
Custom matching engine implementation, 
Test reporting using Extent Reports, 
Swagger integration in Vert.x.


