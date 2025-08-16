# Fawry-Servlet
## Description
- This is my solution for the Servlet Product API task in the Fawry Fullstack Internship.
- There are 4 endpoints
  - `GET /api/product/` - You can add a query string `id` to get by ID
  - `POST /api/product/`
  - `PUT /api/product/`
  - `DELETE /api/product`
  - For the `POST` and `PUT` endpoints, you'll have to provide a JSON body with the product details as follows:

     ```json
     {
         "id": 4,
         "name": "Product 4",
         "description" : "Proudct 4 Description",
         "price": 120.0
     }
     ```
  
## How to Run
  - Package the module into a WAR file using Maven
  - Run the WAR using an application server
  - Test the endpoints
