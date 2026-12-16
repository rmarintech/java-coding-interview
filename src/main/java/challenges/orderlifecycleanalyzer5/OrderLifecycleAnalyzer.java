package challenges.orderlifecycleanalyzer5;

import java.util.*;

/**
 * Challenge 5: Order Lifecycle Analyzer
 * <p>
 * An e-commerce platform records events representing
 * the lifecycle of customer orders.
 * <p>
 * The goal is to identify top customers based on their
 * successfully shipped orders and total purchase amount.
 * <p>
 * Each event has the following format:
 * <p>
 * eventId,orderId,userId,eventType,amount,sequence
 * <p>
 * Possible event types:
 * - CREATED
 * - PAID
 * - SHIPPED
 * - CANCELLED
 * <p>
 * Valid order lifecycle transitions:
 * <p>
 * CREATED -> PAID -> SHIPPED
 * CREATED -> CANCELLED
 * PAID -> CANCELLED
 * <p>
 * Rules:
 * - Events may appear in any order.
 * - Duplicate events must be ignored based on eventId.
 * - Events must be processed in ascending numerical sequence.
 * - Invalid state transitions must be ignored.
 * - An order must be created before it can be paid.
 * - An order must be paid before it can be shipped.
 * - SHIPPED and CANCELLED are terminal states.
 * - Any subsequent events after a terminal state must be ignored.
 * - The order amount is obtained exclusively from the CREATED event.
 * - Only successfully shipped orders must be considered.
 * - Each order must be counted only once.
 * <p>
 * A customer qualifies if ALL the following conditions are met:
 * <p>
 * 1. The customer has at least 2 valid shipped orders.
 * 2. The total amount of valid shipped orders is at least 1000.
 * <p>
 * Sorting criteria:
 * 1. Total shipped order amount in descending order.
 * 2. User ID in ascending order in case of a tie.
 * <p>
 * Implement:
 * <p>
 * List<String> findTopCustomers(List<String> events)
 * <p>
 * Example:
 * <p>
 * Input:
 * "e1,o1,user1,CREATED,600,1"
 * "e2,o1,user1,PAID,0,2"
 * "e3,o1,user1,SHIPPED,0,3"
 * "e4,o2,user1,SHIPPED,0,6"
 * "e5,o2,user1,CREATED,500,4"
 * "e6,o2,user1,PAID,0,5"
 * <p>
 * Expected output:
 * [user1]
 * <p>
 * Explanation:
 * - o1: valid shipped order, amount 600.
 * - o2: valid shipped order, amount 500.
 * - user1: 2 valid shipped orders, total amount 1100.
 * <p>
 * The customer satisfies both conditions.
 */

public class OrderLifecycleAnalyzer {

    public static void main(String[] args) {

        List<String> events = List.of(

                "e1,o1,user1,CREATED,600,1",
                "e2,o1,user1,PAID,0,2",
                "e3,o1,user1,SHIPPED,0,3",

                "e4,o2,user1,SHIPPED,0,6",
                "e5,o2,user1,CREATED,500,4",
                "e6,o2,user1,PAID,0,5",

                "e7,o3,user2,CREATED,700,7",
                "e8,o3,user2,PAID,0,8",
                "e9,o3,user2,SHIPPED,0,9",

                "e10,o4,user2,CREATED,400,10",
                "e11,o4,user2,PAID,0,11",
                "e12,o4,user2,SHIPPED,0,12",
                "e12,o4,user2,SHIPPED,0,12",

                "e13,o5,user3,CREATED,900,13",
                "e14,o5,user3,PAID,0,14",
                "e15,o5,user3,SHIPPED,0,15",

                "e16,o6,user3,CREATED,800,16",
                "e17,o6,user3,SHIPPED,0,17",
                "e18,o6,user3,PAID,0,18",
                "e19,o6,user3,SHIPPED,0,19",

                "e20,o7,user4,CREATED,1500,20",
                "e21,o7,user4,PAID,0,21",
                "e22,o7,user4,SHIPPED,0,22",

                "e23,o8,user4,CREATED,600,23",
                "e24,o8,user4,PAID,0,24",
                "e25,o8,user4,CANCELLED,0,25",
                "e26,o8,user4,SHIPPED,0,26",

                "e27,o9,user5,CREATED,400,27",
                "e28,o9,user5,PAID,0,28",
                "e29,o9,user5,SHIPPED,0,29",

                "e30,o10,user5,CREATED,500,30",
                "e31,o10,user5,PAID,0,31",
                "e32,o10,user5,SHIPPED,0,32",

                "e33,o11,user6,PAID,0,33",
                "e34,o11,user6,CREATED,2000,34",
                "e35,o11,user6,SHIPPED,0,35",

                "e36,o12,user7,CREATED,500,36",
                "e37,o12,user7,PAID,0,37",
                "e38,o12,user7,SHIPPED,0,38",
                "e39,o12,user7,CANCELLED,0,39",

                "e40,o13,user7,CREATED,500,40",
                "e41,o13,user7,PAID,0,41",
                "e42,o13,user7,SHIPPED,0,42"
        );

        List<String> result = findTopCustomers(events);

        System.out.println("Result: " + result);
    }

    public static List<String> findTopCustomers(List<String> events) {

        // TODO: identificadores de los usuarios que cumplan simultáneamente:
        //  - Tener al menos 2 pedidos enviados válidos.
        //  - Acumular un importe total de pedidos enviados igual o superior a 1000.
        //  [eventId,orderId,userId,eventType,amount,sequence]


        Map<String, Map<Long, String>> orderIdSequenceRestMap = cleanEvents(events);

        Map<String, Map<String, Long>> validUserIdOrderIdAmountMap =  getValidOrders(orderIdSequenceRestMap);

        return getTopCustomers(validUserIdOrderIdAmountMap);
    }

    private static List<String> getTopCustomers (Map<String, Map<String, Long>> validUserIdOrderIdAmountMap){

        Map<String,Long> validUserIdAmountMap  = new HashMap<>();

        for (Map.Entry<String, Map<String, Long>> entry : validUserIdOrderIdAmountMap.entrySet()){
            String userId = entry.getKey();
            int ordersCount=0;
            long ordersAmount= 0L;

            for (Long amount : entry.getValue().values()){
                ordersCount++;
                ordersAmount = Math.addExact(ordersAmount,amount);
            }

            if (ordersCount >=2 && ordersAmount >=1000L){
                validUserIdAmountMap.put(userId,ordersAmount);
            }
        }

        System.out.println(validUserIdAmountMap);

        List<String> users = new ArrayList<>(validUserIdAmountMap.keySet());

        users.sort((a,b) ->{

           int compared =  validUserIdAmountMap.get(b).compareTo(validUserIdAmountMap.get(a));

           if (compared == 0){
               compared = a.compareTo(b);
           }

           return compared;

        });

        System.out.println(users);
        return users;
    }

    private static Map<String, Map<String, Long>> getValidOrders(Map<String, Map<Long, String>> orderIdSequenceRestMap) {


        //user order amount
        Map<String, Map<String, Long>> validUserIdOrderIdAmountMap = new HashMap<>();


        for (Map.Entry<String, Map<Long, String>> orderEntry : orderIdSequenceRestMap.entrySet()) {

            String orderId = orderEntry.getKey();

            Map<Long, String> sequenceRestMap = orderEntry.getValue();

            String currentStatus = null;
            Long finalAmount = 0L;
            String finalUserId = "";
            for (String restLine : sequenceRestMap.values()) {

                String[] rest = restLine.split(",");

                String userId = rest[0];
                String status = rest[1];
                Long amount = Long.parseLong(rest[2]);

                System.out.println("[" + orderId + "|" + userId + "|" + status + "|" + amount + "]");
                if (currentStatus == null && status.equals("CREATED")) {
                    currentStatus = "CREATED";
                    finalUserId = userId;
                    finalAmount = amount;
                    continue;
                }
                if (currentStatus != null && currentStatus.equals("CREATED") && status.equals("PAID")) {
                    currentStatus = "PAID";
                    continue;
                }
                if (currentStatus != null && currentStatus.equals("PAID") && status.equals("SHIPPED")) {
                    currentStatus = "SHIPPED";
                    break; //terminal status
                }
                if (status.equals("CANCELLED") && currentStatus != null && (currentStatus.equals("CREATED") || currentStatus.equals("PAID"))) {
                    currentStatus = "CANCELLED";
                    break; // terminal status
                }
            }

            if (currentStatus != null && currentStatus.equals("SHIPPED")) {

                Map<String, Long> orderIdAmountMap = validUserIdOrderIdAmountMap.computeIfAbsent(finalUserId, key -> new HashMap<String, Long>());
                orderIdAmountMap.put(orderId, finalAmount);
            }

        }

        System.out.println(validUserIdOrderIdAmountMap);
        return validUserIdOrderIdAmountMap;
    }

    private static Map<String, Map<Long, String>> cleanEvents(List<String> events) {

        Map<String, Map<Long, String>> orderIdSequenceRestMap = new HashMap<>();
        Set<String> processedEventIds = new HashSet<>();

        for (String eventLine : events) {

            String[] event = eventLine.split(",");

            String eventId = event[0];
            String orderId = event[1];
            String userId = event[2];
            String eventType = event[3];
            String amount = event[4];
            Long sequence = Long.parseLong(event[5]);

            String value = userId + "," + eventType + "," + amount;

            if (!processedEventIds.add(eventId)) {
                continue;
                //evitar procesar eventos duplicados "e3,o1,user1,SHIPPED,0,3",
            }

            Map<Long, String> val = orderIdSequenceRestMap.computeIfAbsent(orderId, key -> new TreeMap<>());

            val.put(sequence, value);

        }

        System.out.println(orderIdSequenceRestMap.keySet());
        System.out.println(orderIdSequenceRestMap.values());
        return orderIdSequenceRestMap;
    }


}