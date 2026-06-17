function loadOrders() {

    fetch('/orders')
        .then(response => response.json())
        .then(orders => {

            let rows = "";

            orders.forEach(order => {

                let statusClass = "";

                if(order.orderStatus === "PLACED")
                    statusClass = "text-primary";

                else if(order.orderStatus === "PROCESSING")
                    statusClass = "text-warning";

                else if(order.orderStatus === "SHIPPED")
                    statusClass = "text-info";

                else if(order.orderStatus === "DELIVERED")
                    statusClass = "text-success";

                else if(order.orderStatus === "CANCELLED")
                    statusClass = "text-danger";

                rows += `
            <tr>

                <td>${order.id}</td>

                <td>${order.customerName}</td>

                <td>${order.productName}</td>

                <td>${order.quantity}</td>

                <td>₹${order.totalAmount}</td>

                <td class="${statusClass}">
                    ${order.orderStatus}
                </td>

            </tr>
            `;
            });

            document.getElementById(
                "orderTable"
            ).innerHTML = rows;
        });
}