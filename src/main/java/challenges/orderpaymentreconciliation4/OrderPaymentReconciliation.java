package challenges.orderpaymentreconciliation4;

import java.util.*;

/**
 * Challenge 4: Order Payment Reconciliation
 *
 * An e-commerce platform needs to reconcile customer orders
 * with their associated payments in order to detect
 * financial inconsistencies.
 *
 * Each order has the following format:
 *
 * orderId,userId,amount
 *
 * Each payment has the following format:
 *
 * paymentId,orderId,amount,status
 *
 * Possible payment statuses:
 * - COMPLETED
 * - PENDING
 * - FAILED
 *
 * An order is considered inconsistent if its expected amount
 * does not match the total amount of its completed payments.
 *
 * Rules:
 * - Only COMPLETED payments must be considered.
 * - Duplicate payments must be counted only once.
 * - Payments are uniquely identified by paymentId.
 * - An order may have multiple associated payments.
 * - Payments associated with unknown orders must be ignored.
 * - Orders without completed payments have a paid amount of zero.
 * - Both underpaid and overpaid orders are considered inconsistent.
 * - Each inconsistent order must appear only once in the result.
 *
 * Sorting criteria:
 * - Order ID in ascending lexicographical order.
 *
 * Implement:
 *
 * List<String> findInconsistentOrders(
 *     List<String> orders, List<String> payments)
 *
 * Example:
 *
 * Orders:
 * "order1,user1,1000"
 * "order2,user2,500"
 * "order3,user3,800"
 *
 * Payments:
 * "pay1,order1,600,COMPLETED"
 * "pay2,order1,400,COMPLETED"
 * "pay3,order2,300,COMPLETED"
 * "pay4,order2,200,FAILED"
 * "pay5,order3,900,COMPLETED"
 *
 * Expected output:
 * [order2, order3]
 *
 * Explanation:
 * - order1: expected 1000, paid 1000. Consistent.
 * - order2: expected 500, paid 300. Underpaid.
 * - order3: expected 800, paid 900. Overpaid.
 */

public class OrderPaymentReconciliation {

    public static void main(String[] args) {

        List<String> orders = List.of(
                "order1,user1,1000",
                "order2,user2,500",
                "order3,user1,800",
                "order4,user3,1200",
                "order5,user4,300",
                "order6,user5,600",
                "order7,user2,900",
                "order8,user6,400",
                "order9,user7,700",
                "order10,user8,1000"
        );

        List<String> payments = List.of(
                "pay1,order1,600,COMPLETED",
                "pay2,order1,400,COMPLETED",
                "pay3,order2,300,COMPLETED",
                "pay4,order2,200,FAILED",
                "pay5,order3,800,COMPLETED",
                "pay5,order3,800,COMPLETED",
                "pay6,order4,700,COMPLETED",
                "pay7,order4,600,COMPLETED",
                "pay8,order5,300,PENDING",
                "pay9,order6,200,COMPLETED",
                "pay10,order6,200,COMPLETED",
                "pay11,order6,200,COMPLETED",
                "pay12,order7,500,COMPLETED",
                "pay13,order7,400,PENDING",
                "pay14,order8,400,FAILED",
                "pay15,order9,700,COMPLETED",
                "pay16,order99,500,COMPLETED",
                "pay17,order2,300,COMPLETED"
        );
        List<String> result = findInconsistentOrders(orders, payments);

        System.out.println("******************** Result: " + result);
    }


    public static List<String> findInconsistentOrders(List<String> orders, List<String> payments) {

        // TODO:
        //  identificadores de los pedidos cuyo
        //  importe total
        //  no coincide con
        //  la suma de sus pagos completados.


        Map<String, Long> orderIdAmountMap = getOrderIdAmountMap(orders);

        Map<String, Long> completedOrderIdAmountMap = getCompletedOrderIdAmountMap(payments);

        Set<String> inconsistentOrderIdSet = getInconsistentOrders(orderIdAmountMap, completedOrderIdAmountMap);

        return inconsistentOrderIdSet.stream().sorted(Comparator.naturalOrder()).toList();
    }

    private static Set<String> getInconsistentOrders(Map<String, Long> orderIdAmountMap, Map<String, Long> completedOrderIdAmountMap) {

        Set<String> inconsistentOrderIdSet = new HashSet<>();

        inconsistentOrderIdSet.addAll(orderIdAmountMap.keySet());

        for (String orderId : inconsistentOrderIdSet.stream().toList()) {

            Long orderAmount = orderIdAmountMap.get(orderId);
            Long completedOrderAmount = completedOrderIdAmountMap.get(orderId);

            if (orderAmount != null && completedOrderAmount != null && orderAmount.compareTo(completedOrderAmount) == 0) {
                inconsistentOrderIdSet.remove(orderId);
            }
        }

        System.out.println("inconsistentOrderIdSet: " + inconsistentOrderIdSet);

        return inconsistentOrderIdSet;

    }

    private static Map<String, Long> getCompletedOrderIdAmountMap(List<String> payments) {

        Map<String, Long> completedOrderIdAmountMap = new HashMap<>();
        Set<String> paymentSet = new HashSet<>();

        for (String paymentLine : payments) {
            //"pay17,order2,300,COMPLETED"
            String[] payment = paymentLine.split(",");

            String paymentId = payment[0];
            String orderId = payment[1];
            String amount = payment[2];
            String status = payment[3];

            //skip duplicated payments and not completed
            if (!paymentSet.add(paymentId) || !status.equals("COMPLETED")) {
                continue;
            }

            long amountLong = Long.parseLong(amount);
            completedOrderIdAmountMap.merge(orderId,amountLong, (oldAmount, newAmount) -> Math.addExact(oldAmount,newAmount));
        }

        System.out.println("completedOrderIdAmountMap: " + completedOrderIdAmountMap);
        return completedOrderIdAmountMap;
    }


    private static Map<String, Long> getOrderIdAmountMap(List<String> orders) {
        Map<String, Long> orderIdAmountMap = new HashMap<>();
        for (String orderLine : orders) {
            // "order10,user8,1000"
            String[] order = orderLine.split(",");
            String orderId = order[0];
            Long amount = Long.parseLong(order[2]);
            orderIdAmountMap.put(orderId, amount);
        }

        System.out.println("orderIdAmountMap: " + orderIdAmountMap);
        return orderIdAmountMap;
    }
}