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
🔐 Infrastructure
-------------------
Render cloud deployment

Cloudflare edge routing

Dynamic port binding

--------------------
📊 Observability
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

✔ Order placement
✔ Order tracking
✔ API authentication
✔ Cloud routing
✔ Docker deployment
✔ Static UI (Swagger + Allure)

ONE SMALL ARCHITECTURE NOTE (IMPORTANT)
-----------------------------------------
Right now:

👉 Allure reports are build-time only

That means:

They reflect tests during Docker build
Not runtime API execution

This is correct and standard practice


